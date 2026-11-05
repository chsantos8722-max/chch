package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.DailyCheckInManager
import com.example.data.repository.SimuladoQuestionRepository
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.QuestionEntity
import com.example.model.DesbloqueioFasesResult
import com.example.model.MateriaAproveitamento
import com.example.model.PhaseSummary
import com.example.model.Regra70BusinessCalculator
import com.example.ui.components.SimuladoPreset
import com.example.ui.screens.StudyTimerMode
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Registro de resposta de cada questão individual dentro do simulado.
 */
data class UserQuestionAnswer(
    val questionId: String,
    val chosenAlternative: String,
    val correctAlternative: String,
    val isCorrect: Boolean,
    val answeredAtTimestamp: Long = System.currentTimeMillis()
)

/**
 * Estado reativo da pontuação do usuário no simulado.
 * Permite que a UI reaja instantaneamente a mudanças no desempenho.
 */
data class SimuladoScoreState(
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val totalAnswered: Int = 0,
    val totalQuestions: Int = 0,
    val scorePercentage: Int = 0, // 0 a 100%
    val pontosLiquidosCespe: Int = 0, // Certa (+1) - Errada (-1)
    val xpEarned: Int = 0,
    val isPassing: Boolean = false // Critério Regra dos 70% Carreiras Policiais
) {
    val accuracyFraction: Float
        get() = if (totalAnswered > 0) (correctCount.toFloat() / totalAnswered.toFloat()) else 0f

    val gradeLabel: String
        get() = when {
            totalAnswered == 0 -> "Iniciando"
            scorePercentage >= 90 -> "Excelente (Alto Rendimento)"
            scorePercentage >= 70 -> "Aprovado (≥ 70%)"
            scorePercentage >= 50 -> "Em Evolução"
            else -> "Abaixo do Ponto de Corte"
        }
}

/**
 * Estado reativo do progresso das questões no simulado.
 */
data class SimuladoProgressState(
    val currentIndex: Int = 0,
    val totalQuestions: Int = 0,
    val progressFraction: Float = 0f,
    val isLastQuestion: Boolean = false,
    val isFinished: Boolean = false
)

/**
 * Estado reativo do temporizador do simulado (Pomodoro ou Tempo Limite com contagem regressiva).
 */
data class SimuladoTimerState(
    val elapsedSeconds: Long = 0L,
    val remainingSeconds: Int = 1500, // 25 min default
    val totalPresetSeconds: Int = 1500,
    val isRunning: Boolean = true,
    val timerMode: StudyTimerMode = StudyTimerMode.POMODORO,
    val activePreset: SimuladoPreset = SimuladoPreset.PADRAO_25,
    val isUrgent: Boolean = false, // <= 180s
    val isCritical: Boolean = false, // <= 60s
    val isTimeExpired: Boolean = false,
    val showExpiredDialog: Boolean = false,
    val questionTimeLimitSeconds: Int = 60,
    val questionRemainingSeconds: Int = 60,
    val isQuestionTimeExpired: Boolean = false
) {
    val progressFraction: Float
        get() = if (totalPresetSeconds > 0) {
            (remainingSeconds.toFloat() / totalPresetSeconds.toFloat()).coerceIn(0f, 1f)
        } else 0f

    val questionProgressFraction: Float
        get() = if (questionTimeLimitSeconds > 0) {
            (questionRemainingSeconds.toFloat() / questionTimeLimitSeconds.toFloat()).coerceIn(0f, 1f)
        } else 0f
}

/**
 * Estado imutável global da tela de simulados gerenciado pelo StateFlow.
 */
