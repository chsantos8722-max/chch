package com.example.data.seed

import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.Questao
import com.example.data.seed.penal.QuestoesPenal

/**
 * Ponto de acesso para as questões e fases de Direito Penal.
 * As questões estão organizadas no pacote [com.example.data.seed.penal].
 */
object PenalQuestionsSeed {
    fun getPhases(): List<PhaseEntity> = QuestoesPenal.getPhases()
    fun getQuestions(): List<Questao> = QuestoesPenal.getQuestions()
}
