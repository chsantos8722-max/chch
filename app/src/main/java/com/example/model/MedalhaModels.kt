package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight

/**
 * Categorias militares e operacionais para organização do Quadro de Medalhas.
 */
enum class CategoriaMedalha(
    val titulo: String,
    val descricaoCurta: String,
    val emoji: String
) {
    TODAS("Todas", "Todas as condecorações", "🌟"),
    ASSIDUIDADE("Assiduidade", "Presença e dedicação aos estudos", "📅"),
    OFENSIVA("Dias Seguidos", "Sequência ininterrupta de dias", "🔥"),
    PRECISAO("Tiro Certeiro", "Acertos consecutivos sem errar", "🎯"),
    DOMINIO("Domínio Edital", "Fases dominadas com ≥ 70%", "🏆"),
    SUPERACAO("Resiliência", "Questões superadas do Caderno", "🛡️"),
    OPERACIONAL("Foco & Simulados", "Pomodoro e Simulados com tempo", "⏱️")
}

/**
 * Grau de prestígio e distinção da condecoração militar.
 */
enum class GrauMedalha(
    val rotulo: String,
    val medalhaCor: Color,
    val containerCor: Color,
    val bordaCor: Color,
    val icone: String
) {
    BRONZE(
        rotulo = "Bronze",
        medalhaCor = Color(0xFFCD7F32),
        containerCor = Color(0x28CD7F32),
        bordaCor = Color(0x80CD7F32),
        icone = "🥉"
    ),
    PRATA(
        rotulo = "Prata",
        medalhaCor = Color(0xFFE2E8F0),
        containerCor = Color(0x28CBD5E1),
        bordaCor = Color(0x99CBD5E1),
        icone = "🥈"
    ),
    OURO(
        rotulo = "Ouro",
        medalhaCor = Color(0xFFFFD700),
        containerCor = Color(0x30FFD700),
        bordaCor = Color(0xCCFFD700),
        icone = "🥇"
    ),
    DIAMANTE(
        rotulo = "Diamante",
        medalhaCor = Color(0xFF38BDF8),
        containerCor = Color(0x3038BDF8),
        bordaCor = Color(0xCC38BDF8),
        icone = "💎"
    ),
    HONRA(
        rotulo = "Honra ao Mérito",
        medalhaCor = Color(0xFFA855F7),
        containerCor = Color(0x30A855F7),
        bordaCor = Color(0xCCA855F7),
        icone = "🎖️"
    )
}

/**
 * Representação completa de uma Medalha Militar / Policial no aplicativo.
 */
data class Medalha(
    val id: String,
    val titulo: String,
    val subtitulo: String,
    val descricao: String,
    val citacaoMilitar: String,
    val categoria: CategoriaMedalha,
    val grau: GrauMedalha,
    val emoji: String,
    val progressoAtual: Int,
    val meta: Int,
    val unidade: String,
    val xpRecompensa: Int,
    val isConquistada: Boolean = progressoAtual >= meta,
    val dataConquista: String? = null
) {
    val progressoFraction: Float
        get() = if (meta <= 0) 1f else (progressoAtual.toFloat() / meta.toFloat()).coerceIn(0f, 1f)

    val progressoPercent: Int
        get() = (progressoFraction * 100).toInt()

    val restanteParaConquistar: Int
        get() = (meta - progressoAtual).coerceAtLeast(0)
}

/**
 * Estatísticas operacionais agregadas para alimentar o cálculo das medalhas.
 */
data class MedalhaStats(
    val totalAssiduidadeDays: Int = 0,
    val consecutiveDays: Int = 0,
    val maxConsecutiveCorrectAnswers: Int = 0,
    val currentConsecutiveCorrectAnswers: Int = 0,
    val masteredPhasesCount: Int = 0,
    val completedDisciplinesCount: Int = 0,
    val mistakesResolvedCount: Int = 0,
    val pomodoroBlocksCompleted: Int = 0,
    val simuladosCompleted: Int = 0
)

/**
 * Calculador oficial das medalhas táticas e militares de acordo com o desempenho do soldado.
 */
object MedalhasCalculator {

