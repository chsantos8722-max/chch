package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.OfflineQuestionPersistenceManager
import com.example.data.db.AppDatabase
import com.example.data.db.entity.CategoryEntity
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.QuestionEntity
import com.example.model.Alternative
import com.example.util.NetworkConnectivityHelper
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class OfflineQuestionPersistenceTest {

    private lateinit var database: AppDatabase
    private lateinit var context: Context
    private lateinit var offlineManager: OfflineQuestionPersistenceManager

    @Before
    fun setup() = runBlocking {
        context = ApplicationProvider.getApplicationContext()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        offlineManager = OfflineQuestionPersistenceManager(database, context)

        // Seed base category, discipline, and phase
        val category = CategoryEntity(
            categoryId = "cat_policial",
            title = "Carreiras Policiais",
            subtitle = "Edital PF/PRF",
            displayOrder = 1
        )
        database.categoryDao().insertCategories(listOf(category))

        val discipline = DisciplineEntity(
            disciplineId = "contabilidade",
            categoryId = "cat_policial",
            title = "Contabilidade e Arquivologia",
            shortName = "Contabilidade",
            description = "Balanço, DRE e Escrituração",
            displayOrder = 10,
            isDownloadedForOffline = true,
            totalQuestionsCount = 0,
            lastSyncTimestamp = 0L
        )
        database.disciplineDao().insertDisciplines(listOf(discipline))

        val phase = PhaseEntity(
            id = "contabilidade_fase_1",
            disciplineId = "contabilidade",
            phaseNumber = 1,
            title = "Fase 01: Balanço Patrimonial",
            subtitle = "Nível Inicial",
            focusDescription = "Ativo, Passivo e PL",
            requiredScorePercent = 70,
            isUnlocked = true
        )
        database.phaseDao().insertPhases(listOf(phase))
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun persistDownloadedQuestions_savesInRoomDatabaseSuccessfully() = runBlocking {
        val downloadedQuestions = listOf(
            QuestionEntity(
                questionId = "down_q1",
                phaseId = "contabilidade_fase_1",
                disciplineId = "contabilidade",
                statement = "O Balanço Patrimonial evidencia qualitativa e quantitativamente a posição patrimonial e financeira da entidade.",
                alternatives = listOf(
                    Alternative("C", "Certo"),
                    Alternative("E", "Errado")
                ),
                correctLetter = "C",
                legalBasis = "Art. 178 da Lei 6.404/76 e NBC TG Estrutura Conceitual.",
                legalArticleOrPrecedent = "Lei 6.404/76",
                wrongAlternativesReasons = mapOf("E" to "Afirmação em perfeita consonância com a Lei das S/A."),
                isDownloaded = false, // simulating incoming remote question
                downloadedAt = 0L
            ),
            QuestionEntity(
                questionId = "down_q2",
                phaseId = "contabilidade_fase_1",
                disciplineId = "contabilidade",
                statement = "O Ativo Circulante compreende as disponibilidades e direitos realizáveis no curso do exercício social subsequente.",
                alternatives = listOf(
                    Alternative("C", "Certo"),
                    Alternative("E", "Errado")
                ),
                correctLetter = "C",
                legalBasis = "Art. 179 da Lei 6.404/76.",
                legalArticleOrPrecedent = "Art. 179 Lei 6.404/76",
                wrongAlternativesReasons = mapOf("E" to "Item correto conforme a lei."),
                isDownloaded = false,
                downloadedAt = 0L
            )
        )

        // Persiste as questões baixadas no Room Database
        val persistedCount = offlineManager.persistDownloadedQuestions(
            disciplineId = "contabilidade",
            questions = downloadedQuestions,
            sourceType = "download"
        )

        assertEquals(2, persistedCount)

        // Verifica recuperação direta do SQLite via Room DAO
        val allDownloaded = database.questionDao().getAllDownloadedQuestionsSync()
        assertEquals(2, allDownloaded.size)
        assertTrue(allDownloaded.all { it.isDownloaded })
        assertTrue(allDownloaded.all { it.downloadedAt > 0 })

        // Verifica se estão disponíveis por disciplina
        val byDiscipline = database.questionDao().getDownloadedQuestionsByDisciplineSync("contabilidade")
        assertEquals(2, byDiscipline.size)
        assertEquals("down_q1", byDiscipline[0].questionId)

        // Verifica se a disciplina foi atualizada com o status offline
        val updatedDiscipline = database.disciplineDao().getDisciplineSync("contabilidade")
        assertNotNull(updatedDiscipline)
        assertTrue(updatedDiscipline!!.isDownloadedForOffline)
        assertEquals(2, updatedDiscipline.totalQuestionsCount)
        assertTrue(updatedDiscipline.lastSyncTimestamp > 0)
    }

    @Test
    fun offlinePersistenceManager_verifiesAllQuestionsStoredLocally() = runBlocking {
        // Insere questões existentes
        val questions = listOf(
            QuestionEntity(
                questionId = "local_q1",
                phaseId = "contabilidade_fase_1",
                disciplineId = "contabilidade",
                statement = "Patrimônio Líquido é o interesse residual nos ativos da entidade depois de deduzidos todos os seus passivos.",
                alternatives = listOf(
                    Alternative("C", "Certo"),
                    Alternative("E", "Errado")
                ),
                correctLetter = "C",
                legalBasis = "CPC 00 (R2) Pronunciamento Técnico.",
                legalArticleOrPrecedent = "CPC 00",
                wrongAlternativesReasons = mapOf()
            )
        )
        database.questionDao().insertQuestions(questions)

        // Executa verificação e garantia de persistência offline
        val summary = offlineManager.verifyAndEnsureAllQuestionsPersistedOffline()

        assertTrue(summary.totalDownloadedQuestions >= 1)
        assertTrue(summary.totalDisciplinesReady >= 1)
        assertEquals(1, summary.totalDisciplines)
        assertTrue(summary.isFullyOfflineReady)

        // Testa recuperação segura para fases em modo offline
        val offlinePhaseQuestions = offlineManager.getOfflineQuestionsForPhase("contabilidade_fase_1")
        assertEquals(1, offlinePhaseQuestions.size)
        assertEquals("local_q1", offlinePhaseQuestions[0].questionId)
        assertEquals("CPC 00", offlinePhaseQuestions[0].legalArticleOrPrecedent)
    }

    @Test
    fun networkConnectivityHelper_handlesGracefully() {
        // Verifica que o helper não lança exceções com contexto de teste ou nulo
        val isAvailableNull = NetworkConnectivityHelper.isNetworkAvailable(null)
        assertFalse(isAvailableNull)

        // Contexto Android
        val isAvailable = NetworkConnectivityHelper.isNetworkAvailable(context)
        // Robolectric provides a mock connectivity service
        assertTrue(isAvailable || !isAvailable) // doesn't throw
    }
}
