package com.example.model

import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity

/**
 * Status individual de cada fase em relação à Regra dos 70%.
 */
data class PhaseMasteryStatus(
    val phaseId: String,
    val disciplineId: String,
    val phaseNumber: Int,
    val title: String,
    val bestScorePercent: Int,
    val isCompleted: Boolean,
    val isUnlocked: Boolean,
    val requiredScorePercent: Int = 70
) {
    val isMastered: Boolean get() = isCompleted || bestScorePercent >= requiredScorePercent
    val distanceTo70: Int get() = bestScorePercent - requiredScorePercent
}

/**
 * Métricas de domínio calculadas por disciplina individual com base na Regra dos 70%.
 */
data class DisciplineMasteryStats(
    val disciplineId: String,
    val title: String,
    val iconName: String,
    val totalPhases: Int,
    val masteredPhases: Int,
    val masteryPercentage: Int,
    val averageScorePercent: Int,
    val isTargetMet: Boolean,
    val phases: List<PhaseMasteryStatus>
)

/**
 * Modelo global de acompanhamento de progresso com base na Regra dos 70%.
 * Avalia o aproveitamento nas carreiras policiais, onde 70% de acertos é o
 * patamar indispensável para aprovação e destravamento progressivo das fases.
 */
data class Regra70DominioStats(
    val totalPhases: Int = 0,
    val masteredPhases: Int = 0,
    val inProgressPhases: Int = 0,
    val lockedPhases: Int = 0,
    val masteryPercentage: Int = 0,
    val averageScoreAttempted: Int = 0,
    val attemptedPhasesCount: Int = 0,
    val targetThreshold: Int = 70,
    val marginToThreshold: Int = 0,
    val disciplinesMastery: List<DisciplineMasteryStats> = emptyList(),
    val totalDisciplines: Int = 0,
    val disciplinesMasteredCount: Int = 0,
    val tacticalRank: String = "Cadete Operacional",
    val tacticalDiagnostic: String = ""
) {
    val isTargetReached: Boolean get() = masteryPercentage >= targetThreshold
    val hasAttemptedAny: Boolean get() = attemptedPhasesCount > 0
}

/**
 * Mecanismo de cálculo do domínio atual do usuário com base na Regra dos 70%.
 */
object Regra70Calculator {
    const val TARGET_THRESHOLD = 70

    fun calculate(
        disciplines: List<DisciplineEntity>,
        allPhases: List<PhaseEntity>
    ): Regra70DominioStats {
        val totalPhases = allPhases.size
        val masteredPhases = allPhases.count { it.completed || it.bestScorePercent >= TARGET_THRESHOLD }
        val inProgressPhases = allPhases.count { !it.completed && it.bestScorePercent in 1 until TARGET_THRESHOLD }
        val lockedPhases = allPhases.count { !it.isUnlocked && !it.completed }

        val masteryPercentage = if (totalPhases > 0) {
            ((masteredPhases.toDouble() / totalPhases.toDouble()) * 100).toInt().coerceIn(0, 100)
        } else 0

        val attemptedPhases = allPhases.filter { it.bestScorePercent > 0 || it.completed }
        val averageScoreAttempted = if (attemptedPhases.isNotEmpty()) {
            attemptedPhases.map { it.bestScorePercent }.average().toInt().coerceIn(0, 100)
        } else 0

        val marginToThreshold = if (attemptedPhases.isNotEmpty()) {
            averageScoreAttempted - TARGET_THRESHOLD
        } else 0

        val disciplinesMastery = disciplines.map { disc ->
            val discPhases = allPhases.filter { it.disciplineId == disc.disciplineId }
            val discTotal = discPhases.size
            val discMastered = discPhases.count { it.completed || it.bestScorePercent >= TARGET_THRESHOLD }
            val discMasteryPercent = if (discTotal > 0) {
                ((discMastered.toDouble() / discTotal.toDouble()) * 100).toInt().coerceIn(0, 100)
            } else 0

            val discAttempted = discPhases.filter { it.bestScorePercent > 0 || it.completed }
            val discAvg = if (discAttempted.isNotEmpty()) {
                discAttempted.map { it.bestScorePercent }.average().toInt().coerceIn(0, 100)
            } else 0

            val phaseStatuses = discPhases.map { p ->
                PhaseMasteryStatus(
                    phaseId = p.id,
                    disciplineId = p.disciplineId,
                    phaseNumber = p.phaseNumber,
                    title = p.title,
                    bestScorePercent = p.bestScorePercent,
                    isCompleted = p.completed,
                    isUnlocked = p.isUnlocked,
                    requiredScorePercent = p.requiredScorePercent
                )
            }

            DisciplineMasteryStats(
                disciplineId = disc.disciplineId,
                title = disc.title,
                iconName = disc.iconName,
                totalPhases = discTotal,
                masteredPhases = discMastered,
                masteryPercentage = discMasteryPercent,
                averageScorePercent = discAvg,
                isTargetMet = discMasteryPercent >= TARGET_THRESHOLD,
                phases = phaseStatuses
            )
        }

        val totalDisciplines = disciplines.size
        val disciplinesMasteredCount = disciplinesMastery.count { it.masteryPercentage >= TARGET_THRESHOLD }

        val rank = when {
            masteryPercentage == 100 -> "Comandante • Domínio Tático 100%"
            masteryPercentage >= 85 -> "Agente Especial • Acima do Ponto de Corte"
            masteryPercentage >= 70 -> "Policial Apto • Meta dos 70% Conquistada"
            masteryPercentage >= 50 -> "Investigador Operacional"
            masteryPercentage >= 25 -> "Aspirante Tático"
            else -> "Cadete em Treinamento"
        }

        val neededPhasesTo70 = (((totalPhases * 0.70).toInt()) - masteredPhases).coerceAtLeast(0)

        val diagnostic = when {
            masteryPercentage == 100 ->
                "Gabaritou o edital! Todas as fases foram concluídas com mais de 70% de aproveitamento."
            masteryPercentage >= 70 ->
                "Você superou a Regra dos 70%! Seu índice global coloca você dentro da faixa de vagas dos concursos policiais."
            masteryPercentage >= 40 ->
                "Ritmo tático consistente. Faltam apenas $neededPhasesTo70 fase(s) com 70%+ para atingir o domínio geral de corte."
            attemptedPhases.isNotEmpty() ->
                "Treinamento iniciado. A meta da Regra dos 70% requer 70% de acertos para liberação e consolidação da disciplina."
            else ->
                "Inicie a resolução das fases. Ao atingir 70% de acertos em cada nível, a próxima fase será destravada automaticamente."
        }

        return Regra70DominioStats(
            totalPhases = totalPhases,
            masteredPhases = masteredPhases,
            inProgressPhases = inProgressPhases,
            lockedPhases = lockedPhases,
            masteryPercentage = masteryPercentage,
            averageScoreAttempted = averageScoreAttempted,
            attemptedPhasesCount = attemptedPhases.size,
            targetThreshold = TARGET_THRESHOLD,
            marginToThreshold = marginToThreshold,
            disciplinesMastery = disciplinesMastery,
            totalDisciplines = totalDisciplines,
            disciplinesMasteredCount = disciplinesMasteredCount,
            tacticalRank = rank,
            tacticalDiagnostic = diagnostic
        )
    }
}