data class SimuladoUiState(
    val isLoading: Boolean = false,
    val discipline: DisciplineEntity? = null,
    val phase: PhaseEntity? = null,
    val questions: List<QuestionEntity> = emptyList(),
    val selectedAlternative: String? = null,
    val hasAnswered: Boolean = false,
    val isCurrentAnswerCorrect: Boolean? = null,
    val userAnswers: Map<Int, UserQuestionAnswer> = emptyMap(),
    val progress: SimuladoProgressState = SimuladoProgressState(),
    val score: SimuladoScoreState = SimuladoScoreState(),
    val timer: SimuladoTimerState = SimuladoTimerState(),
    val summary: PhaseSummary? = null,
    val materiaAproveitamento: MateriaAproveitamento? = null,
    val errorMessage: String? = null
) {
    val currentQuestion: QuestionEntity?
        get() = questions.getOrNull(progress.currentIndex)

    val hasQuestions: Boolean
        get() = questions.isNotEmpty()
}

/**
 * Eventos de navegação pontuais emitidos pelo SimuladoViewModel.
 */
sealed interface SimuladoNavigationEvent {
    data class PhaseCompleted(val summary: PhaseSummary) : SimuladoNavigationEvent
    data object ExitSimulado : SimuladoNavigationEvent
}

/**
 * ViewModel reativo com StateFlow para a tela de simulados e resolução de questões policiais.
 *
 * Reage a cada interação do usuário com fluxo unidirecional de dados (UDF):
 * - Seleção de alternativas
 * - Atualização imediata do progresso e da barra visual
 * - Recálculo em tempo real da pontuação (acertos, percentual e pontos líquidos CESPE)
 * - Controle de cronômetro Pomodoro e regressivo oficial com bloqueio por tempo esgotado
 * - Persistência assíncrona gerenciada pela camada de repositório (SimuladoQuestionRepository)
 */
