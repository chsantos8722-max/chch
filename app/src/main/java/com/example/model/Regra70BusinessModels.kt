package com.example.model

import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.ProgressRecordEntity
import com.example.data.db.entity.QuestionEntity

/**
 * Classificação tática de aproveitamento com base na Regra dos 70% das carreiras policiais.
 */
enum class StatusRegra70(val rotulo: String, val thresholdMinimo: Int) {
    APROVADO_70_MAIS("Aprovado (≥ 70%)", 70),
    EM_EVOLUCAO("Em Evolução (50% a 69%)", 50),
    ABAIXO_DO_CORTE("Abaixo do Corte (< 50%)", 0),
    NAO_INICIADO("Não Iniciado", 0);

    val isAprovado: Boolean get() = this == APROVADO_70_MAIS
}

/**
 * Modelo detalhado de aproveitamento e taxa de acertos por matéria/disciplina.
 *
 * Contém o cálculo consolidado da porcentagem de acertos por matéria e o controle
 * de liberação do acesso às fases avançadas do estudo pela Regra dos 70%.
 */
data class MateriaAproveitamento(
    val disciplineId: String,
    val disciplineTitle: String,
    val iconName: String = "",
    val totalQuestionsInDiscipline: Int = 0,
    val totalAnsweredQuestions: Int = 0,
    val totalCorrectAnswers: Int = 0,
    val totalWrongAnswers: Int = 0,
    /**
     * Porcentagem de acertos direta nas questões resolvidas da matéria (0..100%).
     */
    val taxaAcertoQuestoes: Int = 0,
    /**
     * Média percentual das notas obtidas nas fases desta matéria (0..100%).
     */
    val mediaPontuacaoFases: Int = 0,
    /**
     * Aproveitamento geral consolidado para Carreiras Policiais (0..100%).
     */
    val aproveitamentoGeral: Int = 0,
    val totalPhases: Int = 0,
    val unlockedPhasesCount: Int = 0,
    val completedPhasesCount: Int = 0,
    /**
     * Indica se a matéria atingiu a meta indispensável da Regra dos 70%.
     */
    val atingeRegra70: Boolean = false,
    /**
     * Quantidade total de Fases Avançadas do estudo (fases 4 e 5, ou 3+ em matérias menores).
     */
    val fasesAvancadasTotal: Int = 0,
    /**
     * Quantidade de Fases Avançadas atualmente liberadas para o usuário.
     */
    val fasesAvancadasLiberadasCount: Int = 0,
    /**
     * Indica se o concurseiro liberou o acesso a pelo menos uma Fase Avançada.
     */
    val temFaseAvancadaLiberada: Boolean = false,
    /**
     * Indica se todas as Fases Avançadas desta matéria foram desbloqueadas.
     */
    val todasFasesAvancadasLiberadas: Boolean = false,
    val statusRegra70: StatusRegra70 = StatusRegra70.NAO_INICIADO,
    val statusDiagnostico: String = "",
    val proximaFaseBloqueada: PhaseEntity? = null
) {
    val distanceTo70: Int
        get() = (70 - aproveitamentoGeral).coerceAtLeast(0)

    val marginAbove70: Int
        get() = (aproveitamentoGeral - 70).coerceAtLeast(0)
}

/**
 * Resultado da avaliação de desbloqueio das fases avançadas.
 */
data class DesbloqueioFasesResult(
    val isApproved: Boolean,
    val scorePercent: Int,
    val unlockedNextPhaseId: String? = null,
    val unlockedAdvancedPhaseIds: List<String> = emptyList(),
    val fasesAvancadasLiberadas: Boolean = false,
    val mensagemNotificacao: String = "",
    val aproveitamentoAtualizado: MateriaAproveitamento? = null
)

/**
 * Motor de regras de negócio para a Regra dos 70% e cálculo de aproveitamento por matéria.
 */
object Regra70BusinessCalculator {
    const val PONTO_DE_CORTE_REGRA_70 = 70
    const val NUMERO_PRIMEIRA_FASE_AVANCADA = 4 // Fases 4 e 5 são fases avançadas do estudo

