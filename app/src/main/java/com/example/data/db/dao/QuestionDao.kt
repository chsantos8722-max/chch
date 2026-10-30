package com.example.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.db.entity.QuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionDao {

    @Query("SELECT * FROM questions WHERE phaseId = :phaseId")
    fun getQuestionsByPhase(phaseId: String): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE phaseId = :phaseId")
    suspend fun getQuestionsByPhaseSync(phaseId: String): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE disciplineId = :disciplineId")
    fun getQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE disciplineId = :disciplineId")
    suspend fun getQuestionsByDisciplineSync(disciplineId: String): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE disciplineId = :disciplineId ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomQuestionsByDiscipline(disciplineId: String, limit: Int): List<QuestionEntity>

    @Query("SELECT * FROM questions ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomQuestionsAllDisciplines(limit: Int): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE disciplineId = :disciplineId AND isInErrorNotebook = 1")
    fun getWrongQuestionsByDiscipline(disciplineId: String): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE isInErrorNotebook = 1")
    fun getWrongQuestions(): Flow<List<QuestionEntity>>

    @Query("SELECT COUNT(*) FROM questions WHERE isInErrorNotebook = 1")
    fun getWrongQuestionsCount(): Flow<Int>

    @Query("SELECT * FROM questions WHERE questionId = :questionId LIMIT 1")
    suspend fun getQuestionById(questionId: String): QuestionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuestionEntity>)

    @Query("""
        UPDATE questions 
        SET isInErrorNotebook = 1,
            timesAnsweredWrongly = timesAnsweredWrongly + 1
        WHERE questionId = :questionId
    """)
    suspend fun recordWrongAnswer(questionId: String)

    @Query("""
        UPDATE questions 
        SET isInErrorNotebook = 0,
            timesAnsweredCorrectly = timesAnsweredCorrectly + 1
        WHERE questionId = :questionId
    """)
    suspend fun removeWrongAnswer(questionId: String)

    @Query("""
        UPDATE questions 
        SET timesAnsweredCorrectly = timesAnsweredCorrectly + 1
        WHERE questionId = :questionId
    """)
    suspend fun recordCorrectAnswer(questionId: String)

    @Query("UPDATE questions SET isInErrorNotebook = 0 WHERE questionId = :questionId")
    suspend fun clearErrorNotebookFlag(questionId: String)

    @Query("UPDATE questions SET isInErrorNotebook = 0")
    suspend fun clearAllErrorNotebookFlags()

    @Query("SELECT COUNT(*) FROM questions")
    suspend fun getQuestionCount(): Int

    @Query("SELECT COUNT(*) FROM questions WHERE disciplineId = :disciplineId")
    suspend fun getQuestionsByDisciplineCount(disciplineId: String): Int

    @Query("DELETE FROM questions WHERE questionId = :questionId")
    suspend fun deleteQuestionById(questionId: String)
}
