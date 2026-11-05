package com.example.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Embedded
import androidx.room.Relation

@Entity(
    tableName = "disciplines",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["categoryId"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["categoryId"])]
)
data class DisciplineEntity(
    @PrimaryKey
    val disciplineId: String,
    val categoryId: String,
    val title: String,
    val shortName: String,
    val description: String,
    val iconName: String = "law",
    val displayOrder: Int = 0,
    val isDownloadedForOffline: Boolean = true,
    val totalQuestionsCount: Int = 0,
    val lastSyncTimestamp: Long = 0L
)

data class DisciplineWithPhases(
    @Embedded
    val discipline: DisciplineEntity,
    @Relation(
        parentColumn = "disciplineId",
        entityColumn = "disciplineId"
    )
    val phases: List<PhaseEntity>
)
