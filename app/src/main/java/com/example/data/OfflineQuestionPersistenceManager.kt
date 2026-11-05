package com.example.data

import android.content.Context
import com.example.data.db.AppDatabase
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.QuestionEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class DisciplineOfflineStatus(
    val disciplineId: String,
    val title: String,
    val shortName: String,
    val downloadedQuestionsCount: Int,
    val isReadyForOffline: Boolean,
    val lastSyncTimestamp: Long
)

data class OfflineStorageSummary(
    val totalDownloadedQuestions: Int = 0,
    val totalDisciplinesReady: Int = 0,
    val totalDisciplines: Int = 11,
    val isFullyOfflineReady: Boolean = false,
    val lastSyncFormatted: String = "Sincronizado",
    val disciplines: List<DisciplineOfflineStatus> = emptyList()
)

/**
 * Gerenciador de persistência local de questões baixadas no Room Database.
 * Garante que o concurseiro policial possa resolver simulados, avançar fases e revisar erros
 * de forma 100% autônoma e fluida mesmo em locais sem acesso à internet.
 */
class OfflineQuestionPersistenceManager(
    private val database: AppDatabase,
    private val context: Context? = null
) {
    private val questionDao = database.questionDao()
    private val disciplineDao = database.disciplineDao()

    /**
     * Persiste em lote um conjunto de questões baixadas no SQLite via Room.
     * Marca automaticamente as questões como disponíveis para estudo offline.
     */
    suspend fun persistDownloadedQuestions(
        disciplineId: String,
        questions: List<QuestionEntity>,
        sourceType: String = "download"
    ): Int = withContext(Dispatchers.IO) {
        if (questions.isEmpty()) return@withContext 0

        val now = System.currentTimeMillis()
        val preparedQuestions = questions.map { q ->
            q.copy(
                isDownloaded = true,
                downloadedAt = if (q.downloadedAt > 0) q.downloadedAt else now,
                sourceType = sourceType
            )
        }

        questionDao.insertDownloadedQuestions(preparedQuestions)

        val updatedCount = questionDao.getDownloadedCountByDisciplineSync(disciplineId)
        disciplineDao.updateDisciplineOfflineStatus(
            disciplineId = disciplineId,
            isDownloaded = true,
            count = updatedCount,
            lastSync = now
        )

        preparedQuestions.size
    }

    /**
     * Garante que todas as questões atualmente cadastradas no Room estejam marcadas
     * como baixadas e disponíveis para prática offline.
     */
    suspend fun verifyAndEnsureAllQuestionsPersistedOffline(): OfflineStorageSummary = withContext(Dispatchers.IO) {
        val disciplines = disciplineDao.getAllDisciplinesSync()
        val now = System.currentTimeMillis()

        for (discipline in disciplines) {
            val count = questionDao.getQuestionsByDisciplineCount(discipline.disciplineId)
            if (count > 0) {
                questionDao.markDisciplineDownloaded(discipline.disciplineId, now)
                disciplineDao.updateDisciplineOfflineStatus(
                    disciplineId = discipline.disciplineId,
                    isDownloaded = true,
                    count = count,
                    lastSync = now
                )
            }
        }

        val totalDownloaded = questionDao.getDownloadedQuestionsCountSync()
        val statusList = disciplines.map { d ->
            val count = questionDao.getDownloadedCountByDisciplineSync(d.disciplineId)
            DisciplineOfflineStatus(
                disciplineId = d.disciplineId,
                title = d.title,
                shortName = d.shortName,
                downloadedQuestionsCount = count,
                isReadyForOffline = count > 0,
                lastSyncTimestamp = now
            )
        }

        OfflineStorageSummary(
            totalDownloadedQuestions = totalDownloaded,
            totalDisciplinesReady = statusList.count { it.isReadyForOffline },
            totalDisciplines = disciplines.size,
            isFullyOfflineReady = totalDownloaded > 0 && statusList.all { it.isReadyForOffline },
            lastSyncFormatted = formatTimestamp(now),
            disciplines = statusList
        )
    }

    /**
     * Observa o resumo da persistência de armazenamento offline no Room.
     */
    fun observeOfflineSummary(): Flow<OfflineStorageSummary> {
        return combine(
            questionDao.getDownloadedQuestionsCount(),
            disciplineDao.getAllDisciplines()
        ) { totalDownloaded, disciplines ->
            val statusList = disciplines.map { d ->
                DisciplineOfflineStatus(
                    disciplineId = d.disciplineId,
                    title = d.title,
                    shortName = d.shortName,
                    downloadedQuestionsCount = d.totalQuestionsCount,
                    isReadyForOffline = d.isDownloadedForOffline && d.totalQuestionsCount > 0,
                    lastSyncTimestamp = d.lastSyncTimestamp
                )
            }

            OfflineStorageSummary(
                totalDownloadedQuestions = totalDownloaded,
                totalDisciplinesReady = statusList.count { it.isReadyForOffline },
                totalDisciplines = disciplines.size,
                isFullyOfflineReady = totalDownloaded > 0 && (statusList.count { it.isReadyForOffline } >= 10),
                lastSyncFormatted = formatTimestamp(disciplines.maxOfOrNull { it.lastSyncTimestamp } ?: System.currentTimeMillis()),
                disciplines = statusList
            )
        }.flowOn(Dispatchers.Default)
    }

    /**
     * Obtém as questões de uma fase garantindo integridade para resolução sem internet.
     */
    suspend fun getOfflineQuestionsForPhase(phaseId: String): List<QuestionEntity> = withContext(Dispatchers.IO) {
        val downloaded = questionDao.getDownloadedQuestionsByPhaseSync(phaseId)
        if (downloaded.isNotEmpty()) {
            downloaded
        } else {
            questionDao.getQuestionsByPhaseSync(phaseId)
        }
    }

    /**
     * Obtém as questões de uma matéria garantindo integridade para resolução sem internet.
     */
    suspend fun getOfflineQuestionsForDiscipline(disciplineId: String): List<QuestionEntity> = withContext(Dispatchers.IO) {
        val downloaded = questionDao.getDownloadedQuestionsByDisciplineSync(disciplineId)
        if (downloaded.isNotEmpty()) {
            downloaded
        } else {
            questionDao.getQuestionsByDisciplineSync(disciplineId)
        }
    }

    private fun formatTimestamp(timestamp: Long): String {
        if (timestamp <= 0L) return "Não sincronizado"
        return try {
            val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("pt-BR"))
            sdf.format(Date(timestamp))
        } catch (e: Exception) {
            "Sincronizado"
        }
    }
}
