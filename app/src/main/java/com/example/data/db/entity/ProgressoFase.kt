package com.example.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

/**
 * Entidade Room representando o histórico de progresso do usuário nas fases de estudo.
 * Persiste as métricas de acertos, aproveitamento percentual e tempo cronometrado.
 */
@Entity(tableName = "progress_records")
data class ProgressoFase(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "recordId")
    val recordId: Long = 0,

    @ColumnInfo(name = "disciplineId")
    val disciplineId: String,

    @ColumnInfo(name = "phaseId")
    val phaseId: String,

    @ColumnInfo(name = "scorePercent")
    val scorePercent: Int,

    @ColumnInfo(name = "correctCount")
    val correctCount: Int,

    @ColumnInfo(name = "totalCount")
    val totalCount: Int,

    @ColumnInfo(name = "durationSeconds")
    val durationSeconds: Long,

    @ColumnInfo(name = "timestamp")
    val timestamp: Long = System.currentTimeMillis()
) {
    @get:Ignore
    val id: Long get() = recordId

    @get:Ignore
    val pontuacaoPercentual: Int get() = scorePercent

    @get:Ignore
    val acertos: Int get() = correctCount

    @get:Ignore
    val totalQuestoes: Int get() = totalCount

    @get:Ignore
    val duracaoSegundos: Long get() = durationSeconds
}

typealias ProgressRecordEntity = ProgressoFase
