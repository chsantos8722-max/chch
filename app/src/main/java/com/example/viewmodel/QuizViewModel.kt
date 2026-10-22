package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.QuestionRepository
import com.example.data.db.entity.CadernoDeErros
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.QuestionEntity
import com.example.data.db.entity.ProgressRecordEntity
import com.example.model.DesbloqueioFasesResult
import com.example.model.EditalProgressStats
import com.example.model.EditalProgressoCompleto
import com.example.model.MateriaAproveitamento
import com.example.model.PatenteProgressoCalculator
import com.example.model.PhaseSummary
import com.example.model.Regra70BusinessCalculator
import com.example.model.Regra70Calculator
import com.example.model.Regra70DominioStats
import com.example.model.Screen
import com.example.model.StatusRegra70
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizUiState(
    val screen: Screen = Screen.Login,
    val disciplines: List<DisciplineEntity> = emptyList(),
    val selectedDiscipline: DisciplineEntity? = null,
    val phases: List<PhaseEntity> = emptyList(),
    val selectedPhase: PhaseEntity? = null,
    val allPhases: List<PhaseEntity> = emptyList(),
    val progressRecords: List<ProgressRecordEntity> = emptyList(),
    val editalStats: EditalProgressStats = EditalProgressStats(),
    val regra70Stats: Regra70DominioStats = Regra70DominioStats(),
    val materiasAproveitamento: Map<String, MateriaAproveitamento> = emptyMap(),
    val selectedMateriaAproveitamento: MateriaAproveitamento? = null,
    val currentQuestions: List<QuestionEntity> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedAlternative: String? = null,
    val hasAnswered: Boolean = false,
    val correctAnswersCount: Int = 0,
    val elapsedSeconds: Long = 0L,
    val wrongQuestionsCount: Int = 0,
    val wrongQuestions: List<QuestionEntity> = emptyList(),
    val cadernoDeErrosList: List<CadernoDeErros> = emptyList(),
    val currentWrongQuestionIndex: Int = 0,
    val isFlashcardFlipped: Boolean = false,
    val masteredInSessionCount: Int = 0,
    val isLoading: Boolean = false,
    val isDarkMode: Boolean = true,
    val checkInState: com.example.model.DailyCheckInState = com.example.model.DailyCheckInState(),
    val checkInMessage: String? = null,
    val medalhaTrackerState: com.example.data.MedalhaStatsTracker.TrackerState = com.example.data.MedalhaStatsTracker.TrackerState(),
    val currentUser: com.example.model.UserAccount? = null
) {
    val currentQuestion: QuestionEntity?
        get() = currentQuestions.getOrNull(currentQuestionIndex)

    val currentWrongQuestion: QuestionEntity?
        get() = wrongQuestions.getOrNull(currentWrongQuestionIndex)

    val editalProgresso: EditalProgressoCompleto
        get() = PatenteProgressoCalculator.calcular(
            allPhases = allPhases,
            disciplines = disciplines,
            progressRecords = progressRecords,
            extraPatenteXp = checkInState.totalPatenteXp,
            streakDays = checkInState.consecutiveDays
        )

    val quadroMedalhasStats: com.example.model.QuadroMedalhasEstatisticas
        get() = com.example.model.MedalhaProgressoCalculator.calcular(
            consecutiveDaysStreak = checkInState.consecutiveDays,
            maxConsecutiveCorrectAnswers = medalhaTrackerState.maxStreakAcertos,
            totalQuestionsAnswered = medalhaTrackerState.totalQuestoesRespondidas.coerceAtLeast(progressRecords.sumOf { it.totalCount }),
            totalCorrectAnswers = medalhaTrackerState.totalQuestoesCorretas.coerceAtLeast(progressRecords.sumOf { it.correctCount }),
            allPhases = allPhases,
            disciplines = disciplines,
            progressRecords = progressRecords,
            regra70Stats = regra70Stats
        )

    fun getPhasesForDiscipline(disciplineId: String): List<PhaseEntity> =
        allPhases.filter { it.disciplineId == disciplineId }
}

