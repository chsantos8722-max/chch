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
    val categoriaMilitar: String,
    val nomeQuadro: String,
    val descricaoDivisa: String,
    val chevronCount: Int = 0,
    val hasLosango: Boolean = false,
    val estrelaCount: Int = 0,
    val estrelaOficialCount: Int = 0,
    val rosetaCount: Int = 0,
    val hasResplendor: Boolean = false
) {
    RECRUTA(
        titulo = "Recruta",
        nivel = 0,
        insignia = "🔰 RECRUTA",
        categoriaMilitar = "Praça Especial",
        nomeQuadro = "RECRUTA",
        descricaoDivisa = "Praça inicial em formação sem divisas. Início da jornada policial e militar.",
        chevronCount = 0
    ),
    SOLDADO(
        titulo = "Soldado",
        nivel = 1,
        insignia = "⭐ SOLDADO",
        categoriaMilitar = "Praça",
        nomeQuadro = "SOLDADO",
        descricaoDivisa = "1ª Divisa conquistada (1 chevron). Primeira promoção concedida após vencer a 1ª fase com êxito.",
        chevronCount = 1
    ),
    CABO(
        titulo = "Cabo",
        nivel = 2,
        insignia = "⭐⭐ CABO",
        categoriaMilitar = "Praça",
        nomeQuadro = "CABO",
        descricaoDivisa = "2ª Divisa conquistada (2 chevrons sobrepostos). Promoção de praça do Exército.",
        chevronCount = 2
    ),
    TERCEIRO_SARGENTO(
        titulo = "3º Sargento",
        nivel = 3,
        insignia = "🥉 3º SARGENTO",
        categoriaMilitar = "Graduado",
        nomeQuadro = "3º SARGENTO",
        descricaoDivisa = "3ª Divisa conquistada (3 chevrons sobrepostos). Ingresso no corpo de graduados.",
        chevronCount = 3
    ),
    SEGUNDO_SARGENTO(
        titulo = "2º Sargento",
        nivel = 4,
        insignia = "🥈 2º SARGENTO",
        categoriaMilitar = "Graduado",
        nomeQuadro = "2º SARGENTO",
        descricaoDivisa = "4ª Divisa conquistada (4 chevrons sobrepostos). Graduado experiente de operações.",
        chevronCount = 4
    ),
    PRIMEIRO_SARGENTO(
        titulo = "1º Sargento",
        nivel = 5,
        insignia = "🥇 1º SARGENTO",
        categoriaMilitar = "Graduado",
        nomeQuadro = "1º SARGENTO",
        descricaoDivisa = "5ª Divisa conquistada (5 chevrons sobrepostos). Grau máximo de sargentos.",
        chevronCount = 5
    ),
    SUBTENENTE(
        titulo = "Subtenente",
        nivel = 6,
        insignia = "🎖️ SUBTENENTE",
        categoriaMilitar = "Praça Especial / Graduado",
        nomeQuadro = "SUBTENENTE",
        descricaoDivisa = "Losango vazado prateado. A mais alta graduação de praça do Exército Brasileiro.",
        hasLosango = true
    ),
    ASPIRANTE_A_OFICIAL(
        titulo = "Aspirante a Oficial",
        nivel = 7,
        insignia = "⭐ ASPIRANTE A OFICIAL",
        categoriaMilitar = "Praça Especial",
        nomeQuadro = "ASPIRANTE",
        descricaoDivisa = "1 Estrela cheia prateada. Transição para o oficialato das forças armadas.",
        estrelaCount = 1
    ),
    SEGUNDO_TENENTE(
        titulo = "2º Tenente",
        nivel = 8,
        insignia = "⭐⭐ 2º TENENTE",
        categoriaMilitar = "Oficial Subalterno",
        nomeQuadro = "2º TENENTE",
        descricaoDivisa = "1 Estrela de oficial do Exército com núcleo circular.",
        estrelaOficialCount = 1
    ),
    PRIMEIRO_TENENTE(
        titulo = "1º Tenente",
        nivel = 9,
        insignia = "⭐⭐⭐ 1º TENENTE",
        categoriaMilitar = "Oficial Subalterno",
        nomeQuadro = "1º TENENTE",
        descricaoDivisa = "2 Estrelas de oficial alinhadas verticalmente.",
        estrelaOficialCount = 2
    ),
    CAPITAO(
        titulo = "Capitão",
        nivel = 10,
        insignia = "⚔️ CAPITÃO",
        categoriaMilitar = "Oficial Intermediário",
        nomeQuadro = "CAPITÃO",
        descricaoDivisa = "3 Estrelas de oficial alinhadas verticalmente. Posto de comando de companhia.",
        estrelaOficialCount = 3
    ),
    MAJOR(
        titulo = "Major",
        nivel = 11,
        insignia = "🛡️ MAJOR",
        categoriaMilitar = "Oficial Superior",
        nomeQuadro = "MAJOR",
        descricaoDivisa = "1 Roseta militar de oficial superior + 2 estrelas alinhadas.",
        estrelaOficialCount = 2,
        rosetaCount = 1
    ),
    TENENTE_CORONEL(
        titulo = "Tenente-Coronel",
        nivel = 12,
        insignia = "🦅 TENENTE-CORONEL",
        categoriaMilitar = "Oficial Superior",
        nomeQuadro = "TENENTE CORONEL",
        descricaoDivisa = "2 Rosetas militares + 1 estrela de oficial.",
        estrelaOficialCount = 1,
        rosetaCount = 2
    ),
    CORONEL(
        titulo = "Coronel",
        nivel = 13,
        insignia = "🦅👑 CORONEL",
        categoriaMilitar = "Oficial Superior",
        nomeQuadro = "CORONEL",
        descricaoDivisa = "3 Rosetas militares alinhadas verticalmente. Posto máximo de oficial superior.",
        rosetaCount = 3
    ),
    GENERAL_DE_BRIGADA(
        titulo = "General de Brigada",
        nivel = 14,
        insignia = "⭐⭐ GENERAL DE BRIGADA",
        categoriaMilitar = "Oficial General",
        nomeQuadro = "GENERAL DE BRIGADA",
        descricaoDivisa = "Resplendor das Armas Nacionais da República + 2 estrelas prateadas.",
        estrelaOficialCount = 2,
        hasResplendor = true
    ),
    GENERAL_DE_DIVISAO(
        titulo = "General de Divisão",
        nivel = 15,
        insignia = "⭐⭐⭐ GENERAL DE DIVISÃO",
        categoriaMilitar = "Oficial General",
        nomeQuadro = "GEN DE DIVISÃO",
        descricaoDivisa = "Resplendor das Armas Nacionais + 3 estrelas prateadas.",
        estrelaOficialCount = 3,
        hasResplendor = true
    ),
    GENERAL_DE_EXERCITO(
        titulo = "General de Exército",
        nivel = 16,
        insignia = "⭐⭐⭐⭐ GENERAL DE EXÉRCITO",
        categoriaMilitar = "Oficial General",
        nomeQuadro = "GENERAL DE EXÉRCITO",
        descricaoDivisa = "Resplendor das Armas Nacionais + 4 estrelas em cruz.",
        estrelaOficialCount = 4,
        hasResplendor = true
    ),
    MARECHAL(
        titulo = "Marechal",
        nivel = 17,
        insignia = "🎖️👑 MARECHAL",
        categoriaMilitar = "Dignidade Máxima Militar",
        nomeQuadro = "MARECHAL",
        descricaoDivisa = "Resplendor das Armas Nacionais + 5 estrelas em coroa. Dignidade e glória máxima.",
        estrelaOficialCount = 5,
        hasResplendor = true
    );

    val fasesNecessarias: Int get() = nivel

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
