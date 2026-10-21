package com.example.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.db.entity.ProgressRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressRecordDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: ProgressRecordEntity)

    @Query("SELECT * FROM progress_records ORDER BY timestamp DESC")
    fun getAllRecords(): Flow<List<ProgressRecordEntity>>

    @Query("SELECT * FROM progress_records WHERE disciplineId = :disciplineId ORDER BY timestamp DESC")
    fun getRecordsByDiscipline(disciplineId: String): Flow<List<ProgressRecordEntity>>

    @Query("SELECT * FROM progress_records WHERE disciplineId = :disciplineId ORDER BY timestamp DESC")
    suspend fun getRecordsByDisciplineSync(disciplineId: String): List<ProgressRecordEntity>
}
