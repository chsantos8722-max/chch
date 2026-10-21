package com.example

import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.ProgressRecordEntity
import com.example.model.Regra70BusinessCalculator
import com.example.model.StatusRegra70
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Regra70BusinessLogicTest {

    private val discipline = DisciplineEntity(
        disciplineId = "direito_administrativo",
        categoryId = "juridica",
        title = "Direito Administrativo",
        shortName = "D. Adm",
        description = "Regime jurídico-administrativo e atos"
    )

    private val phases = listOf(
        PhaseEntity(
            id = "adm_fase_1",
            disciplineId = "direito_administrativo",
            phaseNumber = 1,
            title = "Fase 1: Introdução",
            subtitle = "Princípios Básicos",
            focusDescription = "Legalidade, Impessoalidade, Moralidade",
            isUnlocked = true,
            bestScorePercent = 80,
            completed = true
        ),
        PhaseEntity(
            id = "adm_fase_2",
            disciplineId = "direito_administrativo",
            phaseNumber = 2,
            title = "Fase 2: Atos Administrativos",
            subtitle = "Requisitos e Atributos",
            focusDescription = "Competência, Finalidade, Forma",
            isUnlocked = true,
            bestScorePercent = 75,
            completed = true
        ),
        PhaseEntity(
            id = "adm_fase_3",
            disciplineId = "direito_administrativo",
            phaseNumber = 3,
            title = "Fase 3: Poderes e Deveres",
            subtitle = "Consolidação Tática",
            focusDescription = "Poder de Polícia e Hierárquico",
            isUnlocked = true,
            bestScorePercent = 65,
            completed = false
        ),
        PhaseEntity(
            id = "adm_fase_4",
            disciplineId = "direito_administrativo",
            phaseNumber = 4,
            title = "Fase 4: Responsabilidade Civil",
            subtitle = "Fase Avançada",
            focusDescription = "Teoria do Risco Administrativo",
            isUnlocked = false,
            bestScorePercent = 0,
            completed = false
        ),
        PhaseEntity(
            id = "adm_fase_5",
            disciplineId = "direito_administrativo",
            phaseNumber = 5,
            title = "Fase 5: Licitações e Contratos",
            subtitle = "Simulado de Elite",
            focusDescription = "Lei 14.133/2021 Avançada",
            isUnlocked = false,
            bestScorePercent = 0,
            completed = false
        )
    )

    @Test
    fun `calcula porcentagem de acertos por materia corretamente a partir de registros`() {
        val records = listOf(
            ProgressRecordEntity(
                disciplineId = "direito_administrativo",
                phaseId = "adm_fase_1",
                scorePercent = 80,
                correctCount = 8,
                totalCount = 10,
                durationSeconds = 300
            ),
            ProgressRecordEntity(
                disciplineId = "direito_administrativo",
                phaseId = "adm_fase_2",
                scorePercent = 70,
                correctCount = 7,
                totalCount = 10,
                durationSeconds = 350
            )
        )

        val aproveitamento = Regra70BusinessCalculator.calcularPorcentagemAcertosMateria(
            discipline = discipline,
            phases = phases,
            records = records
        )

        // 15 acertos em 20 questões = 75%
        assertEquals(20, aproveitamento.totalAnsweredQuestions)
        assertEquals(15, aproveitamento.totalCorrectAnswers)
        assertEquals(75, aproveitamento.taxaAcertoQuestoes)
        assertEquals(75, aproveitamento.aproveitamentoGeral)
        assertTrue("Aproveitamento de 75% deve cumprir a regra dos 70%", aproveitamento.atingeRegra70)
        assertEquals(StatusRegra70.APROVADO_70_MAIS, aproveitamento.statusRegra70)
    }

    @Test
    fun `pontuacao menor que 70 por cento mantem fases avancadas bloqueadas`() {
        val decision = Regra70BusinessCalculator.avaliarDesbloqueio(
            scorePercent = 65,
            currentPhaseNumber = 2,
            allPhases = phases,
            aproveitamentoMateria = null
        )

        assertFalse("Não deve aprovar fase com pontuação 65% (abaixo do corte de 70%)", decision.isApproved)
        assertEquals(null, decision.unlockedNextPhaseId)
        assertTrue("Não deve liberar fases avançadas se reprovado", decision.unlockedAdvancedPhaseIds.isEmpty())
        assertFalse(decision.fasesAvancadasLiberadas)
        assertTrue(decision.mensagemNotificacao.contains("70%"))
    }

    @Test
    fun `atingir 70 por cento na fase 3 desbloqueia fases avancadas`() {
        val decision = Regra70BusinessCalculator.avaliarDesbloqueio(
            scorePercent = 75,
            currentPhaseNumber = 3,
            allPhases = phases,
            aproveitamentoMateria = null
        )

        assertTrue("Deve aprovar com 75%", decision.isApproved)
        assertEquals("adm_fase_4", decision.unlockedNextPhaseId)
        assertTrue("Deve incluir Fase 4 e Fase 5 no desbloqueio", decision.unlockedAdvancedPhaseIds.contains("adm_fase_4"))
        assertTrue("Deve incluir Fase 5 no desbloqueio", decision.unlockedAdvancedPhaseIds.contains("adm_fase_5"))
        assertTrue(decision.fasesAvancadasLiberadas)
    }

    @Test
    fun `aproveitamento acumulado de 70 por cento ou mais libera fases avancadas`() {
        val records = listOf(
            ProgressRecordEntity(
                disciplineId = "direito_administrativo",
                phaseId = "adm_fase_1",
                scorePercent = 85,
                correctCount = 17,
                totalCount = 20,
                durationSeconds = 600
            )
        )

        val aproveitamento = Regra70BusinessCalculator.calcularPorcentagemAcertosMateria(
            discipline = discipline,
            phases = phases,
            records = records
        )

        val decision = Regra70BusinessCalculator.avaliarDesbloqueio(
            scorePercent = 70,
            currentPhaseNumber = 2,
            allPhases = phases,
            aproveitamentoMateria = aproveitamento
        )

        assertTrue(decision.isApproved)
        assertTrue("Com média >= 70%, deve destravar fases avançadas", decision.fasesAvancadasLiberadas)
        assertTrue(decision.unlockedAdvancedPhaseIds.isNotEmpty())
    }
}
