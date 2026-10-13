package com.example.data.seed

import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.Questao
import com.example.data.seed.portugues.QuestoesPortugues

/**
 * Ponto de acesso compatível para as questões de Língua Portuguesa.
 * As questões estão organizadas na pasta/pacote [com.example.data.seed.portugues.QuestoesPortugues].
 */
object PortugueseQuestionsSeed {
    fun getPhases(): List<PhaseEntity> = QuestoesPortugues.getPhases()
    fun getQuestions(): List<Questao> = QuestoesPortugues.getQuestions()
}
