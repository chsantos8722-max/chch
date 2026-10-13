package com.example.data.seed.penal

import com.example.data.db.entity.PhaseEntity

object PenalFases {
    fun getPhases(): List<PhaseEntity> = listOf(
        PhaseEntity(
            id = "penal_fase_1",
            disciplineId = "direito_penal",
            phaseNumber = 1,
            title = "Fase 01: Fontes do Direito Penal e Princípio da Legalidade",
            subtitle = "20 Questões • Padrão Futuro Policial",
            focusDescription = "Fontes imediatas/mediatas, reserva legal, anterioridade, normas em branco e analogia.",
            requiredScorePercent = 70,
            isUnlocked = true
        ),
        PhaseEntity(
            id = "penal_fase_2",
            disciplineId = "direito_penal",
            phaseNumber = 2,
            title = "Fase 02: Lei Penal no Tempo, Espaço e Princípios Garantistas",
            subtitle = "20 Questões • Padrão Futuro Policial",
            focusDescription = "Retroatividade benéfica, abolitio criminis, leis temporárias, individualização e intranscendência.",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
        PhaseEntity(
            id = "penal_fase_3",
            disciplineId = "direito_penal",
            phaseNumber = 3,
            title = "Fase 03: Princípios Constitucionais, Penas e Individualização",
            subtitle = "20 Questões • Padrão Futuro Policial",
            focusDescription = "Presunção de inocência, alteridade, adequação social, fragmentariedade, non bis in idem e Súmulas STF/STJ.",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
        PhaseEntity(
            id = "penal_fase_4",
            disciplineId = "direito_penal",
            phaseNumber = 4,
            title = "Fase 04: Bateria Cebraspe I - Insignificância e Intervenção Mínima",
            subtitle = "20 Questões • Banca Cebraspe Policial",
            focusDescription = "Vetores MARI do STF, intervenção mínima, crimes contra a administração e Súmula 599 STJ.",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
        PhaseEntity(
            id = "penal_fase_5",
            disciplineId = "direito_penal",
            phaseNumber = 5,
            title = "Fase 05: Bateria Cebraspe II - Tipicidade, Lesividade e Súmulas",
            subtitle = "20 Questões • Banca Cebraspe Policial",
            focusDescription = "Bagatela imprópria, alteridade, lesividade, Súmula 502 STJ (pirataria) e legalidade formal.",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
    )
}
