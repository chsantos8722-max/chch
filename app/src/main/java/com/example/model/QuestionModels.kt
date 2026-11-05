package com.example.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Alternative(
    val letter: String,
    val text: String
)

data class PhaseSummary(
    val disciplineId: String,
    val disciplineTitle: String,
    val phaseId: String,
    val phaseNumber: Int,
    val phaseTitle: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val scorePercent: Int,
    val isApproved: Boolean,
    val durationSeconds: Long,
    val nextPhaseId: String?,
    val unlockedAdvancedPhases: Boolean = false,
    val advancedPhasesCount: Int = 0
)

data class EditalProgressStats(
    val totalPhases: Int = 0,
    val completedPhases: Int = 0,
    val unlockedPhases: Int = 0,
    val progressFraction: Float = 0f,
    val percentage: Int = 0,
    val totalDisciplines: Int = 0,
    val masteredDisciplines: Int = 0
)

sealed class Screen {
    data object Home : Screen()
    data class PhaseSelection(val disciplineId: String) : Screen()
    data class Playing(
        val disciplineId: String,
        val phaseId: String,
        val customQuestions: List<com.example.data.db.entity.QuestionEntity>? = null,
        val customTitle: String? = null
    ) : Screen()
    data class PhaseResult(val summary: PhaseSummary) : Screen()
    data object ErrorFlashcards : Screen()
    data object CadernoDeErros : Screen()
    data class VadeMecum(val initialPage: Int = 1) : Screen()
    data class ErrorReviewCompleted(
        val totalReviewed: Int,
        val masteredCount: Int,
        val remainingErrors: Int
    ) : Screen()
    data class TimeAttack(
        val disciplineId: String? = null,
        val secondsPerQuestion: Int = 45,
        val questionCount: Int = 15
    ) : Screen()
    data class BancoQuestoes(
        val initialDisciplineId: String? = null,
        val initialPhaseId: String? = null
    ) : Screen()
    data object DesempenhoDashboard : Screen()
}