class SimuladoViewModel(
    private val repository: SimuladoQuestionRepository,
    private val checkInManager: DailyCheckInManager? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(SimuladoUiState())
    val uiState: StateFlow<SimuladoUiState> = _uiState.asStateFlow()

    private val _navigationEvents = MutableSharedFlow<SimuladoNavigationEvent>()
    val navigationEvents: SharedFlow<SimuladoNavigationEvent> = _navigationEvents.asSharedFlow()

    private var timerJob: Job? = null

    /**
     * Inicia o simulado carregando disciplina, fase e questões do repositório Room.
     */
    fun startSimulado(disciplineId: String, phaseId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val disc = repository.getDisciplineSync(disciplineId)
                val phase = repository.getPhaseSync(phaseId)
                val questionsList = repository.getQuestionsByPhaseSync(phaseId)

                initSimulado(disc, phase, questionsList)
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Erro ao carregar simulado: ${e.localizedMessage ?: "Tente novamente"}"
                    )
                }
            }
        }
    }

    /**
     * Inicia um simulado específico para uma matéria (disciplina), selecionando questões dinamicamente.
     * Permite ao candidato treinar a disciplina inteira ou um bloco focado de questões.
     */
    fun startSimuladoByDiscipline(disciplineId: String, limit: Int = 15) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val disc = repository.getDisciplineSync(disciplineId)
                val questionsList = if (limit > 0) {
                    val randomQuestions = repository.getRandomQuestionsForDiscipline(disciplineId, limit)
                    if (randomQuestions.isNotEmpty()) randomQuestions else repository.getQuestionsByDisciplineSync(disciplineId)
                } else {
                    repository.getQuestionsByDisciplineSync(disciplineId)
                }

                val customPhase = PhaseEntity(
                    id = "${disciplineId}_simulado_materia",
                    disciplineId = disciplineId,
                    phaseNumber = 0,
                    title = "Simulado: ${disc?.title ?: "Matéria Policial"}",
                    subtitle = "${questionsList.size} Questões da Disciplina",
                    focusDescription = "Treino tático de alta intensidade para fixação da matéria",
                    requiredScorePercent = 70,
                    isUnlocked = true
                )

                initSimulado(disc, customPhase, questionsList)
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Erro ao gerar simulado da matéria: ${e.localizedMessage ?: "Tente novamente"}"
                    )
                }
            }
        }
    }

    /**
     * Inicia uma sessão de estudo abrangente para um assunto ou tópico específico filtrado na Pasta Geral de Questões.
     */
    fun startSimuladoCustomTopic(
        disciplineId: String?,
        topicTitle: String,
        questions: List<QuestionEntity>
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val disc = if (!disciplineId.isNullOrBlank() && disciplineId != "misto_geral") {
                    repository.getDisciplineSync(disciplineId)
                } else null

                val customPhase = PhaseEntity(
                    id = "custom_topic_${System.currentTimeMillis()}",
                    disciplineId = disciplineId ?: "misto_geral",
                    phaseNumber = 0,
                    title = "Estudo do Dia: $topicTitle",
                    subtitle = "${questions.size} Questões Focadas",
                    focusDescription = "Fixação e estudo aprofundado do assunto estudado no dia",
                    requiredScorePercent = 70,
                    isUnlocked = true
                )

                initSimulado(disc, customPhase, questions)
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Erro ao iniciar estudo do assunto: ${e.localizedMessage ?: "Tente novamente"}"
                    )
                }
            }
        }
    }

    /**
     * Inicia um simulado de revisão a partir das questões erradas no Caderno de Erros de uma disciplina.
     */
    fun startSimuladoFromCadernoDeErros(disciplineId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val disc = repository.getDisciplineSync(disciplineId)
                val allWrong = repository.getQuestionsByDisciplineSync(disciplineId)
                    .filter { it.isInErrorNotebook }

                if (allWrong.isEmpty()) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Nenhum erro registrado nesta disciplina até o momento!"
                        )
                    }
                    return@launch
                }

                val reviewPhase = PhaseEntity(
                    id = "${disciplineId}_revisao_erros",
                    disciplineId = disciplineId,
                    phaseNumber = 999,
                    title = "Revisão Tática: ${disc?.shortName ?: "Erros"}",
                    subtitle = "${allWrong.size} Questões a Superar",
                    focusDescription = "Eliminação de vulnerabilidades e consolidação dos 70%",
                    requiredScorePercent = 70,
                    isUnlocked = true
                )

                initSimulado(disc, reviewPhase, allWrong)
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Erro ao carregar revisão de erros: ${e.localizedMessage ?: "Tente novamente"}"
                    )
                }
            }
        }
    }

    /**
     * Inicializa o estado do simulado com os dados já carregados.
     */
    fun initSimulado(
        discipline: DisciplineEntity?,
        phase: PhaseEntity?,
        questionsList: List<QuestionEntity>
    ) {
        stopTimer()

        val totalQuestions = questionsList.size
        val preset = when {
            totalQuestions <= 10 -> SimuladoPreset.BLITZ_15
            totalQuestions <= 20 -> SimuladoPreset.PADRAO_25
            totalQuestions <= 30 -> SimuladoPreset.CEBRASPE_40
            else -> SimuladoPreset.PROVA_60
        }
        val presetSeconds = preset.minutes * 60

        _uiState.update {
            SimuladoUiState(
                isLoading = false,
                discipline = discipline,
                phase = phase,
                questions = questionsList,
                selectedAlternative = null,
                hasAnswered = false,
                isCurrentAnswerCorrect = null,
                userAnswers = emptyMap(),
                progress = SimuladoProgressState(
                    currentIndex = 0,
                    totalQuestions = totalQuestions,
                    progressFraction = if (totalQuestions > 0) (1f / totalQuestions.toFloat()) else 0f,
                    isLastQuestion = totalQuestions <= 1,
                    isFinished = false
                ),
                score = SimuladoScoreState(
                    correctCount = 0,
                    wrongCount = 0,
                    totalAnswered = 0,
                    totalQuestions = totalQuestions,
                    scorePercentage = 0,
                    pontosLiquidosCespe = 0,
                    xpEarned = 0,
                    isPassing = false
                ),
                timer = SimuladoTimerState(
                    elapsedSeconds = 0L,
                    remainingSeconds = presetSeconds,
                    totalPresetSeconds = presetSeconds,
                    isRunning = true,
                    timerMode = StudyTimerMode.POMODORO,
                    activePreset = preset,
                    isUrgent = false,
                    isCritical = false,
                    isTimeExpired = false,
                    showExpiredDialog = false
                ),
                summary = null,
                errorMessage = null
            )
        }

        if (discipline != null) {
            viewModelScope.launch {
                try {
                    val phases = repository.getPhasesByDiscipline(discipline.disciplineId).firstOrNull() ?: emptyList()
                    val records = repository.getProgressRecordsByDisciplineSync(discipline.disciplineId)
                    val aproveitamento = Regra70BusinessCalculator.calcularPorcentagemAcertosMateria(
                        discipline = discipline,
                        phases = phases,
                        records = records
                    )
                    _uiState.update { it.copy(materiaAproveitamento = aproveitamento) }
                } catch (_: Exception) {}
            }
        }

        startTimer()
    }

    /**
     * Seleciona uma alternativa para a questão corrente, atualizando pontuação e progresso reativamente.
     */
    fun selectAlternative(letter: String) {
        val currentState = _uiState.value
        if (currentState.hasAnswered || currentState.currentQuestion == null) return

        val currentQ = currentState.currentQuestion ?: return
        val isCorrect = letter.equals(currentQ.correctLetter, ignoreCase = true)

        val newCorrectCount = if (isCorrect) currentState.score.correctCount + 1 else currentState.score.correctCount
        val newWrongCount = if (!isCorrect) currentState.score.wrongCount + 1 else currentState.score.wrongCount
        val newTotalAnswered = currentState.score.totalAnswered + 1
        val totalQuestions = currentState.progress.totalQuestions.coerceAtLeast(1)

        val newScorePercent = ((newCorrectCount.toDouble() / totalQuestions.toDouble()) * 100).toInt()
        val netCespe = (newCorrectCount - newWrongCount).coerceAtLeast(0)
        val isPassing = newScorePercent >= 70
        val earnedXp = (newCorrectCount * 10) + (if (isPassing) 50 else 0)

        val answerRecord = UserQuestionAnswer(
            questionId = currentQ.questionId,
            chosenAlternative = letter,
            correctAlternative = currentQ.correctLetter,
            isCorrect = isCorrect
        )

        val updatedAnswers = currentState.userAnswers + (currentState.progress.currentIndex to answerRecord)

        // Atualização atômica do StateFlow para refletir a nova pontuação instantaneamente na UI
        _uiState.update { current ->
            current.copy(
                selectedAlternative = letter,
                hasAnswered = true,
                isCurrentAnswerCorrect = isCorrect,
                userAnswers = updatedAnswers,
                score = current.score.copy(
                    correctCount = newCorrectCount,
                    wrongCount = newWrongCount,
                    totalAnswered = newTotalAnswered,
                    scorePercentage = newScorePercent,
                    pontosLiquidosCespe = netCespe,
                    xpEarned = earnedXp,
                    isPassing = isPassing
                )
            )
        }

        // Persistência assíncrona gerenciada pela camada de repositório (SimuladoQuestionRepository)
        viewModelScope.launch {
            repository.recordAnswer(
                questionId = currentQ.questionId,
                chosenLetter = letter,
                isCorrect = isCorrect,
                disciplineId = currentQ.disciplineId,
                phaseId = currentQ.phaseId
            )
        }
    }

    /**
     * Avança para a próxima questão do simulado ou finaliza a fase se for a última questão.
     */
    fun nextQuestion() {
        val currentState = _uiState.value
        val nextIndex = currentState.progress.currentIndex + 1
        val total = currentState.progress.totalQuestions

        if (nextIndex < total) {
            val previousAnswerForNext = currentState.userAnswers[nextIndex]
            val progressFrac = ((nextIndex + 1).toFloat() / total.toFloat()).coerceIn(0f, 1f)

            _uiState.update { current ->
                current.copy(
                    selectedAlternative = previousAnswerForNext?.chosenAlternative,
                    hasAnswered = previousAnswerForNext != null,
                    isCurrentAnswerCorrect = previousAnswerForNext?.isCorrect,
                    progress = current.progress.copy(
                        currentIndex = nextIndex,
                        progressFraction = progressFrac,
                        isLastQuestion = nextIndex >= total - 1
                    ),
                    timer = current.timer.copy(
                        questionRemainingSeconds = current.timer.questionTimeLimitSeconds,
                        isQuestionTimeExpired = false
                    )
                )
            }
        } else {
            // Última questão respondida -> Conclusão do simulado
            finishSimulado()
        }
    }

    /**
     * Permite retornar à questão anterior para revisão.
     */
    fun previousQuestion() {
        val currentState = _uiState.value
        val prevIndex = currentState.progress.currentIndex - 1
        if (prevIndex < 0) return

        val previousAnswer = currentState.userAnswers[prevIndex]
        val total = currentState.progress.totalQuestions
        val progressFrac = ((prevIndex + 1).toFloat() / total.toFloat()).coerceIn(0f, 1f)

        _uiState.update { current ->
            current.copy(
                selectedAlternative = previousAnswer?.chosenAlternative,
                hasAnswered = previousAnswer != null,
                isCurrentAnswerCorrect = previousAnswer?.isCorrect,
                progress = current.progress.copy(
                    currentIndex = prevIndex,
                    progressFraction = progressFrac,
                    isLastQuestion = prevIndex >= total - 1
                ),
                timer = current.timer.copy(
                    questionRemainingSeconds = current.timer.questionTimeLimitSeconds,
                    isQuestionTimeExpired = false
                )
            )
        }
    }

    /**
     * Pula diretamente para uma questão pelo índice (ex: grid de navegação rápida).
     */
    fun jumpToQuestion(index: Int) {
        val currentState = _uiState.value
        val total = currentState.progress.totalQuestions
        if (index !in 0 until total) return

        val existingAnswer = currentState.userAnswers[index]
        val progressFrac = ((index + 1).toFloat() / total.toFloat()).coerceIn(0f, 1f)

        _uiState.update { current ->
            current.copy(
                selectedAlternative = existingAnswer?.chosenAlternative,
                hasAnswered = existingAnswer != null,
                isCurrentAnswerCorrect = existingAnswer?.isCorrect,
                progress = current.progress.copy(
                    currentIndex = index,
                    progressFraction = progressFrac,
                    isLastQuestion = index >= total - 1
                ),
                timer = current.timer.copy(
                    questionRemainingSeconds = current.timer.questionTimeLimitSeconds,
                    isQuestionTimeExpired = false
                )
            )
        }
    }

    /**
     * Alterna o modo do temporizador entre Pomodoro e Simulado Cronometrado.
     */
    fun setTimerMode(mode: StudyTimerMode) {
        _uiState.update { current ->
            current.copy(
                timer = current.timer.copy(timerMode = mode)
            )
        }
    }

    /**
     * Altera o preset de duração do Simulado Cronometrado (ex: Blitz 15m, Padrão 25m, Cebraspe 40m).
     */
    fun setSimuladoPreset(preset: SimuladoPreset) {
        val seconds = preset.minutes * 60
        _uiState.update { current ->
            current.copy(
                timer = current.timer.copy(
                    activePreset = preset,
                    totalPresetSeconds = seconds,
                    remainingSeconds = seconds,
                    isRunning = true,
                    isTimeExpired = false,
                    showExpiredDialog = false,
                    isUrgent = false,
                    isCritical = false
                )
            )
        }
    }

    /**
     * Pausa ou retoma o temporizador.
     */
    fun toggleTimer() {
        val currentRunning = _uiState.value.timer.isRunning
        _uiState.update { current ->
            current.copy(timer = current.timer.copy(isRunning = !currentRunning))
        }
    }

    /**
     * Reinicia o tempo do temporizador de acordo com o preset selecionado.
     */
    fun resetTimer() {
        val preset = _uiState.value.timer.activePreset
        val seconds = preset.minutes * 60
        _uiState.update { current ->
            current.copy(
                timer = current.timer.copy(
                    remainingSeconds = seconds,
                    isRunning = true,
                    isTimeExpired = false,
                    showExpiredDialog = false,
                    isUrgent = false,
                    isCritical = false
                )
            )
        }
    }

    /**
     * Força a submissão imediata do simulado (chamado manualmente ou por tempo esgotado).
     */
    fun forceSubmit() {
        finishSimulado()
    }

    /**
     * Fecha o diálogo de tempo esgotado e força a finalização do simulado.
     */
    fun dismissExpiredDialogAndFinish() {
        _uiState.update { current ->
            current.copy(timer = current.timer.copy(showExpiredDialog = false))
        }
        finishSimulado()
    }

    /**
     * LÓGICA DE NEGÓCIO: Modo Ataque Contra o Tempo.
     * Trata o esgotamento do tempo regressivo da questão:
     * Marca a questão como 'TEMPO_ESGOTADO', contabiliza como erro para fins de pontuação
     * e aprendizado, liberando o gabarito e a fundamentação jurídica de imediato.
     */
    fun onQuestionTimedOut() {
        val currentState = _uiState.value
        if (currentState.hasAnswered || currentState.currentQuestion == null) return

        val currentQ = currentState.currentQuestion ?: return

        val newWrongCount = currentState.score.wrongCount + 1
        val newTotalAnswered = currentState.score.totalAnswered + 1
        val totalQuestions = currentState.progress.totalQuestions.coerceAtLeast(1)
        val newCorrectCount = currentState.score.correctCount

        val newScorePercent = ((newCorrectCount.toDouble() / totalQuestions.toDouble()) * 100).toInt()
        val netCespe = (newCorrectCount - newWrongCount).coerceAtLeast(0)
        val isPassing = newScorePercent >= 70
        val earnedXp = newCorrectCount * 10

        val answerRecord = UserQuestionAnswer(
            questionId = currentQ.questionId,
            chosenAlternative = "TEMPO_ESGOTADO",
            correctAlternative = currentQ.correctLetter,
            isCorrect = false
        )

        val updatedAnswers = currentState.userAnswers + (currentState.progress.currentIndex to answerRecord)

        _uiState.update { current ->
            current.copy(
                selectedAlternative = "TEMPO_ESGOTADO",
                hasAnswered = true,
                isCurrentAnswerCorrect = false,
                userAnswers = updatedAnswers,
                score = current.score.copy(
                    wrongCount = newWrongCount,
                    totalAnswered = newTotalAnswered,
                    scorePercentage = newScorePercent,
                    pontosLiquidosCespe = netCespe,
                    xpEarned = earnedXp,
                    isPassing = isPassing
                ),
                timer = current.timer.copy(
                    isQuestionTimeExpired = true,
                    questionRemainingSeconds = 0
                )
            )
        }

        viewModelScope.launch {
            repository.recordAnswer(
                questionId = currentQ.questionId,
                chosenLetter = "TEMPO_ESGOTADO",
                isCorrect = false,
                disciplineId = currentQ.disciplineId,
                phaseId = currentQ.phaseId
            )
        }
    }

    /**
     * Define o limite de tempo por questão no Modo Ataque Contra o Tempo (ex: 30s, 45s, 60s, 90s).
     */
    fun setQuestionTimeLimit(seconds: Int) {
        _uiState.update { current ->
            current.copy(
                timer = current.timer.copy(
                    questionTimeLimitSeconds = seconds,
                    questionRemainingSeconds = seconds,
                    isQuestionTimeExpired = false
                )
            )
        }
    }

    /**
     * Reinicia o cronômetro da questão atual no Modo Ataque Contra o Tempo.
     */
    fun resetQuestionTimer() {
        _uiState.update { current ->
            current.copy(
                timer = current.timer.copy(
                    questionRemainingSeconds = current.timer.questionTimeLimitSeconds,
                    isQuestionTimeExpired = false
                )
            )
        }
    }

    /**
     * Finaliza o simulado, persiste os resultados e emite o resumo oficial de aprovação.
     */
    fun finishSimulado() {
        stopTimer()

        viewModelScope.launch {
            val state = _uiState.value
            val totalQuestions = state.progress.totalQuestions.coerceAtLeast(1)
            val correctCount = state.score.correctCount
            val scorePercent = ((correctCount.toDouble() / totalQuestions.toDouble()) * 100).toInt()
            val duration = state.timer.elapsedSeconds
            val discId = state.discipline?.disciplineId ?: ""
            val phaseId = state.phase?.id ?: ""
            val phaseNum = state.phase?.phaseNumber ?: 1
            val phaseTitle = state.phase?.title ?: "Fase"
            val discTitle = state.discipline?.title ?: "Carreiras Policiais"

            val (isApproved, savedNextPhaseId) = repository.savePhaseResult(
                disciplineId = discId,
                phaseId = phaseId,
                scorePercent = scorePercent,
                durationSeconds = duration,
                totalQuestions = totalQuestions,
                correctCount = correctCount
            )

            // Lógica de Negócio: Regra dos 70% para Liberação de Fases Avançadas
            val phases = if (discId.isNotBlank()) repository.getPhasesByDiscipline(discId).firstOrNull() ?: emptyList() else emptyList()
            val records = if (discId.isNotBlank()) repository.getProgressRecordsByDisciplineSync(discId) else emptyList()
            val updatedAproveitamento = state.discipline?.let {
                Regra70BusinessCalculator.calcularPorcentagemAcertosMateria(it, phases, records)
            } ?: state.materiaAproveitamento

            val desbloqueioDecision = Regra70BusinessCalculator.avaliarDesbloqueio(
                scorePercent = scorePercent,
                currentPhaseNumber = phaseNum,
                allPhases = phases,
                aproveitamentoMateria = updatedAproveitamento
            )

            if (desbloqueioDecision.unlockedAdvancedPhaseIds.isNotEmpty()) {
                repository.updatePhasesUnlock(desbloqueioDecision.unlockedAdvancedPhaseIds, true)
            }

            val resolvedNextPhaseId = desbloqueioDecision.unlockedNextPhaseId ?: savedNextPhaseId

            val summary = PhaseSummary(
                disciplineId = discId,
                disciplineTitle = discTitle,
                phaseId = phaseId,
                phaseNumber = phaseNum,
                phaseTitle = phaseTitle,
                totalQuestions = totalQuestions,
                correctCount = correctCount,
                scorePercent = scorePercent,
                isApproved = isApproved,
                durationSeconds = duration,
                nextPhaseId = resolvedNextPhaseId
            )

            _uiState.update { current ->
                current.copy(
                    summary = summary,
                    materiaAproveitamento = updatedAproveitamento,
                    progress = current.progress.copy(isFinished = true)
                )
            }

            _navigationEvents.emit(SimuladoNavigationEvent.PhaseCompleted(summary))
        }
    }

    /**
     * LÓGICA DE NEGÓCIO: Calcula a porcentagem de acertos por matéria (0 a 100%).
     */
    fun calcularPorcentagemAcertosPorMateria(disciplineId: String): Int {
        val currentMateria = _uiState.value.materiaAproveitamento
        if (currentMateria != null && currentMateria.disciplineId == disciplineId) {
            return currentMateria.aproveitamentoGeral
        }
        return 0
    }

    /**
     * LÓGICA DE NEGÓCIO: Verifica se a matéria atinge a Regra dos 70% para liberar fases avançadas do estudo.
     */
    fun verificarRegra70FasesAvancadas(disciplineId: String): Boolean {
        val currentMateria = _uiState.value.materiaAproveitamento
        if (currentMateria != null && currentMateria.disciplineId == disciplineId) {
            return currentMateria.atingeRegra70 || currentMateria.aproveitamentoGeral >= Regra70BusinessCalculator.PONTO_DE_CORTE_REGRA_70
        }
        return false
    }

    /**
     * LÓGICA DE NEGÓCIO: Aplica a 'Regra dos 70%' sobre as fases da matéria para liberar
     * o acesso a fases avançadas do estudo policial.
     */
    fun aplicarRegra70EDesbloquearFasesAvancadas(disciplineId: String): DesbloqueioFasesResult {
        val state = _uiState.value
        val materia = state.materiaAproveitamento
        val isEligible = (materia != null && (materia.atingeRegra70 || materia.aproveitamentoGeral >= Regra70BusinessCalculator.PONTO_DE_CORTE_REGRA_70))

        return DesbloqueioFasesResult(
            isApproved = isEligible,
            scorePercent = materia?.aproveitamentoGeral ?: 0,
            fasesAvancadasLiberadas = isEligible,
            mensagemNotificacao = if (isEligible) {
                "Regra dos 70% atingida na matéria (${materia?.aproveitamentoGeral}%). Fases avançadas liberadas!"
            } else {
                "Aproveitamento insuficiente (${materia?.aproveitamentoGeral ?: 0}%). Necessário 70% para desbloqueio."
            },
            aproveitamentoAtualizado = materia
        )
    }

    /**
     * Reinicia a fase atual com pontuação e cronômetro limpos.
     */
    fun retrySimulado() {
        val state = _uiState.value
        initSimulado(state.discipline, state.phase, state.questions)
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val state = _uiState.value
                if (!state.timer.isRunning || state.timer.isTimeExpired) continue

                val newElapsed = state.timer.elapsedSeconds + 1
                val newRemaining = (state.timer.remainingSeconds - 1).coerceAtLeast(0)
                val isUrgent = newRemaining <= 180
                val isCritical = newRemaining <= 60
                val isExpired = newRemaining <= 0

                // Registra segundo de estudo para o Check-In diário
                checkInManager?.addStudySeconds(1)

                if (isExpired && state.timer.timerMode == StudyTimerMode.SIMULADO) {
                    _uiState.update { current ->
                        current.copy(
                            timer = current.timer.copy(
                                elapsedSeconds = newElapsed,
                                remainingSeconds = 0,
                                isRunning = false,
                                isUrgent = true,
                                isCritical = true,
                                isTimeExpired = true,
                                showExpiredDialog = true
                            )
                        )
                    }
                    // Força envio automático ao zerar no modo Simulado
                    finishSimulado()
                    break
                } else if (state.timer.timerMode == StudyTimerMode.TIME_ATTACK) {
                    // Modo Ataque Contra o Tempo: contagem regressiva por questão
                    if (!state.hasAnswered && !state.timer.isQuestionTimeExpired) {
                        val newQuestionRemaining = (state.timer.questionRemainingSeconds - 1).coerceAtLeast(0)
                        if (newQuestionRemaining <= 0) {
                            onQuestionTimedOut()
                        } else {
                            _uiState.update { current ->
                                current.copy(
                                    timer = current.timer.copy(
                                        elapsedSeconds = newElapsed,
                                        remainingSeconds = newRemaining,
                                        questionRemainingSeconds = newQuestionRemaining,
                                        isUrgent = newQuestionRemaining in 11..20,
                                        isCritical = newQuestionRemaining in 1..10
                                    )
                                )
                            }
                        }
                    } else {
                        _uiState.update { current ->
                            current.copy(
                                timer = current.timer.copy(
                                    elapsedSeconds = newElapsed
                                )
                            )
                        }
                    }
                } else {
                    _uiState.update { current ->
                        current.copy(
                            timer = current.timer.copy(
                                elapsedSeconds = newElapsed,
                                remainingSeconds = newRemaining,
                                isUrgent = isUrgent,
                                isCritical = isCritical
                            )
                        )
                    }
                }
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }
}

/**
 * Factory para criar o SimuladoViewModel com suas dependências de injeção.
 */
class SimuladoViewModelFactory(
    private val repository: SimuladoQuestionRepository,
    private val checkInManager: DailyCheckInManager? = null
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SimuladoViewModel::class.java)) {
            return SimuladoViewModel(repository, checkInManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