    /**
     * Calcula com precisão a porcentagem de acertos por matéria com base nos registros
     * de progresso, fases e histórico de questões.
     */
    fun calcularPorcentagemAcertosMateria(
        discipline: DisciplineEntity,
        phases: List<PhaseEntity>,
        records: List<ProgressRecordEntity>,
        questions: List<QuestionEntity> = emptyList()
    ): MateriaAproveitamento {
        val discPhases = phases.filter { it.disciplineId == discipline.disciplineId }.sortedBy { it.phaseNumber }
        val discRecords = records.filter { it.disciplineId == discipline.disciplineId }
        val discQuestions = questions.filter { it.disciplineId == discipline.disciplineId }

        // Extrai totais de questões respondidas e acertos
        val recordsTotal = discRecords.sumOf { it.totalCount }
        val recordsCorrect = discRecords.sumOf { it.correctCount }

        val questionsTotal = discQuestions.sumOf { it.timesAnsweredCorrectly + it.timesAnsweredWrongly }
        val questionsCorrect = discQuestions.sumOf { it.timesAnsweredCorrectly }

        // Prioriza a fonte com maior volume de histórico
        val totalAnswered = maxOf(recordsTotal, questionsTotal)
        val totalCorrect = if (recordsTotal >= questionsTotal && recordsTotal > 0) {
            recordsCorrect
        } else {
            questionsCorrect
        }
        val totalWrong = (totalAnswered - totalCorrect).coerceAtLeast(0)

        // 1. Porcentagem de acertos direta nas questões resolvidas
        val taxaAcerto = if (totalAnswered > 0) {
            ((totalCorrect.toDouble() / totalAnswered.toDouble()) * 100).toInt().coerceIn(0, 100)
        } else 0

        // 2. Média percentual nas fases tentadas
        val attemptedPhases = discPhases.filter { it.bestScorePercent > 0 || it.completed }
        val mediaFases = if (attemptedPhases.isNotEmpty()) {
            attemptedPhases.map { it.bestScorePercent }.average().toInt().coerceIn(0, 100)
        } else 0

        // 3. Aproveitamento geral consolidado
        val aproveitamentoGeral = if (totalAnswered > 0 && attemptedPhases.isNotEmpty()) {
            maxOf(taxaAcerto, mediaFases)
        } else if (attemptedPhases.isNotEmpty()) {
            mediaFases
        } else {
            taxaAcerto
        }

        // Fases com pontuação de corte atingida
        val fasesAprovadas = discPhases.count { it.completed || it.bestScorePercent >= PONTO_DE_CORTE_REGRA_70 }

        // Atinge regra dos 70% se:
        // - Aproveitamento geral >= 70% E pelo menos uma fase tentada, OU
        // - Proporção de fases concluídas >= 70%
        val atingeRegra70 = (aproveitamentoGeral >= PONTO_DE_CORTE_REGRA_70 && (attemptedPhases.isNotEmpty() || totalAnswered > 0)) ||
                (discPhases.isNotEmpty() && (fasesAprovadas.toDouble() / discPhases.size.toDouble()) >= 0.7)

        // Identificação de fases avançadas do estudo
        val thresholdAvancada = if (discPhases.size >= 4) NUMERO_PRIMEIRA_FASE_AVANCADA else 3
        val fasesAvancadas = discPhases.filter { it.phaseNumber >= thresholdAvancada }
        val fasesAvancadasLiberadasCount = fasesAvancadas.count { it.isUnlocked }
        val temAvancadaLiberada = fasesAvancadasLiberadasCount > 0
        val todasAvancadasLiberadas = fasesAvancadas.isNotEmpty() && (fasesAvancadasLiberadasCount == fasesAvancadas.size)

        val proximaBloqueada = discPhases.firstOrNull { !it.isUnlocked }

        val status = when {
            totalAnswered == 0 && attemptedPhases.isEmpty() -> StatusRegra70.NAO_INICIADO
            aproveitamentoGeral >= PONTO_DE_CORTE_REGRA_70 -> StatusRegra70.APROVADO_70_MAIS
            aproveitamentoGeral >= 50 -> StatusRegra70.EM_EVOLUCAO
            else -> StatusRegra70.ABAIXO_DO_CORTE
        }

        val diagnostico = when {
            atingeRegra70 ->
                "Aproveitamento excelente de $aproveitamentoGeral%! A Regra dos 70% foi superada e as fases avançadas de aprofundamento estão liberadas."
            totalAnswered > 0 || attemptedPhases.isNotEmpty() ->
                "Aproveitamento atual de $aproveitamentoGeral%. Faltam ${70 - aproveitamentoGeral}% de acertos para atingir o ponto de corte e liberar as Fases Avançadas."
            else ->
                "Inicie os simulados desta matéria. Ao alcançar 70% de acertos, o acesso às Fases Avançadas será liberado automaticamente."
        }

        return MateriaAproveitamento(
            disciplineId = discipline.disciplineId,
            disciplineTitle = discipline.title,
            iconName = discipline.iconName,
            totalQuestionsInDiscipline = if (discQuestions.isNotEmpty()) discQuestions.size else (discPhases.size * 10),
            totalAnsweredQuestions = totalAnswered,
            totalCorrectAnswers = totalCorrect,
            totalWrongAnswers = totalWrong,
            taxaAcertoQuestoes = taxaAcerto,
            mediaPontuacaoFases = mediaFases,
            aproveitamentoGeral = aproveitamentoGeral,
            totalPhases = discPhases.size,
            unlockedPhasesCount = discPhases.count { it.isUnlocked },
            completedPhasesCount = discPhases.count { it.completed },
            atingeRegra70 = atingeRegra70,
            fasesAvancadasTotal = fasesAvancadas.size,
            fasesAvancadasLiberadasCount = fasesAvancadasLiberadasCount,
            temFaseAvancadaLiberada = temAvancadaLiberada,
            todasFasesAvancadasLiberadas = todasAvancadasLiberadas,
            statusRegra70 = status,
            statusDiagnostico = diagnostico,
            proximaFaseBloqueada = proximaBloqueada
        )
    }