class QuizViewModel(
    private val repository: QuestionRepository,
    private val checkInManager: com.example.data.DailyCheckInManager? = null,
    private val medalhaStatsTracker: com.example.data.MedalhaStatsTracker? = null,
    private val userManager: com.example.data.UserManager? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var studyTimerJob: Job? = null
    private var phasesJob: Job? = null

    init {
        // Carrega usuário autenticado previamente se houver sessão ativa
        userManager?.getCurrentUser()?.let { user ->
            _uiState.update { it.copy(currentUser = user) }
        }

        // Collect check-in state
        checkInManager?.let { manager ->
            viewModelScope.launch {
                manager.checkInState.collectLatest { checkIn ->
                    _uiState.update { it.copy(checkInState = checkIn) }
                }
            }
        }

        // Collect medal tracker state
        medalhaStatsTracker?.let { tracker ->
            viewModelScope.launch {
                tracker.state.collectLatest { trackerState ->
                    _uiState.update { it.copy(medalhaTrackerState = trackerState) }
                }
            }
        }

        // Ensure database is seeded with Futuro Policial exam data
        viewModelScope.launch {
            repository.ensureSeeded()
        }

        // Helper para recalcular o aproveitamento por matéria e a Regra dos 70%
        // sempre que disciplinas, fases ou histórico de progresso forem alterados
        // Collect disciplines from Room
        viewModelScope.launch {
            repository.getAllDisciplines().collectLatest { disciplinesList ->
                _uiState.update { current ->
                    val updatedStats = current.editalStats.copy(
                        totalDisciplines = disciplinesList.size
                    )
                    val r70 = Regra70Calculator.calculate(disciplinesList, current.allPhases)
                    val materiasMap = recomputeMateriasAproveitamento(
                        disciplines = disciplinesList,
                        phases = current.allPhases,
                        records = current.progressRecords
                    )
                    current.copy(
                        disciplines = disciplinesList,
                        editalStats = updatedStats,
                        regra70Stats = r70,
                        materiasAproveitamento = materiasMap,
                        selectedMateriaAproveitamento = current.selectedDiscipline?.let { materiasMap[it.disciplineId] }
                    )
                }
            }
        }

        // Collect all phases to track general Futuro Policial progression
        viewModelScope.launch {
            repository.getAllPhases().collectLatest { allPhasesList ->
                val total = allPhasesList.size
                val completed = allPhasesList.count { it.completed }
                val unlocked = allPhasesList.count { it.isUnlocked }
                val fraction = if (total > 0) completed.toFloat() / total.toFloat() else 0f
                val percent = (fraction * 100).toInt()

                val grouped = allPhasesList.groupBy { it.disciplineId }
                val masteredDisciplines = grouped.count { (_, phaseList) ->
                    phaseList.isNotEmpty() && phaseList.all { it.completed }
                }

                _uiState.update { current ->
                    val stats = EditalProgressStats(
                        totalPhases = total,
                        completedPhases = completed,
                        unlockedPhases = unlocked,
                        progressFraction = fraction,
                        percentage = percent,
                        totalDisciplines = current.disciplines.size,
                        masteredDisciplines = masteredDisciplines
                    )
                    val r70 = Regra70Calculator.calculate(current.disciplines, allPhasesList)
                    val materiasMap = recomputeMateriasAproveitamento(
                        disciplines = current.disciplines,
                        phases = allPhasesList,
                        records = current.progressRecords
                    )
                    current.copy(
                        allPhases = allPhasesList,
                        editalStats = stats,
                        regra70Stats = r70,
                        materiasAproveitamento = materiasMap,
                        selectedMateriaAproveitamento = current.selectedDiscipline?.let { materiasMap[it.disciplineId] }
                    )
                }
            }
        }

        // Collect error notebook questions count
        viewModelScope.launch {
            repository.getWrongQuestionsCount().collectLatest { count ->
                _uiState.update { it.copy(wrongQuestionsCount = maxOf(count, it.cadernoDeErrosList.size)) }
            }
        }

        // Collect full Caderno de Erros questions from Room database
        viewModelScope.launch {
            repository.getAllCadernoDeErros().collectLatest { list ->
                _uiState.update { 
                    it.copy(
                        cadernoDeErrosList = list,
                        wrongQuestionsCount = maxOf(it.wrongQuestionsCount, list.size)
                    )
                }
            }
        }

        // Collect progress records for phase completion timestamps
        viewModelScope.launch {
            repository.getAllProgressRecords().collectLatest { records ->
                _uiState.update { current ->
                    val materiasMap = recomputeMateriasAproveitamento(
                        disciplines = current.disciplines,
                        phases = current.allPhases,
                        records = records
                    )
                    current.copy(
                        progressRecords = records,
                        materiasAproveitamento = materiasMap,
                        selectedMateriaAproveitamento = current.selectedDiscipline?.let { materiasMap[it.disciplineId] }
                    )
                }
            }
        }
    }

    private fun recomputeMateriasAproveitamento(
        disciplines: List<DisciplineEntity>,
        phases: List<PhaseEntity>,
        records: List<ProgressRecordEntity>
    ): Map<String, MateriaAproveitamento> {
        if (disciplines.isEmpty()) return emptyMap()
        return disciplines.associate { disc ->
            disc.disciplineId to Regra70BusinessCalculator.calcularPorcentagemAcertosMateria(
                discipline = disc,
                phases = phases,
                records = records
            )
        }
    }

    /**
     * LÓGICA DE NEGÓCIO: Calcula a porcentagem de acertos da matéria especificada (0 a 100%).
     */
    fun calcularPorcentagemAcertosPorMateria(disciplineId: String): Int {
        val materia = _uiState.value.materiasAproveitamento[disciplineId]
        return materia?.aproveitamentoGeral ?: 0
    }

    /**
     * Retorna o modelo completo de aproveitamento de uma disciplina.
     */
    fun getMateriaAproveitamento(disciplineId: String): MateriaAproveitamento? {
        return _uiState.value.materiasAproveitamento[disciplineId]
    }

    /**
     * LÓGICA DE NEGÓCIO: Verifica se a matéria atende à 'Regra dos 70%' para liberar fases avançadas.
     */
    fun verificarRegra70FasesAvancadas(disciplineId: String): Boolean {
        val materia = _uiState.value.materiasAproveitamento[disciplineId] ?: return false
        return materia.atingeRegra70 || materia.aproveitamentoGeral >= Regra70BusinessCalculator.PONTO_DE_CORTE_REGRA_70
    }

    /**
     * LÓGICA DE NEGÓCIO: Aplica a 'Regra dos 70%' sobre a matéria para liberar o acesso às fases avançadas.
     * Desbloqueia as fases avançadas no banco Room e reflete instantaneamente no StateFlow.
     */
    fun aplicarRegra70EDesbloquearFasesAvancadas(disciplineId: String): DesbloqueioFasesResult {
        val state = _uiState.value
        val discPhases = state.allPhases.filter { it.disciplineId == disciplineId }.sortedBy { it.phaseNumber }
        val materia = state.materiasAproveitamento[disciplineId]

        val isEligible = materia?.atingeRegra70 == true ||
                (materia != null && materia.aproveitamentoGeral >= Regra70BusinessCalculator.PONTO_DE_CORTE_REGRA_70) ||
                discPhases.any { it.phaseNumber >= 3 && (it.completed || it.bestScorePercent >= 70) }

        val thresholdAvancada = if (discPhases.size >= 4) Regra70BusinessCalculator.NUMERO_PRIMEIRA_FASE_AVANCADA else 3
        val phasesToUnlock = if (isEligible) {
            discPhases.filter { it.phaseNumber >= thresholdAvancada && !it.isUnlocked }.map { it.id }
        } else emptyList()

        if (phasesToUnlock.isNotEmpty()) {
            viewModelScope.launch {
                repository.updatePhasesUnlock(phasesToUnlock, true)
            }
        }

        val result = DesbloqueioFasesResult(
            isApproved = isEligible,
            scorePercent = materia?.aproveitamentoGeral ?: 0,
            unlockedAdvancedPhaseIds = phasesToUnlock,
            fasesAvancadasLiberadas = phasesToUnlock.isNotEmpty() || (materia?.temFaseAvancadaLiberada == true),
            mensagemNotificacao = if (isEligible) {
                if (phasesToUnlock.isNotEmpty()) {
                    "Regra dos 70% validada! ${phasesToUnlock.size} fase(s) avançada(s) liberada(s) nesta matéria."
                } else {
                    "Regra dos 70% ativa! Fases avançadas já estavam liberadas."
                }
            } else {
                "Aproveitamento insuficiente (${materia?.aproveitamentoGeral ?: 0}%). Requer 70% de acertos para desbloqueio das Fases Avançadas."
            },
            aproveitamentoAtualizado = materia
        )

        return result
    }

    fun resetPhasesAdmin() {
        viewModelScope.launch {
            repository.resetPhasesAdmin()
        }
    }

    fun selectDiscipline(disciplineId: String) {
        viewModelScope.launch {
            val disc = _uiState.value.disciplines.firstOrNull { it.disciplineId == disciplineId }
                ?: repository.getDisciplineSync(disciplineId)
            val selectedMateria = _uiState.value.materiasAproveitamento[disciplineId]

            _uiState.update {
                it.copy(
                    selectedDiscipline = disc,
                    selectedMateriaAproveitamento = selectedMateria,
                    screen = Screen.PhaseSelection(disciplineId)
                )
            }

            // Observe phases for selected discipline
            phasesJob?.cancel()
            phasesJob = viewModelScope.launch {
                repository.getPhasesByDiscipline(disciplineId).collectLatest { phasesList ->
                    _uiState.update { current ->
                        current.copy(phases = phasesList)
                    }
                }
            }
        }
    }

    fun startPhase(phaseId: String) {
        viewModelScope.launch {
            val disciplineId = _uiState.value.selectedDiscipline?.disciplineId ?: return@launch
            val phase = _uiState.value.phases.firstOrNull { it.id == phaseId }
            val questions = repository.getQuestionsByPhaseSync(phaseId)

            stopTimer()
            _uiState.update {
                it.copy(
                    selectedPhase = phase,
                    currentQuestions = questions,
                    currentQuestionIndex = 0,
                    selectedAlternative = null,
                    hasAnswered = false,
                    correctAnswersCount = 0,
                    elapsedSeconds = 0L,
                    screen = Screen.Playing(disciplineId, phaseId)
                )
            }
            startTimer()
        }
    }

    fun startPhaseDirectly(disciplineId: String, phaseId: String) {
        viewModelScope.launch {
            val disc = _uiState.value.disciplines.firstOrNull { it.disciplineId == disciplineId }
                ?: repository.getDisciplineSync(disciplineId)
            val phase = repository.getPhaseSync(phaseId)
            val questions = repository.getQuestionsByPhaseSync(phaseId)

            stopTimer()
            _uiState.update {
                it.copy(
                    selectedDiscipline = disc,
                    selectedPhase = phase,
                    currentQuestions = questions,
                    currentQuestionIndex = 0,
                    selectedAlternative = null,
                    hasAnswered = false,
                    correctAnswersCount = 0,
                    elapsedSeconds = 0L,
                    screen = Screen.Playing(disciplineId, phaseId)
                )
            }
            startTimer()
        }
    }

    fun selectAlternative(letter: String) {
        val state = _uiState.value
        if (state.hasAnswered) return // Block subsequent taps

        val currentQ = state.currentQuestion ?: return
        val isCorrect = letter.equals(currentQ.correctLetter, ignoreCase = true)
        val newCorrectCount = if (isCorrect) state.correctAnswersCount + 1 else state.correctAnswersCount

        _uiState.update {
            it.copy(
                selectedAlternative = letter,
                hasAnswered = true,
                correctAnswersCount = newCorrectCount
            )
        }

        medalhaStatsTracker?.onQuestionAnswered(isCorrect)

        viewModelScope.launch {
            if (isCorrect) {
                repository.recordCorrectAnswer(currentQ.questionId)
            } else {
                repository.recordWrongAnswer(
                    questionId = currentQ.questionId,
                    chosenLetter = letter,
                    correctLetter = currentQ.correctLetter,
                    disciplineId = currentQ.disciplineId,
                    phaseId = currentQ.phaseId
                )
            }
        }
    }

    fun nextQuestion() {
        val state = _uiState.value
        val nextIndex = state.currentQuestionIndex + 1

        if (nextIndex < state.currentQuestions.size) {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = nextIndex,
                    selectedAlternative = null,
                    hasAnswered = false
                )
            }
        } else {
            // End of phase
            stopTimer()
            finishPhase()
        }
    }

    private fun finishPhase() {
        viewModelScope.launch {
            val state = _uiState.value
            val totalQuestions = state.currentQuestions.size.coerceAtLeast(1)
            val correctCount = state.correctAnswersCount
            val scorePercent = ((correctCount.toDouble() / totalQuestions) * 100).toInt()
            val duration = state.elapsedSeconds
            val discId = state.selectedDiscipline?.disciplineId ?: ""
            val phaseId = state.selectedPhase?.id ?: ""
            val phaseNum = state.selectedPhase?.phaseNumber ?: 1
            val phaseTitle = state.selectedPhase?.title ?: "Fase"
            val discTitle = state.selectedDiscipline?.title ?: "Disciplina"

            val (isApproved, savedNextPhaseId) = repository.savePhaseResult(
                disciplineId = discId,
                phaseId = phaseId,
                scorePercent = scorePercent,
                durationSeconds = duration,
                totalQuestions = totalQuestions,
                correctCount = correctCount
            )

            // Avaliação de negócio da Regra dos 70% para liberação de Fases Avançadas
            val materia = state.materiasAproveitamento[discId]
            val discPhases = state.allPhases.filter { it.disciplineId == discId }
            val desbloqueioDecision = Regra70BusinessCalculator.avaliarDesbloqueio(
                scorePercent = scorePercent,
                currentPhaseNumber = phaseNum,
                allPhases = discPhases,
                aproveitamentoMateria = materia
            )

            val resolvedNextPhaseId = desbloqueioDecision.unlockedNextPhaseId ?: savedNextPhaseId

            if (desbloqueioDecision.unlockedAdvancedPhaseIds.isNotEmpty()) {
                repository.updatePhasesUnlock(desbloqueioDecision.unlockedAdvancedPhaseIds, true)
            }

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
                nextPhaseId = resolvedNextPhaseId,
                unlockedAdvancedPhases = desbloqueioDecision.unlockedAdvancedPhaseIds.isNotEmpty(),
                advancedPhasesCount = desbloqueioDecision.unlockedAdvancedPhaseIds.size
            )

            _uiState.update {
                it.copy(screen = Screen.PhaseResult(summary))
            }
        }
    }

    fun showPhaseResult(summary: PhaseSummary) {
        _uiState.update {
            it.copy(screen = Screen.PhaseResult(summary))
        }
    }

    fun forceSubmitSimulado() {
        stopTimer()
        finishPhase()
    }

    fun retryCurrentPhase() {
        val currentPhaseId = _uiState.value.selectedPhase?.id ?: return
        startPhase(currentPhaseId)
    }

    fun startNextPhase(nextPhaseId: String) {
        startPhase(nextPhaseId)
    }

    fun backToPhaseSelection() {
        stopTimer()
        val discId = _uiState.value.selectedDiscipline?.disciplineId ?: return
        _uiState.update {
            it.copy(
                screen = Screen.PhaseSelection(discId),
                selectedAlternative = null,
                hasAnswered = false
            )
        }
    }

    fun getPresetTestAccounts(): List<com.example.model.UserAccount> {
        return userManager?.getPresetTestAccounts() ?: emptyList()
    }

    fun getAllUsers(): List<com.example.model.UserAccount> {
        return userManager?.getAllUsers() ?: emptyList()
    }

    fun login(email: String, password: String): String? {
        val manager = userManager
        if (manager == null) {
            _uiState.update { it.copy(screen = Screen.Home) }
            return null
        }

        return when (val result = manager.authenticate(email, password)) {
            is com.example.data.UserAuthResult.Success -> {
                _uiState.update {
                    it.copy(
                        screen = Screen.Home,
                        currentUser = result.user
                    )
                }
                null
            }
            is com.example.data.UserAuthResult.Failure -> {
                result.message
            }
        }
    }

    fun registerUser(
        name: String,
        email: String,
        password: String,
        role: com.example.model.UserRole
    ): String? {
        val manager = userManager ?: return "Gerenciador de usuários indisponível."
        return when (val result = manager.registerUser(name, email, password, role)) {
            is com.example.data.UserAuthResult.Success -> {
                _uiState.update {
                    it.copy(
                        screen = Screen.Home,
                        currentUser = result.user
                    )
                }
                null
            }
            is com.example.data.UserAuthResult.Failure -> {
                result.message
            }
        }
    }

    fun logout() {
        stopTimer()
        userManager?.logout()
        _uiState.update {
            it.copy(
                screen = Screen.Login,
                currentUser = null,
                selectedDiscipline = null,
                selectedPhase = null,
                selectedAlternative = null,
                hasAnswered = false
            )
        }
    }

    fun backToHome() {
        stopTimer()
        _uiState.update {
            it.copy(
                screen = Screen.Home,
                selectedDiscipline = null,
                selectedPhase = null,
                selectedAlternative = null,
                hasAnswered = false
            )
        }
    }

    // Error Flashcards mode
    fun startErrorFlashcards() {
        viewModelScope.launch {
            repository.getWrongQuestions().collectLatest { wrongList ->
                _uiState.update {
                    it.copy(
                        wrongQuestions = wrongList,
                        currentWrongQuestionIndex = 0,
                        isFlashcardFlipped = false,
                        masteredInSessionCount = 0,
                        screen = Screen.ErrorFlashcards
                    )
                }
            }
        }
    }

    fun flipFlashcard() {
        _uiState.update { it.copy(isFlashcardFlipped = !it.isFlashcardFlipped) }
    }

    fun markErrorAsMastered(questionId: String) {
        viewModelScope.launch {
            repository.removeWrongAnswer(questionId)
            val state = _uiState.value
            val newMastered = state.masteredInSessionCount + 1
            val nextIndex = state.currentWrongQuestionIndex + 1

            if (nextIndex < state.wrongQuestions.size) {
                _uiState.update {
                    it.copy(
                        currentWrongQuestionIndex = nextIndex,
                        isFlashcardFlipped = false,
                        masteredInSessionCount = newMastered
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        screen = Screen.ErrorReviewCompleted(
                            totalReviewed = state.wrongQuestions.size,
                            masteredCount = newMastered,
                            remainingErrors = (state.wrongQuestions.size - newMastered).coerceAtLeast(0)
                        )
                    )
                }
            }
        }
    }

    fun keepErrorForReview() {
        val state = _uiState.value
        val nextIndex = state.currentWrongQuestionIndex + 1

        if (nextIndex < state.wrongQuestions.size) {
            _uiState.update {
                it.copy(
                    currentWrongQuestionIndex = nextIndex,
                    isFlashcardFlipped = false
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    screen = Screen.ErrorReviewCompleted(
                        totalReviewed = state.wrongQuestions.size,
                        masteredCount = state.masteredInSessionCount,
                        remainingErrors = (state.wrongQuestions.size - state.masteredInSessionCount).coerceAtLeast(0)
                    )
                )
            }
        }
    }

    fun openCadernoDeErros() {
        _uiState.update { it.copy(screen = Screen.CadernoDeErros) }
    }

    fun openVadeMecum(page: Int = 1) {
        _uiState.update { it.copy(screen = Screen.VadeMecum(initialPage = page)) }
    }

    fun deleteCadernoErro(item: CadernoDeErros) {
        viewModelScope.launch {
            repository.deleteCadernoErro(item)
        }
    }

    fun clearAllCadernoDeErros() {
        viewModelScope.launch {
            repository.clearAllCadernoDeErros()
        }
    }

    fun toggleTheme() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }

    fun setDarkMode(enabled: Boolean) {
        _uiState.update { it.copy(isDarkMode = enabled) }
    }

    fun toggleStudyTimer() {
        val currentRunning = _uiState.value.checkInState.isTimerRunning
        if (currentRunning) {
            studyTimerJob?.cancel()
            studyTimerJob = null
            checkInManager?.setTimerRunning(false)
        } else {
            checkInManager?.setTimerRunning(true)
            studyTimerJob?.cancel()
            studyTimerJob = viewModelScope.launch {
                while (true) {
                    delay(1000)
                    checkInManager?.addStudySeconds(1)
                }
            }
        }
    }

    fun complete15MinutesStudy() {
        checkInManager?.complete15MinutesStudy()
    }

    fun performCheckIn() {
        val message = checkInManager?.performCheckIn() ?: "Check-in realizado com sucesso!"
        _uiState.update { it.copy(checkInMessage = message) }
    }

    fun dismissCheckInMessage() {
        _uiState.update { it.copy(checkInMessage = null) }
    }

    fun dismissTodayCheckIn() {
        checkInManager?.dismissToday()
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000)
                _uiState.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }
                checkInManager?.addStudySeconds(1)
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
        studyTimerJob?.cancel()
        phasesJob?.cancel()
    }
}

class QuizViewModelFactory(
    private val repository: QuestionRepository,
    private val checkInManager: com.example.data.DailyCheckInManager? = null,
    private val medalhaStatsTracker: com.example.data.MedalhaStatsTracker? = null,
    private val userManager: com.example.data.UserManager? = null
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            return QuizViewModel(repository, checkInManager, medalhaStatsTracker, userManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
