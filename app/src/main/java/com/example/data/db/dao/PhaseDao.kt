package com.example.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.PhaseWithQuestions
import kotlinx.coroutines.flow.Flow

@Dao
interface PhaseDao {

    @Query("SELECT * FROM phases WHERE disciplineId = :disciplineId ORDER BY phaseNumber ASC")
    fun getPhasesByDiscipline(disciplineId: String): Flow<List<PhaseEntity>>

    @Query("SELECT * FROM phases WHERE disciplineId = :disciplineId ORDER BY phaseNumber ASC")
    suspend fun getPhasesByDisciplineSync(disciplineId: String): List<PhaseEntity>

    @Query("SELECT * FROM phases WHERE id = :id LIMIT 1")
    fun getPhase(id: String): Flow<PhaseEntity?>

    @Query("SELECT * FROM phases WHERE id = :id LIMIT 1")
    suspend fun getPhaseSync(id: String): PhaseEntity?

    @Transaction
    @Query("SELECT * FROM phases WHERE id = :id LIMIT 1")
    fun getPhaseWithQuestions(id: String): Flow<PhaseWithQuestions?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhases(phases: List<PhaseEntity>)

    @Query("UPDATE phases SET isUnlocked = :isUnlocked WHERE id = :id")
    suspend fun updatePhaseUnlock(id: String, isUnlocked: Boolean)

    @Query("UPDATE phases SET isUnlocked = :isUnlocked WHERE id IN (:ids)")
    suspend fun updatePhasesUnlock(ids: List<String>, isUnlocked: Boolean)

    @Query("""
        UPDATE phases 
        SET bestScorePercent = CASE WHEN :scorePercent > bestScorePercent THEN :scorePercent ELSE bestScorePercent END,
            lastStudyDurationSeconds = :durationSeconds,
            completed = CASE WHEN :completed = 1 THEN 1 ELSE completed END
        WHERE id = :id
    """)
    suspend fun recordPhaseResult(id: String, scorePercent: Int, durationSeconds: Long, completed: Boolean)

    @Query("SELECT * FROM phases ORDER BY disciplineId, phaseNumber ASC")
    fun getAllPhases(): Flow<List<PhaseEntity>>

    @Query("SELECT * FROM phases ORDER BY disciplineId, phaseNumber ASC")
    suspend fun getAllPhasesSync(): List<PhaseEntity>

    @Query("SELECT COUNT(*) FROM phases")
    suspend fun getPhaseCount(): Int

    @Query("""
        UPDATE phases 
        SET completed = 0,
            bestScorePercent = 0,
            isUnlocked = CASE WHEN phaseNumber = 1 THEN 1 ELSE 0 END
    """)
    suspend fun resetAllPhasesAdmin()

    @Query("DELETE FROM phases WHERE id = :id")
    suspend fun deletePhaseById(id: String)

    @Query("DELETE FROM phases WHERE disciplineId = :disciplineId")
    suspend fun deletePhasesByDiscipline(disciplineId: String)
}

