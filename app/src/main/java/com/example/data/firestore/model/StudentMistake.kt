package com.example.data.firestore.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@IgnoreExtraProperties
data class StudentMistake(
    val id: String = "",
    val userId: String = "",
    val questionId: Long = 0L,
    val disciplineId: String = "",
    val disciplineName: String = "",
    val enunciado: String = "",
    val userChoice: String = "",
    val correctChoice: String = "",
    val comentario: String = "",
    val artigoLei: String = "",
    val mastered: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
