package com.example.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Ignore
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entidade Room representando os erros cometidos pelo candidato nas questões.
 * Permite compilar o Caderno de Erros e o ciclo de revisão focado por Flashcards.
 */
@Entity(
    tableName = "user_mistakes",
    foreignKeys = [
        ForeignKey(
            entity = Questao::class,
            parentColumns = ["questionId"],
            childColumns = ["questionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["questionId"]),
        Index(value = ["isResolved"])
    ]
)
data class Erro(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "mistakeId")
    val mistakeId: Long = 0,

    @ColumnInfo(name = "questionId")
    val questionId: String,

    @ColumnInfo(name = "disciplineId")
    val disciplineId: String,

    @ColumnInfo(name = "phaseId")
    val phaseId: String,

    @ColumnInfo(name = "chosenLetter")
    val chosenLetter: String,

    @ColumnInfo(name = "correctLetter")
    val correctLetter: String,

    @ColumnInfo(name = "comentarioExplicativo")
    val comentarioExplicativo: String = "",

    @ColumnInfo(name = "fundamentacaoJuridica")
    val fundamentacaoJuridica: String = "",

    @ColumnInfo(name = "timestamp")
    val timestamp: Long = System.currentTimeMillis(),

    @ColumnInfo(name = "isResolved")
    val isResolved: Boolean = false,

    @ColumnInfo(name = "reviewCount")
    val reviewCount: Int = 0
) {
    @get:Ignore
    val id: Long get() = mistakeId

    @get:Ignore
    val questaoId: String get() = questionId

    @get:Ignore
    val alternativaEscolhida: String get() = chosenLetter

    @get:Ignore
    val gabaritoOficial: String get() = correctLetter

    @get:Ignore
    val explicacao: String get() = comentarioExplicativo

    @get:Ignore
    val fundamentacaoLegal: String get() = fundamentacaoJuridica

    @get:Ignore
    val resolvido: Boolean get() = isResolved

    @get:Ignore
    val totalRevisoes: Int get() = reviewCount
}

typealias UserMistakeEntity = Erro

