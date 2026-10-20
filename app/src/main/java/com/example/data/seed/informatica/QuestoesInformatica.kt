package com.example.data.seed.informatica

import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.Questao

object QuestoesInformatica {

    fun getPhases(): List<PhaseEntity> = listOf(
        PhaseEntity(
            id = "info_fase_1",
            disciplineId = "informatica",
            phaseNumber = 1,
            title = "Fase 01: Segurança da Informação, Backups e Redes Básicas",
            subtitle = "20 Questões • Padrão Policial Cebraspe",
            focusDescription = "Backups (Full/Inc/Diff), Malwares (Worm, Ransomware, Rootkit), Protocolos de E-mail, Criptografia e Nuvem",
            requiredScorePercent = 70,
            isUnlocked = true
        ),
        PhaseEntity(
            id = "info_fase_2",
            disciplineId = "informatica",
            phaseNumber = 2,
            title = "Fase 02: Defesa de Perímetro, Sistemas Operacionais e Protocolos",
            subtitle = "20 Questões • Desbloqueio com 70% de acerto",
            focusDescription = "DDoS, Tríade CID, VPN, IDS vs IPS, DHCP, Comandos Linux e Atalhos Windows",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
        PhaseEntity(
            id = "info_fase_3",
            disciplineId = "informatica",
            phaseNumber = 3,
            title = "Fase 03: Suíte de Escritório, Armazenamento e Bancos de Dados",
            subtitle = "20 Questões • Desbloqueio com 70% de acerto",
            focusDescription = "Excel, Word, NTFS vs FAT32, Topologias de Rede, Portas TCP/IP e Conceitos de Banco Relacional",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
        PhaseEntity(
            id = "info_fase_4",
            disciplineId = "informatica",
            phaseNumber = 4,
            title = "Fase 04: Criptografia Avançada, Exploração Web e Análise de Dados",
            subtitle = "20 Questões • Desbloqueio com 70% de acerto",
            focusDescription = "BitLocker, WPA3, Spear Phishing, Hash SHA-256, SQL Injection, Data Warehouse e Deep/Dark Web",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
        PhaseEntity(
            id = "info_fase_5",
            disciplineId = "informatica",
            phaseNumber = 5,
            title = "Fase 05: Computação Forense, Nuvem Moderna e Redes de Nova Geração",
            subtitle = "20 Questões • Desbloqueio com 70% de acerto",
            focusDescription = "Cadeia de Custódia (Pacote Anticrime), NoSQL (MongoDB), NGFW, Serverless, SSD NVMe e PROCX",
            requiredScorePercent = 70,
            isUnlocked = false
        )
    )

    fun getQuestions(): List<Questao> {
        val list = mutableListOf<Questao>()
        list.addAll(QuestoesInformaticaFase1.getQuestions())
        list.addAll(QuestoesInformaticaFase2.getQuestions())
        list.addAll(QuestoesInformaticaFase3.getQuestions())
        list.addAll(QuestoesInformaticaFase4.getQuestions())
        list.addAll(QuestoesInformaticaFase5.getQuestions())
        return list
    }
}
