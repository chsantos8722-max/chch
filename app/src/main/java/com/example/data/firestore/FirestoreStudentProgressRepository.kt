package com.example.data.firestore

import android.content.Context
import com.example.R
import com.example.data.firestore.model.StudentMistake
import com.example.data.firestore.model.StudentProgress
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

class FirestoreStudentProgressRepository(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing student progress.")
    }

    /**
     * Real-time observation of student progress for all completed phases.
     */
    fun observeProgress(): Flow<List<StudentProgress>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/progress"
        emitAll(
            db.collection("users").document(uid).collection("progress")
                .snapshots()
                .map { snapshot -> snapshot.toObjects(StudentProgress::class.java) }
                .catch { error ->
                    if (error is Exception) handleFirestoreError(error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    /**
     * Saves or updates a student's phase completion progress.
     */
    suspend fun saveProgress(progress: StudentProgress): Result<Unit> {
        val uid = requireUserId()
        val docId = if (progress.id.isNotBlank()) progress.id else "${progress.disciplineId}_phase_${progress.phaseId}"
        val docRef = db.collection("users").document(uid).collection("progress").document(docId)

        return try {
            val payload = hashMapOf<String, Any>(
                "id" to docId,
                "userId" to uid,
                "disciplineId" to progress.disciplineId,
                "phaseId" to progress.phaseId,
                "totalQuestions" to progress.totalQuestions,
                "correctAnswers" to progress.correctAnswers,
                "scorePercentage" to progress.scorePercentage,
                "passed" to progress.passed,
                "createdAt" to (progress.createdAt ?: FieldValue.serverTimestamp()),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            Result.failure(e)
        }
    }

    /**
     * Real-time observation of Caderno de Erros (student mistakes).
     */
    fun observeMistakes(): Flow<List<StudentMistake>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/mistakes"
        emitAll(
            db.collection("users").document(uid).collection("mistakes")
                .snapshots()
                .map { snapshot -> snapshot.toObjects(StudentMistake::class.java) }
                .catch { error ->
                    if (error is Exception) handleFirestoreError(error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    /**
     * Saves a mistake to Caderno de Erros.
     */
    suspend fun saveMistake(mistake: StudentMistake): Result<Unit> {
        val uid = requireUserId()
        val docId = if (mistake.id.isNotBlank()) mistake.id else "mistake_${mistake.questionId}"
        val docRef = db.collection("users").document(uid).collection("mistakes").document(docId)

        return try {
            val payload = hashMapOf<String, Any>(
                "id" to docId,
                "userId" to uid,
                "questionId" to mistake.questionId,
                "disciplineId" to mistake.disciplineId,
                "disciplineName" to mistake.disciplineName,
                "enunciado" to mistake.enunciado,
                "userChoice" to mistake.userChoice,
                "correctChoice" to mistake.correctChoice,
                "comentario" to mistake.comentario,
                "artigoLei" to mistake.artigoLei,
                "mastered" to mistake.mastered,
                "createdAt" to (mistake.createdAt ?: FieldValue.serverTimestamp()),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            Result.failure(e)
        }
    }

    /**
     * Updates the mastered status of a mistake (e.g. from flashcards).
     */
    suspend fun updateMistakeMastered(mistakeId: String, mastered: Boolean): Result<Unit> {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("mistakes").document(mistakeId)

        return try {
            docRef.update(
                mapOf(
                    "mastered" to mastered,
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
     * Deletes a mistake from Caderno de Erros.
     */
    suspend fun deleteMistake(mistakeId: String): Result<Unit> {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("mistakes").document(mistakeId)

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
