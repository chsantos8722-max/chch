package com.example.data.seed.penal

import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.Questao

object QuestoesPenal {
    fun getPhases(): List<PhaseEntity> = PenalFases.getPhases()

    fun getQuestions(): List<Questao> = buildList {
        addAll(QuestoesPenalFase1.getQuestions())
        addAll(QuestoesPenalFase2.getQuestions())
        addAll(QuestoesPenalFase3.getQuestions())
        addAll(QuestoesPenalFase4.getQuestions())
        addAll(QuestoesPenalFase5.getQuestions())
    }
}
