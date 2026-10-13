package com.example.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Embedded
import androidx.room.Relation

@Entity(
    tableName = "phases",
    foreignKeys = [
        ForeignKey(
            entity = DisciplineEntity::class,
            parentColumns = ["disciplineId"],
            childColumns = ["disciplineId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["disciplineId"])]
)
data class PhaseEntity(
    @PrimaryKey
    val id: String,
    val disciplineId: String,
    val phaseNumber: Int,
    val title: String,
    val subtitle: String,
    val focusDescription: String,
    val requiredScorePercent: Int = 70,
    val isUnlocked: Boolean = false,
    val bestScorePercent: Int = 0,
    val completed: Boolean = false,
    val lastStudyDurationSeconds: Long = 0L
)

data class PhaseWithQuestions(
    @Embedded
    val phase: PhaseEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "phaseId"
    )
    val questions: List<Questao>
)