    /**
     * Aplica a lógica de negócio da Regra dos 70% sobre o resultado de uma fase
     * para decidir se a próxima fase e as fases avançadas devem ser desbloqueadas.
     */
    fun avaliarDesbloqueio(
        scorePercent: Int,
        currentPhaseNumber: Int,
        allPhases: List<PhaseEntity>,
        aproveitamentoMateria: MateriaAproveitamento?
    ): DesbloqueioFasesResult {
        val isApproved = scorePercent >= PONTO_DE_CORTE_REGRA_70
        val advancedUnlockedIds = mutableListOf<String>()
        var nextPhaseId: String? = null

        if (isApproved) {
            // 1. Desbloqueia a fase seguinte imediata
            val nextPhase = allPhases.firstOrNull { it.phaseNumber == currentPhaseNumber + 1 }
            if (nextPhase != null && !nextPhase.isUnlocked) {
                nextPhaseId = nextPhase.id
            }

            // 2. Se a pontuação na fase atingir >= 70% e o concurseiro concluiu a Fase 3
            // (pré-requisito de consolidação), ou se o aproveitamento acumulado da matéria for >= 70%,
            // libera o acesso a todas as fases avançadas do estudo policial (Fases 4 e 5)
            val cumulativeScore = aproveitamentoMateria?.aproveitamentoGeral ?: scorePercent
            val thresholdAvancada = if (allPhases.size >= 4) NUMERO_PRIMEIRA_FASE_AVANCADA else 3

            if (cumulativeScore >= PONTO_DE_CORTE_REGRA_70 || currentPhaseNumber >= 3) {
                allPhases
                    .filter { it.phaseNumber >= thresholdAvancada && !it.isUnlocked }
                    .forEach { phase ->
                        advancedUnlockedIds.add(phase.id)
                    }
            }
        }

        val message = when {
            isApproved && advancedUnlockedIds.isNotEmpty() ->
                "Meta dos 70% alcançada! Fase aprovada e Fases Avançadas do estudo liberadas!"
            isApproved && nextPhaseId != null ->
                "Aprovado com ${scorePercent}%! Próxima fase destravada com sucesso."
            isApproved ->
                "Excelente! Aproveitamento de ${scorePercent}% consolidado nesta fase."
            else ->
                "Pontuação de ${scorePercent}% insuficiente. A Regra dos 70% exige no mínimo 70% para liberar fases avançadas."
        }

        return DesbloqueioFasesResult(
            isApproved = isApproved,
            scorePercent = scorePercent,
            unlockedNextPhaseId = nextPhaseId,
            unlockedAdvancedPhaseIds = advancedUnlockedIds,
            fasesAvancadasLiberadas = advancedUnlockedIds.isNotEmpty(),
            mensagemNotificacao = message,
            aproveitamentoAtualizado = aproveitamentoMateria
        )
    }
}
