package com.example.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.DisciplineWithPhases
import kotlinx.coroutines.flow.Flow

@Dao
interface DisciplineDao {

    @Query("SELECT * FROM disciplines ORDER BY displayOrder ASC")
    fun getAllDisciplines(): Flow<List<DisciplineEntity>>

    @Query("SELECT * FROM disciplines ORDER BY displayOrder ASC")
    suspend fun getAllDisciplinesSync(): List<DisciplineEntity>

    @Query("SELECT * FROM disciplines WHERE categoryId = :categoryId ORDER BY displayOrder ASC")
    fun getDisciplinesByCategory(categoryId: String): Flow<List<DisciplineEntity>>

    @Query("SELECT * FROM disciplines WHERE disciplineId = :disciplineId LIMIT 1")
    fun getDiscipline(disciplineId: String): Flow<DisciplineEntity?>

    @Query("SELECT * FROM disciplines WHERE disciplineId = :disciplineId LIMIT 1")
    suspend fun getDisciplineSync(disciplineId: String): DisciplineEntity?

    @Transaction
    @Query("SELECT * FROM disciplines WHERE disciplineId = :disciplineId LIMIT 1")
    fun getDisciplineWithPhases(disciplineId: String): Flow<DisciplineWithPhases?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDisciplines(disciplines: List<DisciplineEntity>)

    @Update
    suspend fun updateDiscipline(discipline: DisciplineEntity)

    @Query("SELECT COUNT(*) FROM disciplines")
    suspend fun getDisciplineCount(): Int

    @Query("""
        UPDATE disciplines 
        SET isDownloadedForOffline = :isDownloaded,
            totalQuestionsCount = :count,
            lastSyncTimestamp = :lastSync
        WHERE disciplineId = :disciplineId
    """)
    suspend fun updateDisciplineOfflineStatus(disciplineId: String, isDownloaded: Boolean, count: Int, lastSync: Long)

    @Query("UPDATE disciplines SET totalQuestionsCount = :count WHERE disciplineId = :disciplineId")
    suspend fun updateDisciplineQuestionCount(disciplineId: String, count: Int)

    @Query("SELECT * FROM disciplines WHERE isDownloadedForOffline = 1 ORDER BY displayOrder ASC")
    fun getOfflineAvailableDisciplines(): Flow<List<DisciplineEntity>>
}
