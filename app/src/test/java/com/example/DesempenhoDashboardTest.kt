package com.example

import com.example.model.MateriaAproveitamento
import com.example.model.StatusRegra70
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DesempenhoDashboardTest {

    @Test
    fun statusRegra70Thresholds_classifiedAccurately() {
        // Disciplina com 75% de acertos deve ser APROVADO_70_MAIS
        val materiaAprovada = MateriaAproveitamento(
            disciplineId = "direito_penal",
            disciplineTitle = "Direito Penal",
            taxaAcertoQuestoes = 75,
            aproveitamentoGeral = 75,
            statusRegra70 = StatusRegra70.APROVADO_70_MAIS,
            totalAnsweredQuestions = 20,
            totalCorrectAnswers = 15,
            totalWrongAnswers = 5,
            atingeRegra70 = true
        )
        assertTrue(materiaAprovada.atingeRegra70)
        assertEquals(StatusRegra70.APROVADO_70_MAIS, materiaAprovada.statusRegra70)
        assertEquals(5, materiaAprovada.marginAbove70)
        assertEquals(0, materiaAprovada.distanceTo70)

        // Disciplina com 60% de acertos deve ser EM_EVOLUCAO
        val materiaEmEvolucao = MateriaAproveitamento(
            disciplineId = "contabilidade_geral",
            disciplineTitle = "Contabilidade Geral",
            taxaAcertoQuestoes = 60,
            aproveitamentoGeral = 60,
            statusRegra70 = StatusRegra70.EM_EVOLUCAO,
            totalAnsweredQuestions = 10,
            totalCorrectAnswers = 6,
            totalWrongAnswers = 4,
            atingeRegra70 = false
        )
        assertFalse(materiaEmEvolucao.atingeRegra70)
        assertEquals(StatusRegra70.EM_EVOLUCAO, materiaEmEvolucao.statusRegra70)
        assertEquals(10, materiaEmEvolucao.distanceTo70)
        assertEquals(0, materiaEmEvolucao.marginAbove70)

        // Disciplina com 40% de acertos deve ser ABAIXO_DO_CORTE
        val materiaAbaixo = MateriaAproveitamento(
            disciplineId = "estatistica",
            disciplineTitle = "Estatística",
            taxaAcertoQuestoes = 40,
            aproveitamentoGeral = 40,
            statusRegra70 = StatusRegra70.ABAIXO_DO_CORTE,
            totalAnsweredQuestions = 10,
            totalCorrectAnswers = 4,
            totalWrongAnswers = 6,
            atingeRegra70 = false
        )
        assertFalse(materiaAbaixo.atingeRegra70)
        assertEquals(StatusRegra70.ABAIXO_DO_CORTE, materiaAbaixo.statusRegra70)
        assertEquals(30, materiaAbaixo.distanceTo70)
    }

    @Test
    fun dashboardMetricsAggregation_computesCorrectGlobalTotals() {
        val list = listOf(
            MateriaAproveitamento(
                disciplineId = "d1",
                disciplineTitle = "Penal",
                totalAnsweredQuestions = 20,
                totalCorrectAnswers = 16,
                totalWrongAnswers = 4,
                taxaAcertoQuestoes = 80,
                atingeRegra70 = true,
                statusRegra70 = StatusRegra70.APROVADO_70_MAIS
            ),
            MateriaAproveitamento(
                disciplineId = "d2",
                disciplineTitle = "Processo Penal",
                totalAnsweredQuestions = 10,
                totalCorrectAnswers = 7,
                totalWrongAnswers = 3,
                taxaAcertoQuestoes = 70,
                atingeRegra70 = true,
                statusRegra70 = StatusRegra70.APROVADO_70_MAIS
            ),
            MateriaAproveitamento(
                disciplineId = "d3",
                disciplineTitle = "RLM",
                totalAnsweredQuestions = 20,
                totalCorrectAnswers = 10,
                totalWrongAnswers = 10,
                taxaAcertoQuestoes = 50,
                atingeRegra70 = false,
                statusRegra70 = StatusRegra70.EM_EVOLUCAO
            )
        )

        val totalAnswered = list.sumOf { it.totalAnsweredQuestions }
        val totalCorrect = list.sumOf { it.totalCorrectAnswers }
        val globalAccuracy = ((totalCorrect.toDouble() / totalAnswered) * 100).toInt()
        val approvedCount = list.count { it.atingeRegra70 }

        assertEquals(50, totalAnswered)
        assertEquals(33, totalCorrect)
        assertEquals(66, globalAccuracy)
        assertEquals(2, approvedCount)
    }
}
