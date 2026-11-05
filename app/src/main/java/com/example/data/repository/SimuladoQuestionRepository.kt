package com.example.data.repository

import com.example.data.OfflineStorageSummary
import com.example.data.db.entity.CadernoDeErros
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.ProgressRecordEntity
import com.example.data.db.entity.QuestionEntity
import kotlinx.coroutines.flow.Flow

/**
 * Contrato de repositório para gerenciar a busca, filtragem e persistência
 * das questões das matérias policiais (PRF, PF, Agente e Escrivão).
 *
 * Fornece operações reativas com Kotlin Flow e métodos assíncronos (suspend)
 * perfeitamente integrados com o SimuladoViewModel e a arquitetura do app.
 */
interface SimuladoQuestionRepository {

    // --- Disciplinas e Matérias ---

    /**
     * Observa todas as disciplinas policiais disponíveis no edital.
     */
    fun getAllDisciplines(): Flow<List<DisciplineEntity>>

    /**
     * Observa uma disciplina específica pelo seu identificador único.
     */
    fun getDiscipline(disciplineId: String): Flow<DisciplineEntity?>

    /**
     * Busca síncrona/direta de uma disciplina para inicialização rápida de simulados.
     */
    suspend fun getDisciplineSync(disciplineId: String): DisciplineEntity?

    // --- Fases e Blocos de Simulado ---

    /**
     * Observa as fases/blocos de simulado de uma matéria específica.
     */
    fun getPhasesByDiscipline(disciplineId: String): Flow<List<PhaseEntity>>

    /**
     * Observa uma fase específica com seus parâmetros e status de desbloqueio.
     */
    fun getPhase(phaseId: String): Flow<PhaseEntity?>

    /**
     * Busca direta de uma fase para inicialização de simulados.
     */
    suspend fun getPhaseSync(phaseId: String): PhaseEntity?

    // --- Busca de Questões (Por Fase, Matéria, Aleatórias ou Caderno de Erros) ---

    /**
     * Observa a lista de questões pertencentes a uma determinada fase.
     */
    fun getQuestionsByPhase(phaseId: String): Flow<List<QuestionEntity>>

    /**
     * Busca síncrona/direta de todas as questões da fase para o SimuladoViewModel.
     */
    suspend fun getQuestionsByPhaseSync(phaseId: String): List<QuestionEntity>

    /**
     * Observa todas as questões de uma matéria/disciplina inteira.
     */
    fun getQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>>

    /**
     * Observa todas as questões cadastradas de todas as disciplinas do edital.
     */
    fun getAllQuestions(): Flow<List<QuestionEntity>>

    /**
     * Busca síncrona de todas as questões cadastradas para filtros e pasta de questões.
     */
    suspend fun getAllQuestionsSync(): List<QuestionEntity>

    /**
     * Busca direta de todas as questões cadastradas para uma disciplina específica.
     */
    suspend fun getQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity>

    /**
     * Retorna uma seleção aleatória de questões de uma matéria para simulados personalizados.
     */
    suspend fun getRandomQuestionsForDiscipline(disciplineId: String, limit: Int): List<QuestionEntity>

    /**
     * Retorna uma seleção aleatória de questões de uma matéria ou mista de todas as matérias (Time Attack).
     */
    suspend fun getRandomQuestions(disciplineId: String?, limit: Int): List<QuestionEntity>

    /**
     * Observa questões erradas pelo usuário em uma matéria específica.
     */
    fun getWrongQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>>

    /**
     * Observa todas as questões marcadas no caderno de erros do usuário.
     */
    fun getWrongQuestions(): Flow<List<QuestionEntity>>

    /**
     * Observa o Caderno de Erros completo com fundamentação jurídica e comentários.
     */
    fun getCadernoDeErros(): Flow<List<CadernoDeErros>>

    /**
     * Obtém uma questão detalhada pelo seu ID.
     */
    suspend fun getQuestionById(questionId: String): QuestionEntity?

    // --- Persistência de Respostas e Desempenho no Simulado ---

