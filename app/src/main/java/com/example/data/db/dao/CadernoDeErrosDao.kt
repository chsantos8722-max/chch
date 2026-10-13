package com.example.data.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.db.entity.CadernoDeErros
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) para gerenciamento completo do 'Caderno de Erros'.
 * Fornece operações de inserção, deleção, consulta de erros não resolvidos e resolvidos,
 * contagens e atualização do ciclo de revisão com fundamentação jurídica e comentários.
 */
@Dao
interface CadernoDeErrosDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCadernoErro(item: CadernoDeErros): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<CadernoDeErros>)

    @Update
    suspend fun updateCadernoErro(item: CadernoDeErros)

    @Delete
    suspend fun deleteCadernoErro(item: CadernoDeErros)

    @Query("SELECT * FROM caderno_de_erros WHERE isResolved = 0 ORDER BY timestamp DESC")
    fun getUnresolvedMistakes(): Flow<List<CadernoDeErros>>

    @Query("SELECT * FROM caderno_de_erros WHERE isResolved = 0 ORDER BY timestamp DESC")
    suspend fun getUnresolvedMistakesSync(): List<CadernoDeErros>

    @Query("SELECT * FROM caderno_de_erros ORDER BY timestamp DESC")
    fun getAllMistakes(): Flow<List<CadernoDeErros>>

    @Query("SELECT * FROM caderno_de_erros ORDER BY timestamp DESC")
    suspend fun getAllMistakesSync(): List<CadernoDeErros>

    @Query("SELECT * FROM caderno_de_erros WHERE disciplineId = :disciplineId AND isResolved = 0 ORDER BY timestamp DESC")
    fun getMistakesByDiscipline(disciplineId: String): Flow<List<CadernoDeErros>>

    @Query("SELECT * FROM caderno_de_erros WHERE disciplineId = :disciplineId AND isResolved = 0 ORDER BY timestamp DESC")
    suspend fun getMistakesByDisciplineSync(disciplineId: String): List<CadernoDeErros>

    @Query("SELECT COUNT(*) FROM caderno_de_erros WHERE isResolved = 0")
    fun getUnresolvedCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM caderno_de_erros WHERE isResolved = 0")
    suspend fun getUnresolvedCountSync(): Int

    @Query("SELECT COUNT(*) FROM caderno_de_erros")
    fun getTotalCount(): Flow<Int>

    @Query("SELECT * FROM caderno_de_erros WHERE questionId = :questionId LIMIT 1")
    suspend fun getByQuestionId(questionId: String): CadernoDeErros?

    @Query("UPDATE caderno_de_erros SET isResolved = 1, reviewCount = reviewCount + 1 WHERE questionId = :questionId")
    suspend fun markMistakeResolved(questionId: String)

    @Query("UPDATE caderno_de_erros SET isResolved = 0 WHERE questionId = :questionId")
    suspend fun markMistakeUnresolved(questionId: String)

    @Query("UPDATE caderno_de_erros SET reviewCount = reviewCount + 1 WHERE questionId = :questionId")
    suspend fun incrementReviewCount(questionId: String)

    @Query("DELETE FROM caderno_de_erros WHERE questionId = :questionId")
    suspend fun deleteByQuestionId(questionId: String)

    @Query("DELETE FROM caderno_de_erros WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("UPDATE caderno_de_erros SET disciplineId = 'direito_penal', phaseId = 'penal_fase_1' WHERE disciplineId != 'direito_penal'")
    suspend fun moveAllToDireitoPenal()

    @Query("DELETE FROM caderno_de_erros")
    suspend fun clearAll()
}

typealias CadernoErrosDao = CadernoDeErrosDao
typealias CadernoDeErrosDaoInterface = CadernoDeErrosDao
