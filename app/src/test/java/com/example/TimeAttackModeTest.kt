package com.example

import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.ProgressRecordEntity
import com.example.data.db.entity.QuestionEntity
import com.example.data.repository.SimuladoQuestionRepository
import com.example.model.Alternative
import com.example.ui.components.TimeAttackPreset
import com.example.ui.screens.StudyTimerMode
import com.example.viewmodel.SimuladoViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TimeAttackModeTest {

    private val testDispatcher = StandardTestDispatcher()

    private val sampleDiscipline = DisciplineEntity(
        disciplineId = "direito_penal",
        categoryId = "juridica",
        title = "Direito Penal",
        shortName = "Penal",
        description = "Crimes contra a pessoa e o patrimônio"
    )

    private val samplePhase = PhaseEntity(
        id = "penal_fase_1",
        disciplineId = "direito_penal",
        phaseNumber = 1,
        title = "Fase 1: Teoria do Crime",
        subtitle = "Tipicidade e Ilicitude",
        focusDescription = "Conceito analítico de crime",
        requiredScorePercent = 70,
        isUnlocked = true
    )

    private val sampleQuestions = listOf(
        QuestionEntity(
            questionId = "q1",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Quanto à teoria do crime adotada pelo Código Penal:",
            alternatives = listOf(
                Alternative("A", "Bipartida"),
                Alternative("B", "Tripartida"),
                Alternative("C", "Quadripartida")
            ),
            correctLetter = "B",
            legalBasis = "Art. 13 do CP",
            legalArticleOrPrecedent = "Código Penal Brasileiro",
            wrongAlternativesReasons = emptyMap()
        ),
        QuestionEntity(
            questionId = "q2",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "O dolo eventual ocorre quando:",
            alternatives = listOf(
                Alternative("A", "O agente prevê e aceita o risco"),
                Alternative("B", "O agente não prevê mas devia prever"),
                Alternative("C", "O agente confia sinceramente na não ocorrência")
            ),
            correctLetter = "A",
            legalBasis = "Art. 18, I, in fine do CP",
            legalArticleOrPrecedent = "Código Penal Brasileiro",
            wrongAlternativesReasons = emptyMap()
        )
    )

    private val fakeRepo = object : SimuladoQuestionRepository {
        override fun getDiscipline(disciplineId: String): Flow<DisciplineEntity?> = flowOf(sampleDiscipline)
        override suspend fun getDisciplineSync(disciplineId: String): DisciplineEntity? = sampleDiscipline
        override fun getPhasesByDiscipline(disciplineId: String): Flow<List<PhaseEntity>> = flowOf(listOf(samplePhase))
        override fun getPhase(phaseId: String): Flow<PhaseEntity?> = flowOf(samplePhase)
        override suspend fun getPhaseSync(phaseId: String): PhaseEntity? = samplePhase
        override fun getQuestionsByPhase(phaseId: String): Flow<List<QuestionEntity>> = flowOf(sampleQuestions)
        override suspend fun getQuestionsByPhaseSync(phaseId: String): List<QuestionEntity> = sampleQuestions
        override fun getQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>> = flowOf(sampleQuestions)
        override suspend fun getQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity> = sampleQuestions
        override fun getAllQuestions(): Flow<List<QuestionEntity>> = flowOf(sampleQuestions)
        override suspend fun getAllQuestionsSync(): List<QuestionEntity> = sampleQuestions
        override suspend fun getRandomQuestionsForDiscipline(disciplineId: String, limit: Int): List<QuestionEntity> = sampleQuestions
        override suspend fun getRandomQuestions(disciplineId: String?, limit: Int): List<QuestionEntity> = sampleQuestions
        override fun getWrongQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>> = flowOf(emptyList())
        override fun getWrongQuestions(): Flow<List<QuestionEntity>> = flowOf(emptyList())
        override fun getCadernoDeErros(): Flow<List<com.example.data.db.entity.CadernoDeErros>> = flowOf(emptyList())
        override suspend fun getQuestionById(questionId: String): QuestionEntity? = sampleQuestions.find { it.questionId == questionId }
        override suspend fun recordAnswer(questionId: String, chosenLetter: String, isCorrect: Boolean, disciplineId: String, phaseId: String) {}
        override suspend fun recordWrongAnswer(questionId: String, chosenLetter: String, correctLetter: String, disciplineId: String, phaseId: String) {}
        override suspend fun recordCorrectAnswer(questionId: String) {}
        override suspend fun removeWrongAnswer(questionId: String) {}
        override suspend fun insertQuestions(questions: List<QuestionEntity>) {}
        override suspend fun toggleMistakeResolved(item: com.example.data.db.entity.CadernoDeErros) {}
        override suspend fun savePhaseResult(disciplineId: String, phaseId: String, scorePercent: Int, durationSeconds: Long, totalQuestions: Int, correctCount: Int): Pair<Boolean, String?> = Pair(true, null)
        override suspend fun updatePhaseUnlock(phaseId: String, isUnlocked: Boolean) {}
        override suspend fun updatePhasesUnlock(phaseIds: List<String>, isUnlocked: Boolean) {}
        override fun getProgressRecordsByDiscipline(disciplineId: String): Flow<List<ProgressRecordEntity>> = flowOf(emptyList())
        override suspend fun getProgressRecordsByDisciplineSync(disciplineId: String): List<ProgressRecordEntity> = emptyList()
        override suspend fun deleteCadernoErro(item: com.example.data.db.entity.CadernoDeErros) {}
        override suspend fun clearAllCadernoDeErros() {}
        override fun getAllDisciplines(): Flow<List<DisciplineEntity>> = flowOf(listOf(sampleDiscipline))
        override suspend fun persistDownloadedQuestions(disciplineId: String, questions: List<QuestionEntity>): Int = questions.size
        override fun getDownloadedQuestionsCount(): Flow<Int> = flowOf(sampleQuestions.size)
        override suspend fun getDownloadedQuestionsCountSync(): Int = sampleQuestions.size
        override fun getDownloadedQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>> = flowOf(sampleQuestions)
        override suspend fun getDownloadedQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity> = sampleQuestions
        override suspend fun verifyAndEnsureAllQuestionsPersistedOffline(): com.example.data.OfflineStorageSummary =
            com.example.data.OfflineStorageSummary(totalDownloadedQuestions = sampleQuestions.size, totalDisciplinesReady = 1, isFullyOfflineReady = true)
        override fun observeOfflineSummary(): Flow<com.example.data.OfflineStorageSummary> =
            flowOf(com.example.data.OfflineStorageSummary(totalDownloadedQuestions = sampleQuestions.size, totalDisciplinesReady = 1, isFullyOfflineReady = true))
    }

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun timeAttackPresets_haveExpectedDurationSeconds() {
        assertEquals(30, TimeAttackPreset.BLITZ_30.seconds)
        assertEquals(45, TimeAttackPreset.RAPIDO_45.seconds)
        assertEquals(60, TimeAttackPreset.PADRAO_60.seconds)
        assertEquals(90, TimeAttackPreset.PROFUNDO_90.seconds)
    }

    @Test
    fun timeAttackMode_handlesQuestionTimeoutProperly() {
        val viewModel = SimuladoViewModel(fakeRepo)
        viewModel.initSimulado(sampleDiscipline, samplePhase, sampleQuestions)
        viewModel.setTimerMode(StudyTimerMode.TIME_ATTACK)

        val initialState = viewModel.uiState.value
        assertEquals(StudyTimerMode.TIME_ATTACK, initialState.timer.timerMode)
        assertEquals(60, initialState.timer.questionTimeLimitSeconds)
        assertEquals(60, initialState.timer.questionRemainingSeconds)
        assertFalse(initialState.hasAnswered)
        assertEquals(0, initialState.score.wrongCount)

        // Simula o timeout do cronômetro da questão
        viewModel.onQuestionTimedOut()

        val afterTimeout = viewModel.uiState.value
        assertTrue(afterTimeout.hasAnswered)
        assertEquals("TEMPO_ESGOTADO", afterTimeout.selectedAlternative)
        assertEquals(false, afterTimeout.isCurrentAnswerCorrect)
        assertEquals(1, afterTimeout.score.wrongCount)
        assertEquals(1, afterTimeout.score.totalAnswered)
        assertEquals(0, afterTimeout.score.correctCount)
        assertTrue(afterTimeout.timer.isQuestionTimeExpired)
        assertEquals(0, afterTimeout.timer.questionRemainingSeconds)
    }

    @Test
    fun timeAttackMode_resetsQuestionTimerOnNextQuestion() {
        val viewModel = SimuladoViewModel(fakeRepo)
        viewModel.initSimulado(sampleDiscipline, samplePhase, sampleQuestions)
        viewModel.setTimerMode(StudyTimerMode.TIME_ATTACK)

        // Usuário responde ou zera o tempo na questão 1
        viewModel.onQuestionTimedOut()
        assertTrue(viewModel.uiState.value.timer.isQuestionTimeExpired)

        // Avança para a questão 2
        viewModel.nextQuestion()

        val stateQuestion2 = viewModel.uiState.value
        assertEquals(1, stateQuestion2.progress.currentIndex)
        assertFalse("O cronômetro da nova questão não deve estar expirado", stateQuestion2.timer.isQuestionTimeExpired)
        assertEquals(60, stateQuestion2.timer.questionRemainingSeconds)
        assertFalse(stateQuestion2.hasAnswered)
    }

    @Test
    fun timeAttackMode_customLimitConfiguration() {
        val viewModel = SimuladoViewModel(fakeRepo)
        viewModel.initSimulado(sampleDiscipline, samplePhase, sampleQuestions)

        viewModel.setQuestionTimeLimit(45)
        assertEquals(45, viewModel.uiState.value.timer.questionTimeLimitSeconds)
        assertEquals(45, viewModel.uiState.value.timer.questionRemainingSeconds)

        viewModel.setQuestionTimeLimit(30)
        assertEquals(30, viewModel.uiState.value.timer.questionTimeLimitSeconds)
        assertEquals(30, viewModel.uiState.value.timer.questionRemainingSeconds)
    }
}
