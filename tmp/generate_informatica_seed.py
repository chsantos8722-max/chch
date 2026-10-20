import json
import os

os.makedirs('app/src/main/java/com/example/data/seed/informatica', exist_ok=True)

def escape_kt(text):
    if not text:
        return ""
    # Replace backslash first, then quotes, then dollar sign
    s = text.replace('\\', '\\\\')
    s = s.replace('"', '\\"')
    s = s.replace('$', '\\$')
    return s

phases_info = [
    (1, 'info_fase_1', 'Fase 01: Segurança da Informação, Backups e Redes Básicas', '20 Questões • Padrão Policial Cebraspe', 'Backups (Full/Inc/Diff), Malwares (Worm, Ransomware, Rootkit), Protocolos de E-mail, Criptografia e Nuvem', True, 'public/assets/aistudio/gemini-code-1792512681206_a7022792.json'),
    (2, 'info_fase_2', 'Fase 02: Defesa de Perímetro, Sistemas Operacionais e Protocolos', '20 Questões • Desbloqueio com 70% de acerto', 'DDoS, Tríade CID, VPN, IDS vs IPS, DHCP, Comandos Linux e Atalhos Windows', False, 'public/assets/aistudio/gemini-code-1792512953132_108a013d.json'),
    (3, 'info_fase_3', 'Fase 03: Suíte de Escritório, Armazenamento e Bancos de Dados', '20 Questões • Desbloqueio com 70% de acerto', 'Excel, Word, NTFS vs FAT32, Topologias de Rede, Portas TCP/IP e Conceitos de Banco Relacional', False, 'public/assets/aistudio/gemini-code-1792513153445_3d00a0b5.json'),
    (4, 'info_fase_4', 'Fase 04: Criptografia Avançada, Exploração Web e Análise de Dados', '20 Questões • Desbloqueio com 70% de acerto', 'BitLocker, WPA3, Spear Phishing, Hash SHA-256, SQL Injection, Data Warehouse e Deep/Dark Web', False, 'public/assets/aistudio/gemini-code-1792513583786_f4e018cc.json'),
    (5, 'info_fase_5', 'Fase 05: Computação Forense, Nuvem Moderna e Redes de Nova Geração', '20 Questões • Desbloqueio com 70% de acerto', 'Cadeia de Custódia (Pacote Anticrime), NoSQL (MongoDB), NGFW, Serverless, SSD NVMe e PROCX', False, 'public/assets/aistudio/gemini-code-1792513695930_227348b2.json')
]

for phase_num, phase_id, title, subtitle, focus, unlocked, json_path in phases_info:
    with open(json_path, 'r', encoding='utf-8') as fp:
        questions = json.load(fp)
    
    kt_code = f"""package com.example.data.seed.informatica

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesInformaticaFase{phase_num} {{
    fun getQuestions(): List<Questao> = listOf(
"""
    q_blocks = []
    for q in questions:
        q_id = f"info_q{q['id']}"
        enunciado = escape_kt(q['enunciado'])
        correct_letter = q['resposta_correta'].upper()
        legal_basis = escape_kt(q['fundamentacao_correta'])
        legal_art = escape_kt(f"Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão {q['id']})")
        
        alt_lines = []
        for let in ['a', 'b', 'c', 'd', 'e']:
            if let in q['alternativas']:
                alt_text = escape_kt(q['alternativas'][let])
                alt_lines.append(f'                Alternative("{let.upper()}", "{alt_text}")')
        alts_str = ",\n".join(alt_lines)
        
        wrong_lines = []
        for k, v in q['fundamentacao_erradas'].items():
            k_esc = escape_kt(k.upper() if len(k) == 1 else k)
            v_esc = escape_kt(v)
            wrong_lines.append(f'                "{k_esc}" to "{v_esc}"')
        wrongs_str = ",\n".join(wrong_lines)
        
        q_block = f"""        Questao(
            questionId = "{q_id}",
            phaseId = "{phase_id}",
            disciplineId = "informatica",
            statement = "{enunciado}",
            alternatives = listOf(
{alts_str}
            ),
            correctLetter = "{correct_letter}",
            legalBasis = "{legal_basis}",
            legalArticleOrPrecedent = "{legal_art}",
            wrongAlternativesReasons = mapOf(
{wrongs_str}
            )
        )"""
        q_blocks.append(q_block)
    
    kt_code += ",\n".join(q_blocks) + "\n    )\n}\n"
    
    file_path = f"app/src/main/java/com/example/data/seed/informatica/QuestoesInformaticaFase{phase_num}.kt"
    with open(file_path, "w", encoding="utf-8") as out_fp:
        out_fp.write(kt_code)
    print(f"Wrote {file_path} with {len(questions)} questions.")

# Now write QuestoesInformatica.kt
questoes_main = """package com.example.data.seed.informatica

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
"""

with open("app/src/main/java/com/example/data/seed/informatica/QuestoesInformatica.kt", "w", encoding="utf-8") as fp:
    fp.write(questoes_main)
print("Wrote QuestoesInformatica.kt")

# Write InformaticaQuestionsSeed.kt
seed_main = """package com.example.data.seed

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
"""

with open("app/src/main/java/com/example/data/seed/InformaticaQuestionsSeed.kt", "w", encoding="utf-8") as fp:
    fp.write(seed_main)
print("Wrote InformaticaQuestionsSeed.kt")
