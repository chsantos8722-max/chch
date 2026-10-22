package com.example.data.firestore

import android.content.Context
import com.example.R
import com.example.data.firestore.model.ExamQuestion
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class FirestoreExamQuestionRepository(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    /**
     * Real-time observation of all exam questions.
     */
    fun observeExamQuestions(): Flow<List<ExamQuestion>> = flow {
        val path = "questions"
        emitAll(
            db.collection(path)
                .snapshots()
                .map { snapshot -> snapshot.toObjects(ExamQuestion::class.java) }
                .catch { error ->
                    if (error is Exception) handleFirestoreError(error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    /**
     * Observe exam questions filtered by discipline.
     */
    fun getQuestionsForDiscipline(disciplineId: String): Flow<List<ExamQuestion>> = flow {
        val path = "questions"
        emitAll(
            db.collection(path)
                .whereEqualTo("disciplina", disciplineId)
                .snapshots()
                .map { snapshot -> snapshot.toObjects(ExamQuestion::class.java) }
                .catch { error ->
                    if (error is Exception) handleFirestoreError(error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    /**
     * Admin action: Create a new exam question.
     */
    suspend fun createQuestion(question: ExamQuestion): Result<String> {
        val docId = if (question.id.isNotBlank()) question.id else "q_${question.disciplina}_${question.originalId}"
        val docRef = db.collection("questions").document(docId)

        return try {
            val payload = hashMapOf<String, Any>(
                "id" to docId,
                "originalId" to question.originalId,
                "disciplina" to question.disciplina,
                "materia" to question.materia,
                "fase" to question.fase,
                "enunciado" to question.enunciado,
                "alternativas" to question.alternativas,
                "respostaCorreta" to question.respostaCorreta,
                "comentario" to question.comentario,
                "artigoLei" to question.artigoLei,
                "dificuldade" to question.dificuldade,
                "createdAt" to (question.createdAt ?: FieldValue.serverTimestamp()),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(docId)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    /**
     * Admin action: Update an existing exam question.
     */
    suspend fun updateQuestion(question: ExamQuestion): Result<Unit> {
        require(question.id.isNotBlank()) { "Question ID must not be blank" }
        val docRef = db.collection("questions").document(question.id)

        return try {
            docRef.update(
                mapOf(
                    "originalId" to question.originalId,
                    "disciplina" to question.disciplina,
                    "materia" to question.materia,
                    "fase" to question.fase,
                    "enunciado" to question.enunciado,
                    "alternativas" to question.alternativas,
                    "respostaCorreta" to question.respostaCorreta,
                    "comentario" to question.comentario,
                    "artigoLei" to question.artigoLei,
                    "dificuldade" to question.dificuldade,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            Result.failure(e)
        }
    }

    /**
     * Admin action: Delete an exam question.
     */
    suspend fun deleteQuestion(questionId: String): Result<Unit> {
        val docRef = db.collection("questions").document(questionId)

        return try {
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            Result.failure(e)
        }
    }
}
