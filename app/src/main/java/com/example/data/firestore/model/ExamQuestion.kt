package com.example.data.firestore.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@IgnoreExtraProperties
data class ExamQuestion(
    val id: String = "",
    val originalId: Long = 0L,
    val disciplina: String = "",
    val materia: String = "",
    val fase: Long = 1L,
    val enunciado: String = "",
    val alternativas: List<String> = emptyList(),
    val respostaCorreta: String = "",
    val comentario: String = "",
    val artigoLei: String = "",
    val dificuldade: String = "Média",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
