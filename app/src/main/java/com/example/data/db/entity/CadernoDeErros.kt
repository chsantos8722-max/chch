package com.example.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entidade Room representando o 'Caderno de Erros' do Futuro Policial.
 * Salva as questões erradas, incluindo o enunciado, alternativa escolhida, gabarito,
 * comentário explicativo e a fundamentação jurídica associada.
 */
@Entity(
    tableName = "caderno_de_erros",
    indices = [
        Index(value = ["questionId"]),
        Index(value = ["isResolved"]),
        Index(value = ["disciplineId"]),
        Index(value = ["phaseId"])
    ]
)
data class CadernoDeErros(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,

    @ColumnInfo(name = "questionId")
    val questionId: String,

    @ColumnInfo(name = "disciplineId")
    val disciplineId: String = "",

    @ColumnInfo(name = "phaseId")
    val phaseId: String = "",

    @ColumnInfo(name = "statement")
    val statement: String = "",

    @ColumnInfo(name = "chosenLetter")
    val chosenLetter: String = "",

    @ColumnInfo(name = "correctLetter")
    val correctLetter: String = "",

    @ColumnInfo(name = "comentarioExplicativo")
    val comentarioExplicativo: String = "",

    @ColumnInfo(name = "fundamentacaoJuridica")
    val fundamentacaoJuridica: String = "",

    @ColumnInfo(name = "artigoOuPrecedente")
    val artigoOuPrecedente: String = "",

    @ColumnInfo(name = "timestamp")
    val timestamp: Long = System.currentTimeMillis(),

    @ColumnInfo(name = "isResolved")
    val isResolved: Boolean = false,

    @ColumnInfo(name = "reviewCount")
    val reviewCount: Int = 0
) {
    // Getters auxiliares em português e aliases para flexibilidade
    @get:Ignore
    val questaoId: String get() = questionId

    @get:Ignore
    val enunciado: String get() = statement

    @get:Ignore
    val alternativaEscolhida: String get() = chosenLetter

    @get:Ignore
    val gabarito: String get() = correctLetter

    @get:Ignore
    val explicacao: String get() = comentarioExplicativo

    @get:Ignore
    val baseLegal: String get() = fundamentacaoJuridica

    @get:Ignore
    val resolvido: Boolean get() = isResolved

    @get:Ignore
    val totalRevisoes: Int get() = reviewCount
}

typealias CadernoErros = CadernoDeErros
typealias CadernoErrosEntity = CadernoDeErros
typealias CadernoDeErrosEntity = CadernoDeErros
typealias ItemCadernoErros = CadernoDeErros
typealias ErroCadernoEntity = CadernoDeErros
