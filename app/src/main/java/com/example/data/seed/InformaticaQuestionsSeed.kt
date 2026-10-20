package com.example.data.seed

import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.Questao
import com.example.data.seed.informatica.QuestoesInformatica

/**
 * Ponto de acesso unificado para as questões e fases de Informática (100 questões, 5 fases táticas).
 * As questões estão organizadas no pacote [com.example.data.seed.informatica].
 */
object InformaticaQuestionsSeed {
    fun getPhases(): List<PhaseEntity> = QuestoesInformatica.getPhases()
    fun getQuestions(): List<Questao> = QuestoesInformatica.getQuestions()
}
