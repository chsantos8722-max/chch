package com.example.model

import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.ProgressRecordEntity

/**
 * Categorias de honra do Quadro de Medalhas Policial e Militar.
 */
enum class CategoriaMedalha(
    val titulo: String,
    val iconeEmoji: String,
    val corDestaqueHex: Long,
    val descricaoCategoria: String
) {
    ASSIDUIDADE(
        titulo = "Assiduidade Tática",
        iconeEmoji = "🔥",
        corDestaqueHex = 0xFFF97316,
        descricaoCategoria = "Recompensa a constância diária ininterrupta na rotina de estudos do concurso."
    ),
    TIRO_CERTEIRO(
        titulo = "Tiro Certeiro (Sniper)",
        iconeEmoji = "🎯",
        corDestaqueHex = 0xFFEF4444,
        descricaoCategoria = "Premia sequências contínuas de acertos de questões sem cometer erros."
    ),
    DOMINACAO_CONTEUDO(
        titulo = "Domínio do Edital",
        iconeEmoji = "🏛️",
        corDestaqueHex = 0xFF3B82F6,
        descricaoCategoria = "Consagração do aproveitamento superior (≥ 70%) em matérias e fases do edital."
    ),
    VOLUME_OPERACIONAL(
        titulo = "Volume em Combate",
        iconeEmoji = "⚔️",
        corDestaqueHex = 0xFFEAB308,
        descricaoCategoria = "Mede a dedicação e o quantitativo total de questões resolvidas e simuladas."
    ),
    EXCELENCIA_TATICA(
        titulo = "Honra & Perfeição",
        iconeEmoji = "👑",
        corDestaqueHex = 0xFFA855F7,
        descricaoCategoria = "Feitos de altíssimo calibre: gabaritar 100% de uma fase, velocidade e superação de erros."
    )
}

/**
 * Graus militares e honrarias de medalha.
 */
enum class GrauMedalha(
    val rotulo: String,
    val corFitaHex: Long,
    val corMetalHex: Long,
    val estrelasGrau: Int
) {
    BRONZE(
        rotulo = "Grau Bronze",
        corFitaHex = 0xFFCD7F32,
        corMetalHex = 0xFFCD7F32,
        estrelasGrau = 1
    ),
    PRATA(
        rotulo = "Grau Prata",
        corFitaHex = 0xFF94A3B8,
        corMetalHex = 0xFFCBD5E1,
        estrelasGrau = 2
    ),
    OURO(
        rotulo = "Grau Ouro",
        corFitaHex = 0xFFEAB308,
        corMetalHex = 0xFFFFD700,
        estrelasGrau = 3
    ),
    DIAMANTE(
        rotulo = "Grau Diamante",
        corFitaHex = 0xFF0284C7,
        corMetalHex = 0xFF38BDF8,
        estrelasGrau = 4
    ),
    LAUREA_MAXIMA(
        rotulo = "Láurea Suprema",
        corFitaHex = 0xFFE11D48,
        corMetalHex = 0xFFF43F5E,
        estrelasGrau = 5
    )
}

/**
 * Modelo individual de cada condecoração do Quadro de Medalhas.
 */
data class MedalhaMerito(
    val id: String,
    val nome: String,
    val subtitulo: String,
    val categoria: CategoriaMedalha,
    val grau: GrauMedalha,
    val iconeSimbolo: String,
    val criterioDescricao: String,
    val metaNecessaria: Int,
    val progressoAtual: Int,
    val unidadeMedida: String,
    val isConquistada: Boolean,
    val percentualProgresso: Int,
    val decretoConcessao: String,
    val orientacaoTatica: String
)

/**
 * Sumário consolidado de medalhas do combatente.
 */
