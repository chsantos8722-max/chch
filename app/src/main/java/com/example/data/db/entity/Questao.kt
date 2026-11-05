package com.example.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Ignore
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.model.Alternative

/**
 * Entidade Room representando as questões de concurso público para o Futuro Policial.
 * Mapeada com KSP e com chaves estrangeiras vinculadas à Fase.
 */
@Entity(
    tableName = "questions",
    foreignKeys = [
        ForeignKey(
            entity = PhaseEntity::class,
            parentColumns = ["id"],
            childColumns = ["phaseId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["phaseId"]),
        Index(value = ["disciplineId"]),
        Index(value = ["isInErrorNotebook"]),
        Index(value = ["isDownloaded"])
    ]
)
data class Questao(
    @PrimaryKey
    @ColumnInfo(name = "questionId")
    val questionId: String,

    @ColumnInfo(name = "phaseId")
    val phaseId: String,

    @ColumnInfo(name = "disciplineId")
    val disciplineId: String,

    @ColumnInfo(name = "statement")
    val statement: String,

    @ColumnInfo(name = "alternatives")
    val alternatives: List<Alternative>,

    @ColumnInfo(name = "correctLetter")
    val correctLetter: String,

    @ColumnInfo(name = "legalBasis")
    val legalBasis: String,

    @ColumnInfo(name = "legalArticleOrPrecedent")
    val legalArticleOrPrecedent: String,

    @ColumnInfo(name = "wrongAlternativesReasons")
    val wrongAlternativesReasons: Map<String, String>,

    @ColumnInfo(name = "isInErrorNotebook")
    val isInErrorNotebook: Boolean = false,

    @ColumnInfo(name = "timesAnsweredCorrectly")
    val timesAnsweredCorrectly: Int = 0,

    @ColumnInfo(name = "timesAnsweredWrongly")
    val timesAnsweredWrongly: Int = 0,

    @ColumnInfo(name = "isDownloaded", defaultValue = "1")
    val isDownloaded: Boolean = true,

    @ColumnInfo(name = "downloadedAt", defaultValue = "0")
    val downloadedAt: Long = 0L,

    @ColumnInfo(name = "sourceType", defaultValue = "'local'")
    val sourceType: String = "local"
) {
    @get:Ignore
    val baixadaOffline: Boolean get() = isDownloaded

    @get:Ignore
    val dataDownload: Long get() = downloadedAt
    @get:Ignore
    val id: String get() = questionId

    @get:Ignore
    val enunciado: String get() = statement

    @get:Ignore
    val gabarito: String get() = correctLetter

    @get:Ignore
    val fundamentacaoLegal: String get() = legalBasis

    @get:Ignore
    val artigoOuPrecedente: String get() = legalArticleOrPrecedent

    @get:Ignore
    val motivoPegadinhas: Map<String, String> get() = wrongAlternativesReasons

    @get:Ignore
    val noCadernoDeErros: Boolean get() = isInErrorNotebook
}

typealias QuestionEntity = Questao