    /**
     * Registra o resultado da resolução de uma questão individual durante o simulado.
     */
    suspend fun recordAnswer(
        questionId: String,
        chosenLetter: String,
        isCorrect: Boolean,
        disciplineId: String = "",
        phaseId: String = ""
    )

    /**
     * Persiste o acerto de uma questão, incrementando a métrica de acertos.
     */
    suspend fun recordCorrectAnswer(questionId: String)

    /**
     * Persiste o erro de uma questão e a registra no Caderno de Erros com justificativa jurídica.
     */
    suspend fun recordWrongAnswer(
        questionId: String,
        chosenLetter: String = "",
        correctLetter: String = "",
        disciplineId: String = "",
        phaseId: String = ""
    )

    /**
     * Salva o resultado consolidado do simulado/fase:
     * - Registra a sessão de estudo e tempo decorrido
     * - Aplica a "Regra dos 70%" para aprovação
     * - Desbloqueia automaticamente a próxima fase da matéria se aprovado
     *
     * @return Pair(isApproved, nextPhaseId)
     */
    suspend fun savePhaseResult(
        disciplineId: String,
        phaseId: String,
        scorePercent: Int,
        durationSeconds: Long,
        totalQuestions: Int,
        correctCount: Int
    ): Pair<Boolean, String?>

    /**
     * Insere ou atualiza um lote de questões no banco de dados.
     */
    suspend fun insertQuestions(questions: List<QuestionEntity>)

    /**
     * Remove uma questão do caderno de erros após acerto ou revisão.
     */
    suspend fun removeWrongAnswer(questionId: String)

    /**
     * Remove um item específico do Caderno de Erros.
     */
    suspend fun deleteCadernoErro(item: CadernoDeErros)

    /**
     * Limpa todo o Caderno de Erros.
     */
    suspend fun clearAllCadernoDeErros()

    /**
     * Alterna o status de resolvido de um item no Caderno de Erros.
     */
    suspend fun toggleMistakeResolved(item: CadernoDeErros)

    // --- Controle de Desbloqueio e Regra dos 70% ---

    /**
     * Atualiza o status de desbloqueio de uma fase individual.
     */
    suspend fun updatePhaseUnlock(phaseId: String, isUnlocked: Boolean = true)

    /**
     * Atualiza o status de desbloqueio de múltiplas fases (ex: liberação em lote de Fases Avançadas).
     */
    suspend fun updatePhasesUnlock(phaseIds: List<String>, isUnlocked: Boolean = true)

    /**
     * Observa o histórico de resoluções e pontuações de uma matéria específica.
     */
    fun getProgressRecordsByDiscipline(disciplineId: String): Flow<List<ProgressRecordEntity>>

    /**
     * Busca síncrona dos registros de progresso de uma matéria.
     */
    suspend fun getProgressRecordsByDisciplineSync(disciplineId: String): List<ProgressRecordEntity>

    // --- Persistência de Questões Offline / Baixadas (Room) ---

    /**
     * Persiste localmente um lote de questões baixadas no SQLite via Room.
     */
    suspend fun persistDownloadedQuestions(disciplineId: String, questions: List<QuestionEntity>): Int

    /**
     * Observa a contagem total de questões salvas e disponíveis offline.
     */
    fun getDownloadedQuestionsCount(): Flow<Int>

    /**
     * Busca síncrona da quantidade de questões baixadas no Room.
     */
    suspend fun getDownloadedQuestionsCountSync(): Int

    /**
     * Observa questões baixadas de uma matéria específica.
     */
    fun getDownloadedQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>>

    /**
     * Busca síncrona de questões baixadas para uma matéria.
     */
    suspend fun getDownloadedQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity>

    /**
     * Garante que todas as questões do edital estejam persistidas e marcadas como disponíveis offline.
     */
    suspend fun verifyAndEnsureAllQuestionsPersistedOffline(): OfflineStorageSummary

    /**
     * Observa o resumo reativo do armazenamento offline no Room.
     */
    fun observeOfflineSummary(): Flow<OfflineStorageSummary>
}
