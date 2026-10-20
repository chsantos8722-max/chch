package com.example.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.db.entity.UserMistakeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserMistakeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMistake(mistake: UserMistakeEntity): Long

    @Query("SELECT * FROM user_mistakes WHERE isResolved = 0 ORDER BY timestamp DESC")
    fun getUnresolvedMistakes(): Flow<List<UserMistakeEntity>>

    @Query("SELECT COUNT(*) FROM user_mistakes WHERE isResolved = 0")
    fun getUnresolvedMistakesCount(): Flow<Int>

    @Query("UPDATE user_mistakes SET isResolved = 1, reviewCount = reviewCount + 1 WHERE questionId = :questionId")
    suspend fun markMistakeResolved(questionId: String)

    @Query("UPDATE user_mistakes SET reviewCount = reviewCount + 1 WHERE questionId = :questionId")
    suspend fun incrementReviewCount(questionId: String)

    @Query("SELECT * FROM user_mistakes ORDER BY timestamp DESC")
    fun getAllMistakes(): Flow<List<UserMistakeEntity>>

    @Query("UPDATE user_mistakes SET isResolved = 1")
    suspend fun markAllResolved()

    @Query("DELETE FROM user_mistakes")
    suspend fun clearAll()
}
