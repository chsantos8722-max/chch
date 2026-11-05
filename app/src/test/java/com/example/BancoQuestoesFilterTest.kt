package com.example

import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.QuestionEntity
import com.example.data.repository.SimuladoQuestionRepository
import com.example.model.Alternative
import com.example.viewmodel.SimuladoViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class BancoQuestoesFilterTest {

    private val testDispatcher = StandardTestDispatcher()

    private val sampleDisciplinePenal = DisciplineEntity(
        disciplineId = "direito_penal",
        categoryId = "cat_policial",
        title = "Direito Penal",
        shortName = "Penal",
        description = "Teoria do Crime e Ilicitude",
        displayOrder = 2
    )

    private val sampleDisciplineProcPenal = DisciplineEntity(
        disciplineId = "direito_processual_penal",
        categoryId = "cat_policial",
        title = "Direito Processual Penal",
        shortName = "Proc. Penal",
        description = "Inquérito e Prisão em Flagrante",
        displayOrder = 3
    )

    private val sampleQuestions = listOf(
        QuestionEntity(
            questionId = "penal_q1",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "O consentimento do ofendido pode funcionar como causa supralegal de exclusão da ilicitude quando se tratar de bens jurídicos disponíveis.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Doutrina pacífica e jurisprudência dos Tribunais Superiores.",
            legalArticleOrPrecedent = "Art. 23 do Código Penal",
            wrongAlternativesReasons = mapOf("E" to "Afirmação correta.")
        ),
        QuestionEntity(
            questionId = "penal_q2",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "O peculato culposo admite a reparação do dano com extinção da punibilidade se efetuada antes da sentença irrecorrível.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Art. 312, § 3º do CP.",
            legalArticleOrPrecedent = "Art. 312, § 3º do CP",
            wrongAlternativesReasons = mapOf("E" to "Item em perfeita consonância com o Código Penal.")
        ),
        QuestionEntity(
            questionId = "proc_q1",
            phaseId = "proc_penal_fase_1",
            disciplineId = "direito_processual_penal",
            statement = "A autoridade policial não poderá mandar arquivar autos de inquérito policial.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Princípio da indisponibilidade do IP.",
            legalArticleOrPrecedent = "Art. 17 do CPP",
            wrongAlternativesReasons = mapOf("E" to "Artigo 17 expressamente proíbe.")
        )
    )

    private val fakeRepo = object : SimuladoQuestionRepository {
        override fun getAllDisciplines(): Flow<List<DisciplineEntity>> = flowOf(listOf(sampleDisciplinePenal, sampleDisciplineProcPenal))
        override fun getDiscipline(disciplineId: String): Flow<DisciplineEntity?> = flowOf(
            if (disciplineId == "direito_penal") sampleDisciplinePenal else sampleDisciplineProcPenal
        )
        override suspend fun getDisciplineSync(disciplineId: String): DisciplineEntity? =
            if (disciplineId == "direito_penal") sampleDisciplinePenal else sampleDisciplineProcPenal

        override fun getPhasesByDiscipline(disciplineId: String): Flow<List<PhaseEntity>> = flowOf(emptyList())
        override fun getPhase(phaseId: String): Flow<PhaseEntity?> = flowOf(null)
        override suspend fun getPhaseSync(phaseId: String): PhaseEntity? = null
        override fun getQuestionsByPhase(phaseId: String): Flow<List<QuestionEntity>> = flowOf(sampleQuestions.filter { it.phaseId == phaseId })
        override suspend fun getQuestionsByPhaseSync(phaseId: String): List<QuestionEntity> = sampleQuestions.filter { it.phaseId == phaseId }
        override fun getQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>> = flowOf(sampleQuestions.filter { it.disciplineId == disciplineId })
        override suspend fun getQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity> = sampleQuestions.filter { it.disciplineId == disciplineId }
        override fun getAllQuestions(): Flow<List<QuestionEntity>> = flowOf(sampleQuestions)
        override suspend fun getAllQuestionsSync(): List<QuestionEntity> = sampleQuestions
        override suspend fun getRandomQuestionsForDiscipline(disciplineId: String, limit: Int): List<QuestionEntity> = sampleQuestions.filter { it.disciplineId == disciplineId }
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
        override fun getProgressRecordsByDiscipline(disciplineId: String): Flow<List<com.example.data.db.entity.ProgressRecordEntity>> = flowOf(emptyList())
        override suspend fun getProgressRecordsByDisciplineSync(disciplineId: String): List<com.example.data.db.entity.ProgressRecordEntity> = emptyList()
        override suspend fun deleteCadernoErro(item: com.example.data.db.entity.CadernoDeErros) {}
        override suspend fun clearAllCadernoDeErros() {}
        override suspend fun persistDownloadedQuestions(disciplineId: String, questions: List<QuestionEntity>): Int = questions.size
        override fun getDownloadedQuestionsCount(): Flow<Int> = flowOf(sampleQuestions.size)
        override suspend fun getDownloadedQuestionsCountSync(): Int = sampleQuestions.size
        override fun getDownloadedQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>> = flowOf(sampleQuestions.filter { it.disciplineId == disciplineId })
        override suspend fun getDownloadedQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity> = sampleQuestions.filter { it.disciplineId == disciplineId }
        override suspend fun verifyAndEnsureAllQuestionsPersistedOffline(): com.example.data.OfflineStorageSummary =
            com.example.data.OfflineStorageSummary(totalDownloadedQuestions = sampleQuestions.size, totalDisciplinesReady = 2, isFullyOfflineReady = true)
        override fun observeOfflineSummary(): Flow<com.example.data.OfflineStorageSummary> =
            flowOf(com.example.data.OfflineStorageSummary(totalDownloadedQuestions = sampleQuestions.size, totalDisciplinesReady = 2, isFullyOfflineReady = true))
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
    fun filterQuestionsByDiscipline_accuratelyFiltersList() {
        val penalOnly = sampleQuestions.filter { it.disciplineId == "direito_penal" }
        assertEquals(2, penalOnly.size)
        assertTrue(penalOnly.all { it.disciplineId == "direito_penal" })

        val procPenalOnly = sampleQuestions.filter { it.disciplineId == "direito_processual_penal" }
        assertEquals(1, procPenalOnly.size)
        assertEquals("proc_q1", procPenalOnly.first().questionId)
    }

    @Test
    fun filterQuestionsByTopicPhase_accuratelyFiltersTopic() {
        val topic1Questions = sampleQuestions.filter { it.phaseId == "penal_fase_1" }
        assertEquals(1, topic1Questions.size)
        assertEquals("penal_q1", topic1Questions.first().questionId)
    }

    @Test
    fun searchQuestionsByKeyword_matchesTextAndLegalArticle() {
        val queryArticle = "Art. 17"
        val articleMatches = sampleQuestions.filter {
            it.statement.contains(queryArticle, ignoreCase = true) ||
                it.legalArticleOrPrecedent.contains(queryArticle, ignoreCase = true)
        }
        assertEquals(1, articleMatches.size)
        assertEquals("proc_q1", articleMatches.first().questionId)

        val queryConcept = "peculato"
        val conceptMatches = sampleQuestions.filter {
            it.statement.contains(queryConcept, ignoreCase = true) ||
                it.legalBasis.contains(queryConcept, ignoreCase = true)
        }
        assertEquals(1, conceptMatches.size)
        assertEquals("penal_q2", conceptMatches.first().questionId)
    }

    @Test
    fun startSimuladoCustomTopic_configuresStudySessionProperly() = runTest {
        val viewModel = SimuladoViewModel(fakeRepo)
        val targetTopic = "Teoria do Crime e Ilicitude"
        val targetQuestions = listOf(sampleQuestions[0])

        viewModel.startSimuladoCustomTopic(
            disciplineId = "direito_penal",
            topicTitle = targetTopic,
            questions = targetQuestions
        )

        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(1, state.questions.size)
        assertEquals("penal_q1", state.currentQuestion?.questionId)
        assertTrue(state.phase?.title?.contains("Teoria do Crime") == true)
        assertEquals(1, state.progress.totalQuestions)
        assertNotNull(state.discipline)
        assertEquals("Direito Penal", state.discipline?.title)
    }
}
