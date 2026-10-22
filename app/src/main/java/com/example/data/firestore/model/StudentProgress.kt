package com.example.data.firestore.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@IgnoreExtraProperties
data class StudentProgress(
    val id: String = "",
    val userId: String = "",
    val disciplineId: String = "",
    val phaseId: Long = 1L,
    val totalQuestions: Long = 0L,
    val correctAnswers: Long = 0L,
    val scorePercentage: Double = 0.0,
    val passed: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
