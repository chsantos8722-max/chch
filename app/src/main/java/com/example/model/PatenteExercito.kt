package com.example.model

import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.ProgressRecordEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Hierarquia oficial do Exército Brasileiro em ordem estritamente crescente.
 * Ordem:
 * Recruta → Soldado → Cabo → 3º Sargento → 2º Sargento → 1º Sargento →
 * Subtenente → Aspirante a Oficial → 2º Tenente → 1º Tenente → Capitão →
 * Major → Tenente-Coronel → Coronel → General de Brigada → General de Divisão →
 * General de Exército → Marechal.
 */
enum class PatenteExercitoBrasileiro(
    val titulo: String,
    val nivel: Int,
    val insignia: String,
    val categoriaMilitar: String
) {
    RECRUTA("Recruta", 0, "🔰 RECRUTA", "Praça Especial"),
    SOLDADO("Soldado", 1, "⭐ SOLDADO", "Praça"),
    CABO("Cabo", 2, "⭐⭐ CABO", "Praça"),
    TERCEIRO_SARGENTO("3º Sargento", 3, "🥉 3º SARGENTO", "Graduado"),
    SEGUNDO_SARGENTO("2º Sargento", 4, "🥈 2º SARGENTO", "Graduado"),
    PRIMEIRO_SARGENTO("1º Sargento", 5, "🥇 1º SARGENTO", "Graduado"),
    SUBTENENTE("Subtenente", 6, "🎖️ SUBTENENTE", "Praça Especial / Graduado"),
    ASPIRANTE_A_OFICIAL("Aspirante a Oficial", 7, "⭐ ASPIRANTE A OFICIAL", "Praça Especial"),
    SEGUNDO_TENENTE("2º Tenente", 8, "⭐⭐ 2º TENENTE", "Oficial Subalterno"),
    PRIMEIRO_TENENTE("1º Tenente", 9, "⭐⭐⭐ 1º TENENTE", "Oficial Subalterno"),
    CAPITAO("Capitão", 10, "⚔️ CAPITÃO", "Oficial Intermediário"),
    MAJOR("Major", 11, "🛡️ MAJOR", "Oficial Superior"),
    TENENTE_CORONEL("Tenente-Coronel", 12, "🦅 TENENTE-CORONEL", "Oficial Superior"),
    CORONEL("Coronel", 13, "🦅👑 CORONEL", "Oficial Superior"),
    GENERAL_DE_BRIGADA("General de Brigada", 14, "⭐⭐ GENERAL DE BRIGADA", "Oficial General"),
    GENERAL_DE_DIVISAO("General de Divisão", 15, "⭐⭐⭐ GENERAL DE DIVISÃO", "Oficial General"),
    GENERAL_DE_EXERCITO("General de Exército", 16, "⭐⭐⭐⭐ GENERAL DE EXÉRCITO", "Oficial General"),
    MARECHAL("Marechal", 17, "🎖️👑 MARECHAL", "Dignidade Máxima Militar");

    companion object {
        val hierarquiaOrdenada: List<PatenteExercitoBrasileiro> = entries

        fun obterPorFasesVencidas(fasesVencidasCount: Int): PatenteExercitoBrasileiro {
            val maxNivel = hierarquiaOrdenada.size - 1
            val nivelAlcancado = fasesVencidasCount.coerceIn(0, maxNivel)
            return hierarquiaOrdenada[nivelAlcancado]
        }
    }
}

/**
 * Informações do nível atual de patente e da próxima promoção.
 */
data class PatenteProgressoInfo(
    val patenteAtual: PatenteExercitoBrasileiro,
    val proximaPatente: PatenteExercitoBrasileiro?,
    val fasesVencidasCount: Int,
    val totalFasesEdital: Int,
    val isMaxPatente: Boolean,
    val progressoPercentualCarreira: Int,
    val progressoFracaoCarreira: Float,
    val criterioNecessario: String,
    val mensagemStatus: String,
    val extraPatenteXp: Int = 0,
    val streakDays: Int = 0
)

/**
 * Representação detalhada de cada fase do edital para exibição nos cards.
 */
data class FaseItemEdital(
    val id: String,
    val disciplineId: String,
    val disciplineTitle: String,
    val phaseNumber: Int,
    val title: String,
    val subtitle: String,
    val focusDescription: String,
    val isVencida: Boolean,
    val isAberta: Boolean,
    val dataConclusaoFormatada: String?,
    val bestScorePercent: Int,
    val requiredScorePercent: Int = 70,
    val criterioConclusao: String = "Acertar ≥ 70% das questões"
)

/**
 * Modelo completo consolidando as três seções exigidas:
 * 1. Fases Vencidas
 * 2. Fases Abertas
 * 3. Patente
 */
