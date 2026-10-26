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
 * Carregador modular de questões a partir das pastas de cada disciplina em assets.
 * Permite que novos arquivos JSON adicionados nas pastas das disciplinas sejam
 * automaticamente reconhecidos e incorporados às fases do aplicativo.
 */
object AssetQuestionsLoader {

    private const val TAG = "AssetQuestionsLoader"

    /**
     * Carrega todas as questões presentes em qualquer arquivo .json da pasta da disciplina.
     */
    fun loadQuestionsForDiscipline(
        context: Context,
        disciplineId: String
    ): List<QuestionEntity> {
        val result = mutableListOf<QuestionEntity>()
        val assetManager = context.assets

        // Mapeamento e aliases de pastas
        val folderCandidates = listOf(
            disciplineId,
            if (disciplineId == "lingua_portuguesa") "portugues" else disciplineId.replace("lingua_", ""),
            disciplineId.replace("direito_", "")
        )

        var targetFolder: String? = null
        for (folder in folderCandidates) {
            try {
                val files = assetManager.list(folder)
                if (!files.isNullOrEmpty()) {
                    targetFolder = folder
                    break
                }
            } catch (_: Exception) {}
        }

        if (targetFolder == null) return emptyList()

        try {
            val fileList = assetManager.list(targetFolder) ?: return emptyList()
            var questionCounter = 1

            for (fileName in fileList.sorted()) {
                if (fileName.endsWith(".json", ignoreCase = true) && !fileName.startsWith("modelo_", ignoreCase = true)) {
                    val filePath = "$targetFolder/$fileName"
                    try {
                        val jsonString = assetManager.open(filePath).use { stream ->
                            BufferedReader(InputStreamReader(stream)).readText()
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

        val defaultLetters = listOf("A", "B", "C", "D", "E")

        for (obj in allObjects) {
            val statement = obj.optString("enunciado")
                .ifBlank { obj.optString("pergunta") }
                .ifBlank { obj.optString("texto") }
                .ifBlank { obj.optString("statement", "") }
                .trim()
            if (statement.isBlank()) continue

            val rawId = obj.opt("id")?.toString() ?: "$counter"
            val qId = "${disciplineId}_asset_${rawId}_$counter"

            // Alternativas: suporta tanto JSONObject {"A": "...", "B": "..."} quanto JSONArray ["A) ...", "B) ..."]
            val alternativesList = mutableListOf<Alternative>()

            if (obj.has("alternativas")) {
                val altRaw = obj.get("alternativas")
                when (altRaw) {
                    is JSONObject -> {
                        for (l in defaultLetters) {
                            val altText = altRaw.optString(l).ifBlank { altRaw.optString(l.lowercase(), "") }.trim()
                            if (altText.isNotBlank()) {
                                alternativesList.add(Alternative(l, altText))
                            }
                        }
                    }
                    is JSONArray -> {
                        for (idx in 0 until altRaw.length()) {
                            val item = altRaw.opt(idx)
                            if (item is JSONObject) {
                                val letter = item.optString("letra")
                                    .ifBlank { item.optString("letter") }
                                    .ifBlank { defaultLetters.getOrElse(idx) { ('A' + idx).toString() } }
                                    .uppercase()
                                val altText = item.optString("texto")
                                    .ifBlank { item.optString("text") }
                                    .ifBlank { item.optString("descricao") }
                                    .trim()
                                if (altText.isNotBlank()) {
                                    alternativesList.add(Alternative(letter, altText))
                                }
                            } else {
                                val rawText = altRaw.optString(idx, "").trim()
                                if (rawText.isNotBlank()) {
                                    val match = Regex("""^([A-Ea-e])[\)\.\-:\s]+(.*)$""").find(rawText)
                                    if (match != null) {
                                        val letter = match.groupValues[1].uppercase()
                                        val textOnly = match.groupValues[2].trim()
                                        alternativesList.add(Alternative(letter, textOnly.ifBlank { rawText }))
                                    } else {
                                        val assignedLetter = defaultLetters.getOrElse(idx) { ('A' + idx).toString() }
                                        alternativesList.add(Alternative(assignedLetter, rawText))
                                    }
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

            // Gabarito correto: suporta inteiro 0..4 (índice 0 = A) ou letra "A", "B", "C"...
            val correct = when {
                obj.has("respostaCorreta") && obj.optInt("respostaCorreta", -1) in 0..4 -> {
                    val idx = obj.optInt("respostaCorreta")
                    defaultLetters.getOrElse(idx) { "A" }
                }
                obj.has("resposta_correta") && obj.optInt("resposta_correta", -1) in 0..4 && obj.optString("resposta_correta").all { it.isDigit() } -> {
                    val idx = obj.optInt("resposta_correta")
                    defaultLetters.getOrElse(idx) { "A" }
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
                .ifBlank { obj.optString("explicacao_correta") }
                .ifBlank { obj.optString("fundamentacaoCerta") }
                .ifBlank { obj.optString("explicacao") }
                .ifBlank { obj.optString("comentario") }
                .ifBlank { "Fundamentação técnica e jurídica oficial da banca examinadora." }

            val tema = obj.optString("tema")
                .ifBlank { obj.optString("topico") }
                .ifBlank { "Conhecimentos Específicos" }
            val legalArticle = if (tema.isNotBlank()) "Tópico: $tema" else "Carreiras Policiais"

            // Motivos de alternativas erradas
            val wrongReasons = mutableMapOf<String, String>()
            val wrongRaw = when {
                obj.has("fundamentacao_erradas") -> obj.get("fundamentacao_erradas")
                obj.has("fundamentacao_incorretas") -> obj.get("fundamentacao_incorretas")
                obj.has("explicacoes_incorretas") -> obj.get("explicacoes_incorretas")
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
                    defaultLetters.filter { it != correct }.forEach { l ->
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