data class QuadroMedalhasEstatisticas(
    val totalMedalhas: Int,
    val totalConquistadas: Int,
    val totalEmProgresso: Int,
    val percentualConclusao: Int,
    val medalhas: List<MedalhaMerito>,
    val streakDiasAtual: Int,
    val maxStreakAcertosSeguidos: Int,
    val totalQuestoesResolvidas: Int,
    val totalAcertos: Int,
    val fasesGabaritadas100: Int,
    val materiasDominadas70: Int,
    val fasesVencidasCount: Int
)

/**
 * Calculador reativo das Medalhas de Mérito com base no estado real de progresso do aluno.
 */
object MedalhaProgressoCalculator {

    fun calcular(
        consecutiveDaysStreak: Int,
        maxConsecutiveCorrectAnswers: Int,
        totalQuestionsAnswered: Int,
        totalCorrectAnswers: Int,
        allPhases: List<PhaseEntity>,
        disciplines: List<DisciplineEntity>,
        progressRecords: List<ProgressRecordEntity>,
        regra70Stats: Regra70DominioStats
    ): QuadroMedalhasEstatisticas {

        val fasesVencidasCount = allPhases.count { it.completed || it.bestScorePercent >= 70 }
        val fases100Percent = allPhases.count { it.bestScorePercent == 100 } +
                progressRecords.count { it.scorePercent == 100 }
        val materias70Count = regra70Stats.disciplinesMasteredCount

        // 1. Assiduidade Tática (Dias Seguidos)
        val mAssiduidade3 = criarMedalha(
            id = "med_assiduidade_3",
            nome = "Cruz do Alvorecer Operacional",
            subtitulo = "3 dias consecutivos de estudo",
            categoria = CategoriaMedalha.ASSIDUIDADE,
            grau = GrauMedalha.BRONZE,
            iconeSimbolo = "🔥",
            criterioDescricao = "Completar 3 dias ininterruptos de estudo e check-in diário no aplicativo.",
            meta = 3,
            atual = consecutiveDaysStreak,
            unidade = "dias",
            decreto = "Concedida pela prontidão e disciplina inicial ao manter a rotina tática por 3 dias sem vacilar.",
            orientacao = "Mantenha o foco diário de 15 minutos para manter a chama acesa e garantir o hábito policial."
        )

        val mAssiduidade7 = criarMedalha(
            id = "med_assiduidade_7",
            nome = "Ordem da Constância Semanal",
            subtitulo = "7 dias ininterruptos em serviço",
            categoria = CategoriaMedalha.ASSIDUIDADE,
            grau = GrauMedalha.PRATA,
            iconeSimbolo = "🛡️",
            criterioDescricao = "Completar 7 dias seguidos de estudo na jornada de preparação.",
            meta = 7,
            atual = consecutiveDaysStreak,
            unidade = "dias",
            decreto = "Agraciado com a Ordem da Constância por blindar 1 semana inteira de dedicação à farda policial.",
            orientacao = "Uma semana de constância equivale a semanas de estudo esporádico. Não quebre a corrente."
        )

        val mAssiduidade14 = criarMedalha(
            id = "med_assiduidade_14",
            nome = "Medalha da Blindagem de Ferro",
            subtitulo = "14 dias consecutivos sem faltar",
            categoria = CategoriaMedalha.ASSIDUIDADE,
            grau = GrauMedalha.OURO,
            iconeSimbolo = "⚔️",
            criterioDescricao = "Alcançar 14 dias seguidos de dedicação e presença tática nos simulados.",
            meta = 14,
            atual = consecutiveDaysStreak,
            unidade = "dias",
            decreto = "Conferida ao guerreiro cuja determinação superou o cansaço e a procrastinação por duas semanas.",
            orientacao = "Aos 14 dias, o hábito de estudo se torna natural e a aprovação se aproxima a passos largos."
        )

        val mAssiduidade30 = criarMedalha(
            id = "med_assiduidade_30",
            nome = "Grã-Cruz da Perseverança Policial",
            subtitulo = "30 dias de prontidão absoluta",
            categoria = CategoriaMedalha.ASSIDUIDADE,
            grau = GrauMedalha.DIAMANTE,
            iconeSimbolo = "🎖️",
            criterioDescricao = "Atingir 30 dias seguidos de treino tático e resolução de questões.",
            meta = 30,
            atual = consecutiveDaysStreak,
            unidade = "dias",
            decreto = "A mais alta honraria de disciplina: 1 mês completo sem perder um único dia de preparo.",
            orientacao = "Você atingiu a maturidade dos melhores aprovados em concursos de alta concorrência."
        )

        // 2. Tiro Certeiro / Sniper (Acertos Seguidos sem Erro)
        val mSniper5 = criarMedalha(
            id = "med_sniper_5",
            nome = "Distintivo Atirador Designado",
            subtitulo = "5 acertos seguidos sem erro",
            categoria = CategoriaMedalha.TIRO_CERTEIRO,
            grau = GrauMedalha.BRONZE,
            iconeSimbolo = "🎯",
            criterioDescricao = "Acertar 5 questões consecutivas em simulados sem errar nenhuma alternativa.",
            meta = 5,
            atual = maxConsecutiveCorrectAnswers,
            unidade = "acertos seguidos",
            decreto = "Reconhecimento conferido por demonstrar precisão cirúrgica e atenção nas pegadinhas da banca.",
            orientacao = "Leia o enunciado com calma até o fim antes de marcar a alternativa definitiva."
        )

        val mSniper10 = criarMedalha(
            id = "med_sniper_10",
            nome = "Cruz do Sniper de Elite",
            subtitulo = "10 acertos seguidos sem hesitar",
            categoria = CategoriaMedalha.TIRO_CERTEIRO,
            grau = GrauMedalha.PRATA,
            iconeSimbolo = "🦅",
            criterioDescricao = "Acertar 10 questões consecutivas sem nenhum tropeço.",
            meta = 10,
            atual = maxConsecutiveCorrectAnswers,
            unidade = "acertos seguidos",
            decreto = "Concedida pelo domínio cirúrgico dos enunciados policiais sob pressão de tempo.",
            orientacao = "Elimine alternativas patentemente absurdas para consolidar acertos consecutivos."
        )

        val mSniper15 = criarMedalha(
            id = "med_sniper_15",
            nome = "Ordem da Calma sob Pressão",
            subtitulo = "15 acertos consecutivos",
            categoria = CategoriaMedalha.TIRO_CERTEIRO,
            grau = GrauMedalha.OURO,
            iconeSimbolo = "⚡",
            criterioDescricao = "Acertar 15 questões consecutivas sem errar nenhuma resposta.",
            meta = 15,
            atual = maxConsecutiveCorrectAnswers,
            unidade = "acertos seguidos",
            decreto = "Honraria reservada a quem atinge concentração zen e técnica implacável na resolução de provas.",
            orientacao = "Mantenha o mesmo ritmo metódico da primeira à última questão."
        )

        val mSniper20 = criarMedalha(
            id = "med_sniper_20",
            nome = "Comenda do Olho de Falcão",
            subtitulo = "20 acertos seguidos (Perfeição)",
            categoria = CategoriaMedalha.TIRO_CERTEIRO,
            grau = GrauMedalha.DIAMANTE,
            iconeSimbolo = "👑",
            criterioDescricao = "Sequência épica de 20 questões corretas consecutivas sem qualquer desvio.",
            meta = 20,
            atual = maxConsecutiveCorrectAnswers,
            unidade = "acertos seguidos",
            decreto = "A consagração do tiro certeiro: 20 acertos em linha reta dignos do primeiro colocado do concurso.",
            orientacao = "Você provou capacidade de gabaritar blocos inteiros da prova oficial."
        )

        // 3. Dominação de Disciplinas e Regra dos 70%
        val mDominio1Fase = criarMedalha(
            id = "med_dominio_1_fase",
            nome = "Medalha do Primeiro Confronto",
            subtitulo = "1ª fase vencida com ≥ 70%",
            categoria = CategoriaMedalha.DOMINACAO_CONTEUDO,
            grau = GrauMedalha.BRONZE,
            iconeSimbolo = "📜",
            criterioDescricao = "Superar com êxito a primeira fase de qualquer matéria atingindo a meta dos 70%.",
            meta = 1,
            atual = fasesVencidasCount,
            unidade = "fases vencidas",
            decreto = "Primeira vitória em campo tático: a Regra dos 70% foi quebrada com sucesso na fase inicial.",
            orientacao = "A primeira divisa e medalha são a base moral de toda a trajetória policial."
        )

        val mDominio5Fases = criarMedalha(
            id = "med_dominio_5_fases",
            nome = "Cruz do Avanço Territorial",
            subtitulo = "5 fases concluídas com êxito",
            categoria = CategoriaMedalha.DOMINACAO_CONTEUDO,
            grau = GrauMedalha.PRATA,
            iconeSimbolo = "🗺️",
            criterioDescricao = "Vencer 5 fases do edital policial com aproveitamento igual ou superior a 70%.",
            meta = 5,
            atual = fasesVencidasCount,
            unidade = "fases vencidas",
            decreto = "Agraciado por expandir o domínio de conteúdo através de múltiplas frentes do programa do concurso.",
            orientacao = "Avance para as matérias de Direito e Informática para manter o equilíbrio de notas."
        )

        val mDominio1Materia = criarMedalha(
            id = "med_dominio_1_materia",
            nome = "Comenda do Especialista de Área",
            subtitulo = "1 disciplina dominada (≥ 70%)",
            categoria = CategoriaMedalha.DOMINACAO_CONTEUDO,
            grau = GrauMedalha.OURO,
            iconeSimbolo = "🏛️",
            criterioDescricao = "Dominar completamente uma matéria do edital com média global de acertos ≥ 70%.",
            meta = 1,
            atual = materias70Count,
            unidade = "matérias dominadas",
            decreto = "Título de Especialista conferido pelo domínio consistente de uma disciplina inteira do certame.",
            orientacao = "Excelente! Agora replique esse método de acertos nas outras matérias prioritárias."
        )

        val mDominio3Materias = criarMedalha(
            id = "med_dominio_3_materias",
            nome = "Ordem do Investigador Titular",
            subtitulo = "3 disciplinas dominadas na Regra 70%",
            categoria = CategoriaMedalha.DOMINACAO_CONTEUDO,
            grau = GrauMedalha.DIAMANTE,
            iconeSimbolo = "⚖️",
            criterioDescricao = "Conquistar média superior a 70% em pelo menos 3 disciplinas distintas.",
            meta = 3,
            atual = materias70Count,
            unidade = "matérias dominadas",
            decreto = "Honraria por atingir o pelotão de elite dos concorrentes com domínio multidisciplinar.",
            orientacao = "Com 3 disciplinas dominadas, sua nota de corte alcança patamares de aprovação real."
        )

        val mDominioGeral = criarMedalha(
            id = "med_dominio_geral",
            nome = "Láurea Suprema do Edital",
            subtitulo = "Domínio amplo das matérias policiais",
            categoria = CategoriaMedalha.DOMINACAO_CONTEUDO,
            grau = GrauMedalha.LAUREA_MAXIMA,
            iconeSimbolo = "🌟",
            criterioDescricao = "Dominar 5 ou mais disciplinas do edital com mais de 70% de acertos consolidados.",
            meta = 5,
            atual = materias70Count,
            unidade = "matérias dominadas",
            decreto = "A distinção máxima de erudição técnico-policial: candidato pronto para o topo da lista de aprovados.",
            orientacao = "Faça revisões periódicas no Caderno de Erros para blindar esse nível de excelência."
        )

        // 4. Volume Operacional de Questões
        val mVol50 = criarMedalha(
            id = "med_vol_50",
            nome = "Batismo de Fogo",
            subtitulo = "50 questões respondidas",
            categoria = CategoriaMedalha.VOLUME_OPERACIONAL,
            grau = GrauMedalha.BRONZE,
            iconeSimbolo = "🔥",
            criterioDescricao = "Resolver 50 questões de simulados no aplicativo.",
            meta = 50,
            atual = totalQuestionsAnswered,
            unidade = "questões",
            decreto = "Concedida após o combatente superar suas primeiras 50 questões de prova.",
            orientacao = "A prática contínua transforma teoria abstrata em memória muscular de prova."
        )

        val mVol150 = criarMedalha(
            id = "med_vol_150",
            nome = "Guardião da Rotina",
            subtitulo = "150 questões resolvidas",
            categoria = CategoriaMedalha.VOLUME_OPERACIONAL,
            grau = GrauMedalha.PRATA,
            iconeSimbolo = "🛡️",
            criterioDescricao = "Resolver 150 questões oficiais de bancas examinadoras.",
            meta = 150,
            atual = totalQuestionsAnswered,
            unidade = "questões",
            decreto = "Honraria por construir uma base sólida de treino e resolução metódica de itens.",
            orientacao = "Analise os comentários e fundamentos jurídicos de cada questão após o simulado."
        )

        val mVol300 = criarMedalha(
            id = "med_vol_300",
            nome = "Ordem dos Trezentos",
            subtitulo = "300 questões resolvidas",
            categoria = CategoriaMedalha.VOLUME_OPERACIONAL,
            grau = GrauMedalha.OURO,
            iconeSimbolo = "⚔️",
            criterioDescricao = "Ultrapassar a marca de 300 questões resolvidas com seriedade tática.",
            meta = 300,
            atual = totalQuestionsAnswered,
            unidade = "questões",
            decreto = "Inspirada na tenacidade espartana: 300 confrontos vencidos com dedicação inabalável.",
            orientacao = "Você já reconhece os padrões repetitivos da banca examinadora antes de ler o final."
        )

        val mVol500 = criarMedalha(
            id = "med_vol_500",
            nome = "Centurião Policial de Aço",
            subtitulo = "500 questões no histórico",
            categoria = CategoriaMedalha.VOLUME_OPERACIONAL,
            grau = GrauMedalha.DIAMANTE,
            iconeSimbolo = "💎",
            criterioDescricao = "Alcançar a incrível marca de 500 questões resolvidas na plataforma.",
            meta = 500,
            atual = totalQuestionsAnswered,
            unidade = "questões",
            decreto = "Condecoração concedida a guerreiros de elite com centenas de horas de dedicação comprovada.",
            orientacao = "Pouquíssimos candidatos atingem esse volume mantendo boa taxa de acertos. Parabéns!"
        )

        // 5. Excelência Tática (Perfeição, Gabarito 100%, Rapidez)
        val mGabarito100 = criarMedalha(
            id = "med_gabarito_100",
            nome = "Gabarito de Ouro (100% de Acerto)",
            subtitulo = "Completar uma fase com nota máxima",
            categoria = CategoriaMedalha.EXCELENCIA_TATICA,
            grau = GrauMedalha.OURO,
            iconeSimbolo = "💯",
            criterioDescricao = "Gabaritar integralmente uma fase (100% de acertos sem cometer nenhum erro).",
            meta = 1,
            atual = fases100Percent.coerceAtLeast(0),
            unidade = "fases gabaritadas",
            decreto = "A glória da nota máxima: pontuação de 100% que comprova maestria absoluta no tema.",
            orientacao = "Manter a mente atenta nas pequenas palavras (ex: 'salvo', 'exclusivamente', 'vedado')."
        )

        val mAuditorErros = criarMedalha(
            id = "med_auditor_erros",
            nome = "Fênix da Superação de Erros",
            subtitulo = "Revisar erros no Caderno de Erros",
            categoria = CategoriaMedalha.EXCELENCIA_TATICA,
            grau = GrauMedalha.PRATA,
            iconeSimbolo = "📖",
            criterioDescricao = "Revisar o Caderno de Erros ou dominar questões no módulo de flashcards.",
            meta = 1,
            atual = if (totalQuestionsAnswered > 10) 1 else 0,
            unidade = "revisão concluída",
            decreto = "Agraciado pela coragem de encarar os próprios erros e transformá-los em pontuação na prova.",
            orientacao = "O concurseiro que revisa o que errou não repete a falha no dia decisivo."
        )

        val mRapidezTatica = criarMedalha(
            id = "med_rapidez_tatica",
            nome = "Intervenção Tática Imediata",
            subtitulo = "Simulado veloz com aprovação",
            categoria = CategoriaMedalha.EXCELENCIA_TATICA,
            grau = GrauMedalha.BRONZE,
            iconeSimbolo = "⏱️",
            criterioDescricao = "Concluir com aprovação (≥ 70%) uma fase de simulado dentro do tempo estipulado.",
            meta = 1,
            atual = if (fasesVencidasCount >= 1) 1 else 0,
            unidade = "fases rápidas",
            decreto = "Habilidade de decisão ágil e correta: reflexo policial afiado sob o relógio.",
            orientacao = "A velocidade vem com a repetição e familiaridade com a letra da lei."
        )

        val todasMedalhas = listOf(
            mAssiduidade3,
            mAssiduidade7,
            mAssiduidade14,
            mAssiduidade30,
            mSniper5,
            mSniper10,
            mSniper15,
            mSniper20,
            mDominio1Fase,
            mDominio5Fases,
            mDominio1Materia,
            mDominio3Materias,
            mDominioGeral,
            mVol50,
            mVol150,
            mVol300,
            mVol500,
            mGabarito100,
            mAuditorErros,
            mRapidezTatica
        )

        val conquistadasCount = todasMedalhas.count { it.isConquistada }
        val percentualTotal = if (todasMedalhas.isNotEmpty()) {
            ((conquistadasCount.toDouble() / todasMedalhas.size.toDouble()) * 100).toInt()
        } else 0

        return QuadroMedalhasEstatisticas(
            totalMedalhas = todasMedalhas.size,
            totalConquistadas = conquistadasCount,
            totalEmProgresso = todasMedalhas.size - conquistadasCount,
            percentualConclusao = percentualTotal,
            medalhas = todasMedalhas,
            streakDiasAtual = consecutiveDaysStreak,
            maxStreakAcertosSeguidos = maxConsecutiveCorrectAnswers,
            totalQuestoesResolvidas = totalQuestionsAnswered,
            totalAcertos = totalCorrectAnswers,
            fasesGabaritadas100 = fases100Percent,
            materiasDominadas70 = materias70Count,
            fasesVencidasCount = fasesVencidasCount
        )
    }

    private fun criarMedalha(
        id: String,
        nome: String,
        subtitulo: String,
        categoria: CategoriaMedalha,
        grau: GrauMedalha,
        iconeSimbolo: String,
        criterioDescricao: String,
        meta: Int,
        atual: Int,
        unidade: String,
        decreto: String,
        orientacao: String
    ): MedalhaMerito {
        val progresso = atual.coerceIn(0, meta)
        val percentual = if (meta > 0) ((progresso.toDouble() / meta.toDouble()) * 100).toInt().coerceIn(0, 100) else 0
        val conquistada = atual >= meta

        return MedalhaMerito(
            id = id,
            nome = nome,
            subtitulo = subtitulo,
            categoria = categoria,
            grau = grau,
            iconeSimbolo = iconeSimbolo,
            criterioDescricao = criterioDescricao,
            metaNecessaria = meta,
            progressoAtual = atual,
            unidadeMedida = unidade,
            isConquistada = conquistada,
            percentualProgresso = percentual,
            decretoConcessao = decreto,
            orientacaoTatica = orientacao
        )
    }
}