    fun buildMedalhas(stats: MedalhaStats): List<Medalha> {
        val list = mutableListOf<Medalha>()

        // ==========================================
        // 1. ASSIDUIDADE (Total de dias estudados)
        // ==========================================
        list.add(
            Medalha(
                id = "assiduidade_1",
                titulo = "Batismo de Presença",
                subtitulo = "1º dia de estudo registrado",
                descricao = "Marcou presença oficial no centro de instrução de candidatos policiais.",
                citacaoMilitar = "\"A jornada do oficial começa com a primeira alvorada comparecida.\"",
                categoria = CategoriaMedalha.ASSIDUIDADE,
                grau = GrauMedalha.BRONZE,
                emoji = "🔰",
                progressoAtual = stats.totalAssiduidadeDays,
                meta = 1,
                unidade = "dia(s)",
                xpRecompensa = 50
            )
        )
        list.add(
            Medalha(
                id = "assiduidade_3",
                titulo = "Cruz da Perseverança",
                subtitulo = "3 dias de dedicação acumulados",
                descricao = "Demonstrou firmeza de propósito ao acumular 3 dias de preparação policial.",
                citacaoMilitar = "\"O cansaço recua diante de um combatente perseverante.\"",
                categoria = CategoriaMedalha.ASSIDUIDADE,
                grau = GrauMedalha.BRONZE,
                emoji = "🎖️",
                progressoAtual = stats.totalAssiduidadeDays,
                meta = 3,
                unidade = "dias",
                xpRecompensa = 100
            )
        )
        list.add(
            Medalha(
                id = "assiduidade_7",
                titulo = "Ordem da Constância",
                subtitulo = "7 dias de dedicação acumulados",
                descricao = "Completou uma semana inteira de estudo. A rotina militar agora faz parte de você.",
                citacaoMilitar = "\"Constância é a arte de transformar pequenos esforços em grandes vitórias.\"",
                categoria = CategoriaMedalha.ASSIDUIDADE,
                grau = GrauMedalha.PRATA,
                emoji = "🛡️",
                progressoAtual = stats.totalAssiduidadeDays,
                meta = 7,
                unidade = "dias",
                xpRecompensa = 200
            )
        )
        list.add(
            Medalha(
                id = "assiduidade_15",
                titulo = "Medalha Tiradentes",
                subtitulo = "15 dias dedicados ao certame",
                descricao = "Homenagem ao patrono das polícias. Metade de um mês em marcha constante.",
                citacaoMilitar = "\"Se dez vidas eu tivesse, dez vidas daria pelo dever cumprido.\"",
                categoria = CategoriaMedalha.ASSIDUIDADE,
                grau = GrauMedalha.OURO,
                emoji = "⭐",
                progressoAtual = stats.totalAssiduidadeDays,
                meta = 15,
                unidade = "dias",
                xpRecompensa = 450
            )
        )
        list.add(
            Medalha(
                id = "assiduidade_30",
                titulo = "Grande Colar da Disciplina",
                subtitulo = "30 dias de estudos concluídos",
                descricao = "Consagrado pela lealdade absoluta ao edital. Um mês completo de dedicação militar.",
                citacaoMilitar = "\"A disciplina é a alma do exército e a chave inabalável da aprovação.\"",
                categoria = CategoriaMedalha.ASSIDUIDADE,
                grau = GrauMedalha.DIAMANTE,
                emoji = "👑",
                progressoAtual = stats.totalAssiduidadeDays,
                meta = 30,
                unidade = "dias",
                xpRecompensa = 1000
            )
        )

        // ==========================================
        // 2. OFENSIVA (Dias Consecutivos Seguidos)
        // ==========================================
        list.add(
            Medalha(
                id = "ofensiva_2",
                titulo = "Primeira Centelha",
                subtitulo = "2 dias seguidos de estudo",
                descricao = "Acendeu a chama da ofensiva diária retornando no dia seguinte sem falhar.",
                citacaoMilitar = "\"A primeira vitória é vencer a inércia do segundo dia.\"",
                categoria = CategoriaMedalha.OFENSIVA,
                grau = GrauMedalha.BRONZE,
                emoji = "🔥",
                progressoAtual = stats.consecutiveDays,
                meta = 2,
                unidade = "dias seguidos",
                xpRecompensa = 75
            )
        )
        list.add(
            Medalha(
                id = "ofensiva_3",
                titulo = "Ritmo de Marcha",
                subtitulo = "3 dias seguidos ininterruptos",
                descricao = "Manteve cadência firme de estudo diário consecutivo sem deixar o ritmo cair.",
                citacaoMilitar = "\"Quem mantém a cadência chega onde a maioria desistiu.\"",
                categoria = CategoriaMedalha.OFENSIVA,
                grau = GrauMedalha.BRONZE,
                emoji = "⚡",
                progressoAtual = stats.consecutiveDays,
                meta = 3,
                unidade = "dias seguidos",
                xpRecompensa = 150
            )
        )
        list.add(
            Medalha(
                id = "ofensiva_5",
                titulo = "Fogo Contínuo",
                subtitulo = "5 dias seguidos sem trégua",
                descricao = "Pressão ininterrupta sobre os conteúdos programáticos do concurso público.",
                citacaoMilitar = "\"Fogo coordenado e sustentado quebra qualquer defesa adversária.\"",
                categoria = CategoriaMedalha.OFENSIVA,
                grau = GrauMedalha.PRATA,
                emoji = "💥",
                progressoAtual = stats.consecutiveDays,
                meta = 5,
                unidade = "dias seguidos",
                xpRecompensa = 300
            )
        )
        list.add(
            Medalha(
                id = "ofensiva_7",
                titulo = "Semana Invicta",
                subtitulo = "7 dias consecutivos de ofensiva",
                descricao = "Sete dias seguidos de dedicação tática. Uma semana inteira sem retroceder.",
                citacaoMilitar = "\"Sete dias invicto no terreno da mente e do estudo de elite.\"",
                categoria = CategoriaMedalha.OFENSIVA,
                grau = GrauMedalha.OURO,
                emoji = "🏆",
                progressoAtual = stats.consecutiveDays,
                meta = 7,
                unidade = "dias seguidos",
                xpRecompensa = 600
            )
        )
        list.add(
            Medalha(
                id = "ofensiva_14",
                titulo = "Lenda Operacional",
                subtitulo = "14 dias consecutivos de ofensiva",
                descricao = "Duas semanas consecutivas em prontidão diária. Padrão de soldado de operações especiais.",
                citacaoMilitar = "\"A excelência não é um ato isolado, mas um hábito diário forjado no aço.\"",
                categoria = CategoriaMedalha.OFENSIVA,
                grau = GrauMedalha.DIAMANTE,
                emoji = "⚜️",
                progressoAtual = stats.consecutiveDays,
                meta = 14,
                unidade = "dias seguidos",
                xpRecompensa = 1200
            )
        )

        // ==========================================
        // 3. TIRO CERTEIRO (Acertos Consecutivos)
        // ==========================================
        list.add(
            Medalha(
                id = "precisao_3",
                titulo = "Agrupamento Certeiro",
                subtitulo = "3 acertos seguidos sem errar",
                descricao = "Demonstrou foco e boa técnica no agrupamento inicial de respostas corretas.",
                citacaoMilitar = "\"Mire na perfeição e acerte com consistência.\"",
                categoria = CategoriaMedalha.PRECISAO,
                grau = GrauMedalha.BRONZE,
                emoji = "🎯",
                progressoAtual = stats.maxConsecutiveCorrectAnswers,
                meta = 3,
                unidade = "acertos seguidos",
                xpRecompensa = 80
            )
        )
        list.add(
            Medalha(
                id = "precisao_5",
                titulo = "Atirador Especial (Marksman)",
                subtitulo = "5 acertos seguidos sem errar",
                descricao = "Raciocínio ágil e alta precisão. 5 questões consecutivas liquidadas sem falhas.",
                citacaoMilitar = "\"Calma na respiração, firmeza no clique e vitória no alvo.\"",
                categoria = CategoriaMedalha.PRECISAO,
                grau = GrauMedalha.PRATA,
                emoji = "🦅",
                progressoAtual = stats.maxConsecutiveCorrectAnswers,
                meta = 5,
                unidade = "acertos seguidos",
                xpRecompensa = 180
            )
        )
        list.add(
            Medalha(
                id = "precisao_10",
                titulo = "Sniper Policial",
                subtitulo = "10 acertos seguidos sem errar",
                descricao = "Precisão cirúrgica de atirador de elite. 10 acertos consecutivos sem nenhum deslize.",
                citacaoMilitar = "\"Um tiro, um acerto. Foco inabalável diante de qualquer armadilha da banca.\"",
                categoria = CategoriaMedalha.PRECISAO,
                grau = GrauMedalha.OURO,
                emoji = "🏹",
                progressoAtual = stats.maxConsecutiveCorrectAnswers,
                meta = 10,
                unidade = "acertos seguidos",
                xpRecompensa = 400
            )
        )
        list.add(
            Medalha(
                id = "precisao_15",
                titulo = "Olho de Falcão Tático",
                subtitulo = "15 acertos seguidos sem errar",
                descricao = "Visão panorâmica e capacidade analítica extrema. 15 acertos seguidos.",
                citacaoMilitar = "\"Nenhuma pegadinha passa despercebida ao olhar do falcão policial.\"",
                categoria = CategoriaMedalha.PRECISAO,
                grau = GrauMedalha.DIAMANTE,
                emoji = "👁️",
                progressoAtual = stats.maxConsecutiveCorrectAnswers,
                meta = 15,
                unidade = "acertos seguidos",
                xpRecompensa = 800
            )
        )
        list.add(
            Medalha(
                id = "precisao_20",
                titulo = "Gabarito Supremo",
                subtitulo = "20 acertos seguidos sem falhar",
                descricao = "Sequência épica de 20 questões corretas consecutivas. Padrão 1º colocado geral.",
                citacaoMilitar = "\"A perfeição técnica sob pressão é o selo dos mestres do concurso público.\"",
                categoria = CategoriaMedalha.PRECISAO,
                grau = GrauMedalha.HONRA,
                emoji = "💠",
                progressoAtual = stats.maxConsecutiveCorrectAnswers,
                meta = 20,
                unidade = "acertos seguidos",
                xpRecompensa = 1500
            )
        )

        // ==========================================
        // 4. DOMINAÇÃO DO EDITAL (Regra dos 70%)
        // ==========================================
        list.add(
            Medalha(
                id = "dominio_1",
                titulo = "Primeira Posição Tomada",
                subtitulo = "1 fase dominada com ≥ 70%",
                descricao = "Rompeu a linha de corte e conquistou a aprovação oficial em 1 fase de estudos.",
                citacaoMilitar = "\"A primeira trincheira inimiga foi conquistada pelo seu esforço.\"",
                categoria = CategoriaMedalha.DOMINIO,
                grau = GrauMedalha.BRONZE,
                emoji = "🚩",
                progressoAtual = stats.masteredPhasesCount,
                meta = 1,
                unidade = "fase",
                xpRecompensa = 100
            )
        )
        list.add(
            Medalha(
                id = "dominio_5",
                titulo = "Conquistador de Setores",
                subtitulo = "5 fases dominadas com ≥ 70%",
                descricao = "Estabeleceu controle tático com aproveitamento de aprovação em 5 fases distintas.",
                citacaoMilitar = "\"Ocupação metódica e consolidação de território com padrão 70%.\"",
                categoria = CategoriaMedalha.DOMINIO,
                grau = GrauMedalha.PRATA,
                emoji = "🎖️",
                progressoAtual = stats.masteredPhasesCount,
                meta = 5,
                unidade = "fases",
                xpRecompensa = 300
            )
        )
        list.add(
            Medalha(
                id = "dominio_10",
                titulo = "Especialista em Doutrina",
                subtitulo = "10 fases dominadas com ≥ 70%",
                descricao = "Domínio expressivo do edital com 10 fases superadas na pontuação de aprovação.",
                citacaoMilitar = "\"A doutrina e a lei obedecem a quem as estuda com dedicação profunda.\"",
                categoria = CategoriaMedalha.DOMINIO,
                grau = GrauMedalha.OURO,
                emoji = "📜",
                progressoAtual = stats.masteredPhasesCount,
                meta = 10,
                unidade = "fases",
                xpRecompensa = 650
            )
        )
        list.add(
            Medalha(
                id = "dominio_disciplina",
                titulo = "Soberania da Disciplina",
                subtitulo = "1 disciplina 100% concluída",
                descricao = "Esgotou todas as fases de uma matéria inteira com nota de aprovação e maestria.",
                citacaoMilitar = "\"Setor completamente pacificado e liberado para a posse do cargo.\"",
                categoria = CategoriaMedalha.DOMINIO,
                grau = GrauMedalha.OURO,
                emoji = "🌟",
                progressoAtual = stats.completedDisciplinesCount,
                meta = 1,
                unidade = "disciplina",
                xpRecompensa = 750
            )
        )
        list.add(
            Medalha(
                id = "dominio_geral",
                titulo = "Gabaritador Geral do Edital",
                subtitulo = "5 disciplinas dominadas com êxito",
                descricao = "Completou o edital em múltiplas frentes doutrinárias com aproveitamento exemplar.",
                citacaoMilitar = "\"Nome publicado no Diário Oficial. Missão cumprida com honras militares!\"",
                categoria = CategoriaMedalha.DOMINIO,
                grau = GrauMedalha.HONRA,
                emoji = "🏅",
                progressoAtual = stats.completedDisciplinesCount,
                meta = 5,
                unidade = "disciplinas",
                xpRecompensa = 2000
            )
        )

        // ==========================================
        // 5. RESILIÊNCIA TÁTICA (Caderno de Erros)
        // ==========================================
        list.add(
            Medalha(
                id = "superacao_1",
                titulo = "Reconhecimento da Falha",
                subtitulo = "1 erro revisado e superado",
                descricao = "Encarou a questão que errou, analisou a fundamentação e superou a pegadinha.",
                citacaoMilitar = "\"O soldado humilde que aprende com o erro nunca será derrotado.\"",
                categoria = CategoriaMedalha.SUPERACAO,
                grau = GrauMedalha.BRONZE,
                emoji = "🛡️",
                progressoAtual = stats.mistakesResolvedCount,
                meta = 1,
                unidade = "erro superado",
                xpRecompensa = 60
            )
        )
        list.add(
            Medalha(
                id = "superacao_5",
                titulo = "Redenção Tática",
                subtitulo = "5 erros eliminados no Caderno",
                descricao = "Transformou cinco fragilidades em certezas absolutas no Caderno de Erros.",
                citacaoMilitar = "\"A vitória nasce no terreno onde antes houve o tropeço corrigido.\"",
                categoria = CategoriaMedalha.SUPERACAO,
                grau = GrauMedalha.PRATA,
                emoji = "⚔️",
                progressoAtual = stats.mistakesResolvedCount,
                meta = 5,
                unidade = "erros superados",
                xpRecompensa = 250
            )
        )
        list.add(
            Medalha(
                id = "superacao_10",
                titulo = "Couraça Blindada",
                subtitulo = "10 erros superados com perfeição",
                descricao = "Superou 10 questões difíceis. Sua couraça teórica contra as bancas está inexpugnável.",
                citacaoMilitar = "\"Forjado sob as intempéries das questões mais difíceis da banca examinadora.\"",
                categoria = CategoriaMedalha.SUPERACAO,
                grau = GrauMedalha.OURO,
                emoji = "🛡️",
                progressoAtual = stats.mistakesResolvedCount,
                meta = 10,
                unidade = "erros superados",
                xpRecompensa = 600
            )
        )

        // ==========================================
        // 6. FOCO & SIMULADOS (Pomodoro & Simulado Sob Pressão)
        // ==========================================
        list.add(
            Medalha(
                id = "foco_1",
                titulo = "Operação Foco Total",
                subtitulo = "1 bloco Pomodoro de 25 min concluído",
                descricao = "Manteve concentração absoluta sem distrações durante um bloco tático Pomodoro.",
                citacaoMilitar = "\"Na operação, um segundo de distração custa a missão. Foco total!\"",
                categoria = CategoriaMedalha.OPERACIONAL,
                grau = GrauMedalha.BRONZE,
                emoji = "⏱️",
                progressoAtual = stats.pomodoroBlocksCompleted,
                meta = 1,
                unidade = "bloco Pomodoro",
                xpRecompensa = 75
            )
        )
        list.add(
            Medalha(
                id = "foco_4",
                titulo = "Blindagem Mental",
                subtitulo = "4 blocos Pomodoro finalizados (100 min)",
                descricao = "Resistência cognitiva comprovada em 4 blocos de estudo focado e cronometrado.",
                citacaoMilitar = "\"Mente serena, relógio dominado e rendimento operacional máximo.\"",
                categoria = CategoriaMedalha.OPERACIONAL,
                grau = GrauMedalha.PRATA,
                emoji = "🧠",
                progressoAtual = stats.pomodoroBlocksCompleted,
                meta = 4,
                unidade = "blocos Pomodoro",
                xpRecompensa = 250
            )
        )
        list.add(
            Medalha(
                id = "simulado_1",
                titulo = "Batismo de Fogo Sob Pressão",
                subtitulo = "1 Simulado com tempo limite finalizado",
                descricao = "Enfrentou a contagem regressiva e submeteu o Simulado completo contra o relógio.",
                citacaoMilitar = "\"Treinamento difícil, combate fácil. Você provou seu valor sob pressão real!\"",
                categoria = CategoriaMedalha.OPERACIONAL,
                grau = GrauMedalha.OURO,
                emoji = "🚨",
                progressoAtual = stats.simuladosCompleted,
                meta = 1,
                unidade = "simulado",
                xpRecompensa = 400
            )
        )

        return list
    }
}
