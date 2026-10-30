package com.example.data

import android.content.Context
import android.util.Log
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.QuestionEntity
import com.example.model.Alternative
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * Carregador modular e de alta performance de questões a partir das pastas de cada disciplina em assets.
 * Utiliza regex pré-compiladas, assinaturas de cache de arquivos e leitura otimizada de streams.
 */
object AssetQuestionsLoader {

    private const val TAG = "AssetQuestionsLoader"
    private val DEFAULT_LETTERS = listOf("A", "B", "C", "D", "E")
    private val ALTERNATIVE_PREFIX_REGEX = Regex("""^([A-Ea-e])[\)\.\-:\s]+(.*)$""")

    /**
     * Resolve a pasta física em assets para uma disciplina.
     */
    fun getTargetFolder(context: Context, disciplineId: String): String? {
        val assetManager = context.assets
        val folderCandidates = listOf(
            disciplineId,
            disciplineId.replace("lingua_", ""),
            disciplineId.replace("direito_", "")
        )

        for (folder in folderCandidates) {
            try {
                val files = assetManager.list(folder)
                if (!files.isNullOrEmpty()) {
                    return folder
                }
            } catch (_: Exception) {}
        }
        return null
    }

    /**
     * Gera uma assinatura leve baseada nos nomes dos arquivos de questões da pasta da disciplina.
     * Usada para verificar instantaneamente se algum novo arquivo JSON foi adicionado sem precisar lê-los.
     */
    fun getFolderSignature(context: Context, disciplineId: String): String {
        val targetFolder = getTargetFolder(context, disciplineId) ?: return ""
        return try {
            val fileList = context.assets.list(targetFolder) ?: return ""
            fileList.filter { it.endsWith(".json", ignoreCase = true) && !it.startsWith("modelo_", ignoreCase = true) }
                .sorted()
                .joinToString(";") { fileName ->
                    val len = try { context.assets.open("$targetFolder/$fileName").use { it.available() } } catch (_: Exception) { 0 }
                    "$fileName:$len"
                }
        } catch (_: Exception) {
            ""
        }
    }

