package com.example.data.repository

import com.example.base.FirestoreEmulatorTestBase
import com.example.data.firestore.FirestoreExamQuestionRepository
import com.example.data.firestore.FirestoreStudentProgressRepository
import com.example.data.firestore.model.ExamQuestion
import com.example.data.firestore.model.StudentMistake
import com.example.data.firestore.model.StudentProgress
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.UUID

class FirestoreProgressRepositoryRuleTest : FirestoreEmulatorTestBase() {

    @Test
    fun saveProgress_authenticatedUser_savesAndEmitsProgress() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        val repo = FirestoreStudentProgressRepository(firestore)

        val progId = "prog_${UUID.randomUUID().toString().take(8)}"
        val progress = StudentProgress(
            id = progId,
            userId = aliceUid,
            disciplineId = "dir_penal",
            phaseId = 1L,
            totalQuestions = 10L,
            correctAnswers = 8L,
            scorePercentage = 80.0,
            passed = true
        )

        val saveResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            repo.saveProgress(progress)
        }
        assertTrue("Save progress should succeed", saveResult.isSuccess)

        val emitted = withTimeout(FLOW_TIMEOUT_MS) {
            repo.observeProgress().first { list -> list.any { it.id == progId } }
        }
        val saved = emitted.first { it.id == progId }
        assertEquals(80.0, saved.scorePercentage, 0.01)
        assertTrue(saved.passed)
    }

    @Test
    fun saveMistake_andUpdateMastered_worksForAuthenticatedUser() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        val repo = FirestoreStudentProgressRepository(firestore)

        val mistakeId = "mistake_${UUID.randomUUID().toString().take(8)}"
        val mistake = StudentMistake(
            id = mistakeId,
            userId = aliceUid,
            questionId = 42L,
            disciplineId = "dir_penal",
            disciplineName = "Direito Penal",
            enunciado = "Qual a pena do crime de furto simples?",
            userChoice = "A",
            correctChoice = "B",
            comentario = "Art. 155, CP",
            artigoLei = "Art. 155",
            mastered = false
        )

        val saveResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            repo.saveMistake(mistake)
        }
        assertTrue("Save mistake should succeed", saveResult.isSuccess)

        val updateResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            repo.updateMistakeMastered(mistakeId, true)
        }
        assertTrue("Update mastered should succeed", updateResult.isSuccess)

        val emitted = withTimeout(FLOW_TIMEOUT_MS) {
            repo.observeMistakes().first { list -> list.any { it.id == mistakeId } }
        }
        val found = emitted.first { it.id == mistakeId }
        assertTrue(found.mastered)

        val deleteResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            repo.deleteMistake(mistakeId)
        }
        assertTrue(deleteResult.isSuccess)
    }

    @Test
    fun observeProgress_unauthenticatedUser_fails() {
        auth.signOut()
        val repo = FirestoreStudentProgressRepository(firestore)

        val exception = assertThrows(Exception::class.java) {
            runBlocking {
                withTimeout(FLOW_TIMEOUT_MS) {
                    repo.observeProgress().first()
                }
            }
        }
        assertNotNull(exception)
    }

    @Test
    fun examQuestions_adminCanCreate_andStudentCanRead() = runBlocking {
        // Sign in as bootstrapped admin and ensure admin registry document exists
        val adminUid = signInTestUser(ADMIN_EMAIL)
        firestore.collection("admins").document(adminUid).set(
            mapOf(
                "adminId" to adminUid,
                "email" to ADMIN_EMAIL,
                "createdAt" to com.google.firebase.Timestamp.now()
            )
        ).await()

        val questionRepo = FirestoreExamQuestionRepository(firestore)

        val qId = "q_admin_${UUID.randomUUID().toString().take(8)}"
        val question = ExamQuestion(
            id = qId,
            originalId = 55L,
            disciplina = "dir_constitucional",
            materia = "Direito Constitucional",
            fase = 2L,
            enunciado = "Sobre a separação dos Poderes na CF/88...",
            alternativas = listOf("São poderes a PF e PRF", "São poderes o Executivo, Legislativo e Judiciário"),
            respostaCorreta = "São poderes o Executivo, Legislativo e Judiciário",
            comentario = "Art. 2º da CF/88",
            artigoLei = "Art. 2º, CF",
            dificuldade = "Fácil"
        )

        val createResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            questionRepo.createQuestion(question)
        }
        assertTrue("Admin create question should succeed", createResult.isSuccess)

        // Switch to student user
        signInTestUser(BOB_EMAIL)
        val studentQuestionRepo = FirestoreExamQuestionRepository(firestore)

        val emitted = withTimeout(FLOW_TIMEOUT_MS) {
            studentQuestionRepo.observeExamQuestions().first { list -> list.any { it.id == qId } }
        }
        val found = emitted.first { it.id == qId }
        assertEquals("dir_constitucional", found.disciplina)
    }

    private companion object {
        const val ALICE_EMAIL = "alice_student@policia.gov.br"
        const val BOB_EMAIL = "bob_student@policia.gov.br"
        const val ADMIN_EMAIL = "chadvsantos@gmail.com"
        const val DEFAULT_TIMEOUT_MS = 6000L
        const val FLOW_TIMEOUT_MS = 6000L
    }
}