data class EditalProgressoCompleto(
    val patenteInfo: PatenteProgressoInfo,
    val fasesVencidas: List<FaseItemEdital>,
    val fasesAbertas: List<FaseItemEdital>,
    val fasesBloqueadas: List<FaseItemEdital>
)

object PatenteProgressoCalculator {
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy 'às' HH:mm", Locale.forLanguageTag("pt-BR"))

    fun calcular(
        allPhases: List<PhaseEntity>,
        disciplines: List<DisciplineEntity>,
        progressRecords: List<ProgressRecordEntity> = emptyList(),
        extraPatenteXp: Int = 0,
        streakDays: Int = 0
    ): EditalProgressoCompleto {
        val hierarquia = PatenteExercitoBrasileiro.hierarquiaOrdenada
        val maxNivel = hierarquia.size - 1 // 17 (Marechal)

        val disciplinesMap = disciplines.associateBy { it.disciplineId }
        val recordsByPhase = progressRecords
            .filter { it.scorePercent >= 70 }
            .groupBy { it.phaseId }

        val fasesVencidasItems = mutableListOf<FaseItemEdital>()
        val fasesAbertasItems = mutableListOf<FaseItemEdital>()
        val fasesBloqueadasItems = mutableListOf<FaseItemEdital>()

        for (phase in allPhases) {
            val discTitle = disciplinesMap[phase.disciplineId]?.title ?: phase.disciplineId.replace("_", " ").replaceFirstChar { it.uppercase() }
            val latestRecord = recordsByPhase[phase.id]?.maxByOrNull { it.timestamp }
            val dataConclusao = if (phase.completed) {
                if (latestRecord != null && latestRecord.timestamp > 0L) {
                    dateFormat.format(Date(latestRecord.timestamp))
                } else {
                    "Concluída com êxito"
                }
            } else null

            val item = FaseItemEdital(
                id = phase.id,
                disciplineId = phase.disciplineId,
                disciplineTitle = discTitle,
                phaseNumber = phase.phaseNumber,
                title = phase.title,
                subtitle = phase.subtitle,
                focusDescription = phase.focusDescription,
                isVencida = phase.completed,
                isAberta = phase.isUnlocked && !phase.completed,
                dataConclusaoFormatada = dataConclusao,
                bestScorePercent = phase.bestScorePercent,
                requiredScorePercent = phase.requiredScorePercent,
                criterioConclusao = "Acertar ≥ 70% das questões (Regra dos 70%)"
            )

            when {
                phase.completed -> fasesVencidasItems.add(item)
                phase.isUnlocked -> fasesAbertasItems.add(item)
                else -> fasesBloqueadasItems.add(item)
            }
        }

        val completedCount = fasesVencidasItems.size
        val currentRankIndex = completedCount.coerceIn(0, maxNivel)
        val patenteAtual = hierarquia[currentRankIndex]

        val isMaxPatente = currentRankIndex >= maxNivel
        val proximaPatente = if (isMaxPatente) null else hierarquia[currentRankIndex + 1]

        val progressoFracao = (currentRankIndex.toFloat() / maxNivel.toFloat()).coerceIn(0f, 1f)
        val progressoPercent = (progressoFracao * 100).toInt()

        val criterioNecessario = if (isMaxPatente) {
            "Patente máxima alcançada. Todas as patentes foram conquistadas! A progressão máxima da carreira foi atingida."
        } else {
            val prox = proximaPatente!!.titulo
            "Conclua 1 fase aberta com aproveitamento ≥ 70% para ser promovido a $prox."
        }

        val mensagemStatus = if (isMaxPatente) {
            "Patente máxima alcançada"
        } else {
            "Fases vencidas: $completedCount | Próxima promoção: ${proximaPatente?.titulo}"
        }

        val patenteInfo = PatenteProgressoInfo(
            patenteAtual = patenteAtual,
            proximaPatente = proximaPatente,
            fasesVencidasCount = completedCount,
            totalFasesEdital = allPhases.size,
            isMaxPatente = isMaxPatente,
            progressoPercentualCarreira = progressoPercent,
            progressoFracaoCarreira = progressoFracao,
            criterioNecessario = criterioNecessario,
            mensagemStatus = mensagemStatus,
            extraPatenteXp = extraPatenteXp,
            streakDays = streakDays
        )

        return EditalProgressoCompleto(
            patenteInfo = patenteInfo,
            fasesVencidas = fasesVencidasItems.sortedBy { it.phaseNumber },
            fasesAbertas = fasesAbertasItems.sortedBy { it.phaseNumber },
            fasesBloqueadas = fasesBloqueadasItems.sortedBy { it.phaseNumber }
        )
    }
}