    /**
     * Carrega todas as questões presentes em qualquer arquivo .json da pasta da disciplina.
     */
    fun loadQuestionsForDiscipline(
        context: Context,
        disciplineId: String
    ): List<QuestionEntity> {
        val result = mutableListOf<QuestionEntity>()
        val assetManager = context.assets
        val targetFolder = getTargetFolder(context, disciplineId) ?: return emptyList()

        try {
            val fileList = assetManager.list(targetFolder) ?: return emptyList()
            var questionCounter = 1

            for (fileName in fileList.sorted()) {
                if (fileName.endsWith(".json", ignoreCase = true) && !fileName.startsWith("modelo_", ignoreCase = true)) {
                    val filePath = "$targetFolder/$fileName"
                    try {
                        val jsonString = assetManager.open(filePath).use { stream ->
                            BufferedReader(InputStreamReader(stream, Charsets.UTF_8), 8192).readText()
                        }
                        val questions = parseQuestionsJson(jsonString, disciplineId, targetFolder, questionCounter)
                        result.addAll(questions)
                        questionCounter += questions.size
                    } catch (e: Exception) {
                        Log.e(TAG, "Erro ao carregar arquivo de questões: $filePath", e)
                    }
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Erro ao listar pasta de questões: $targetFolder", e)
        }

        return result
    }

    /**
     * Gera as entidades de fases dinamicamente com base nas questões carregadas (20 questões por fase).
     */
    fun buildPhasesForQuestions(
        disciplineId: String,
        disciplineTitle: String,
        questions: List<QuestionEntity>
    ): List<PhaseEntity> {
        if (questions.isEmpty()) return emptyList()

        val phases = mutableListOf<PhaseEntity>()
        val questionsByPhase = questions.groupBy { it.phaseId }

        var phaseIndex = 1
        for ((pId, pQuestions) in questionsByPhase) {
            val isFirst = phaseIndex == 1
            phases.add(
                PhaseEntity(
                    id = pId,
                    disciplineId = disciplineId,
                    phaseNumber = phaseIndex,
                    title = "Fase %02d: %s".format(phaseIndex, getPhaseTitleByTheme(pQuestions, disciplineTitle)),
                    subtitle = "%d Questões • Desbloqueio com 70%%".format(pQuestions.size),
                    focusDescription = pQuestions.firstOrNull()?.legalArticleOrPrecedent ?: "Questões táticas oficiais",
                    requiredScorePercent = 70,
                    isUnlocked = isFirst
                )
            )
            phaseIndex++
        }

        return phases
    }

    private fun getPhaseTitleByTheme(questions: List<QuestionEntity>, defaultTitle: String): String {
        val firstTheme = questions.firstOrNull()?.legalArticleOrPrecedent?.removePrefix("Tópico: ")?.trim()
        return if (!firstTheme.isNullOrBlank() && firstTheme != "Conhecimentos Específicos") {
            firstTheme
        } else {
            "Simulado Tático de $defaultTitle"
        }
    }

    private fun parseQuestionsJson(
        jsonString: String,
        disciplineId: String,
        folderName: String,
        startCounter: Int
    ): List<QuestionEntity> {
        val list = mutableListOf<QuestionEntity>()
        var counter = startCounter

        val trimmed = jsonString.trim()
        val allObjects = mutableListOf<JSONObject>()

        try {
            when {
                trimmed.startsWith("[") -> {
                    val rootArray = JSONArray(trimmed)
                    collectJsonObjects(rootArray, allObjects)
                }
                trimmed.startsWith("{") -> {
                    val rootObj = JSONObject(trimmed)
                    collectJsonObjects(rootObj, allObjects)
                }
                else -> return emptyList()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Falha ao analisar JSON em $folderName: ${e.message}")
            return emptyList()
        }

        for (obj in allObjects) {
            val statement = obj.optString("enunciado")
                .ifBlank { obj.optString("pergunta") }
                .ifBlank { obj.optString("texto") }
                .ifBlank { obj.optString("statement", "") }
                .trim()
            if (statement.isBlank()) continue

            val rawId = obj.opt("id")?.toString() ?: "$counter"
            val qId = "${disciplineId}_asset_${rawId}_$counter"

            val alternativesList = mutableListOf<Alternative>()

            if (obj.has("alternativas")) {
                val altRaw = obj.get("alternativas")
                when (altRaw) {
                    is JSONObject -> {
                        for (l in DEFAULT_LETTERS) {
                            val altText = altRaw.optString(l).ifBlank { altRaw.optString(l.lowercase(), "") }.trim()
                            if (altText.isNotBlank()) {
                                alternativesList.add(Alternative(l, altText))
                            }
                        }
                    }
                    is JSONArray -> {
                        for (idx in 0 until altRaw.length()) {
                            val rawText = altRaw.optString(idx, "").trim()
                            if (rawText.isNotBlank()) {
                                val match = ALTERNATIVE_PREFIX_REGEX.find(rawText)
                                if (match != null) {
                                    val letter = match.groupValues[1].uppercase()
                                    val textOnly = match.groupValues[2].trim()
                                    alternativesList.add(Alternative(letter, textOnly.ifBlank { rawText }))
                                } else {
                                    val assignedLetter = DEFAULT_LETTERS.getOrElse(idx) { ('A' + idx).toString() }
                                    alternativesList.add(Alternative(assignedLetter, rawText))
                                }
                            }
                        }
                    }
                }
            }

            if (alternativesList.isEmpty()) {
                alternativesList.add(Alternative("A", "Opção A"))
                alternativesList.add(Alternative("B", "Opção B"))
                alternativesList.add(Alternative("C", "Opção C"))
                alternativesList.add(Alternative("D", "Opção D"))
            }

            // Gabarito correto
            val correct = when {
                obj.has("respostaCorreta") && obj.optInt("respostaCorreta", -1) in 0..4 -> {
                    val idx = obj.optInt("respostaCorreta")
                    DEFAULT_LETTERS.getOrElse(idx) { "A" }
                }
                obj.has("resposta_correta") && obj.optInt("resposta_correta", -1) in 0..4 && obj.optString("resposta_correta").all { it.isDigit() } -> {
                    val idx = obj.optInt("resposta_correta")
                    DEFAULT_LETTERS.getOrElse(idx) { "A" }
                }
                else -> {
                    val rawStr = obj.optString("resposta")
                        .ifBlank { obj.optString("resposta_correta") }
                        .ifBlank { obj.optString("respostaCorreta") }
                        .ifBlank { obj.optString("gabarito", "A") }
                    rawStr.trim().uppercase().take(1).ifBlank { "A" }
                }
            }

            val legalBasis = obj.optString("fundamentacao_correta")
                .ifBlank { obj.optString("fundamentacaoCerta") }
                .ifBlank { obj.optString("explicacao") }
                .ifBlank { obj.optString("comentario") }
                .ifBlank { "Fundamentação técnica e jurídica oficial da banca examinadora." }

            val tema = obj.optString("topico")
                .ifBlank { obj.optString("assunto") }
                .ifBlank { obj.optString("tema") }
                .ifBlank { "Conhecimentos Específicos" }
            val legalArticle = if (tema.isNotBlank()) "Tópico: $tema" else "Carreiras Policiais"

            // Motivos de alternativas erradas
            val wrongReasons = mutableMapOf<String, String>()
            val wrongRaw = when {
                obj.has("fundamentacao_erradas") -> obj.get("fundamentacao_erradas")
                obj.has("fundamentacao_incorretas") -> obj.get("fundamentacao_incorretas")
                obj.has("fundamentacaoIncorretas") -> obj.get("fundamentacaoIncorretas")
                else -> null
            }
            if (wrongRaw is JSONObject) {
                val keys = wrongRaw.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    wrongReasons[k.uppercase()] = wrongRaw.optString(k, "")
                }
            } else if (obj.has("fundamentacaoErrada")) {
                val erradaText = obj.optString("fundamentacaoErrada", "").trim()
                if (erradaText.isNotBlank()) {
                    DEFAULT_LETTERS.filter { it != correct }.forEach { l ->
                        wrongReasons[l] = erradaText
                    }
                }
            }

            // Agrupa em fases de 20 questões
            val phaseNumber = ((counter - 1) / 20) + 1
            val phaseId = "${disciplineId}_fase_$phaseNumber"

            list.add(
                QuestionEntity(
                    questionId = qId,
                    phaseId = phaseId,
                    disciplineId = disciplineId,
                    statement = statement,
                    alternatives = alternativesList,
                    correctLetter = correct,
                    legalBasis = legalBasis,
                    legalArticleOrPrecedent = legalArticle,
                    wrongAlternativesReasons = wrongReasons
                )
            )
            counter++
        }

        return list
    }

    private fun collectJsonObjects(element: Any, destination: MutableList<JSONObject>) {
        when (element) {
            is JSONObject -> {
                if (element.has("questoes")) {
                    collectJsonObjects(element.get("questoes"), destination)
                } else {
                    destination.add(element)
                }
            }
            is JSONArray -> {
                for (i in 0 until element.length()) {
                    collectJsonObjects(element.get(i), destination)
                }
            }
        }
    }
}
