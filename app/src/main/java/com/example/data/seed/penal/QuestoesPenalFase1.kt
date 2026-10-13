package com.example.data.seed.penal

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesPenalFase1 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "penal_q1",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Durante patrulhamento ostensivo, o policial militar Carlos é atacado com faca por um indivíduo descontrolado. Carlos efetua um disparo que atinge a perna do agressor, cessando o perigo. De acordo com o Código Penal Brasileiro, a conduta de Carlos caracteriza:",
            alternatives = listOf(
                Alternative("A", "Excesso doloso punível por uso de arma de fogo letal."),
                Alternative("B", "Exercício regular de direito com presunção de excesso culposo."),
                Alternative("C", "Legítima defesa, causa de exclusão da ilicitude (Art. 25 do CP)."),
                Alternative("D", "Estrito cumprimento do dever legal com culpa recíproca.")
            ),
            correctLetter = "C",
            legalBasis = "Art. 25 do Código Penal: 'Entende-se em legítima defesa quem, usando moderadamente dos meios necessários, repele injusta agressão, atual ou iminente, a direito seu ou de outrem'. Jurisprudência pacífica do STJ e STF reconhece a excludente de ilicitude quando os meios moderados cessam agressão letal iminente.",
            legalArticleOrPrecedent = "Art. 25 do Código Penal (Legítima Defesa)",
            wrongAlternativesReasons = mapOf(
                "A" to "Não houve excesso punível: o policial efetuou um único disparo na perna como meio indispensável e proporcional para cessar o perigo letal iminente da faca.",
                "B" to "A situação de repelir agressão injusta com arma branca enquadra-se na legítima defesa e não no mero exercício de direito.",
                "C" to "Gabarito Correto. O policial agiu em legítima defesa própria e de terceiros com uso moderado dos meios estritamente necessários para cessar o perigo.",
                "D" to "Não se confunde estrito cumprimento de dever legal com defesa contra agressão ilícita atual de terceiros."
            )
        ),
        Questao(
            questionId = "penal_q2",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "No Direito Penal Brasileiro, com relação ao crime de Violação de Domicílio (Art. 150 do CP) e às excludentes de ilicitude durante diligência policial noturna, o ingresso forçado em habitação alheia sem mandado judicial é admitido e não configura infração penal quando:",
            alternatives = listOf(
                Alternative("A", "Amparado em fundadas razões prévias de flagrante delito devidamente justificadas a posteriori, desastre ou para prestar socorro."),
                Alternative("B", "A autoridade policial suspeitar genericamente de ilícito, sem exigência de justa causa pretérita."),
                Alternative("C", "Houver permissão de vizinhos do imóvel durante período noturno."),
                Alternative("D", "A diligência ocorrer para cumprimento de mandado judicial durante a madrugada.")
            ),
            correctLetter = "A",
            legalBasis = "Art. 150, § 3º, II do CP ('Não constitui crime a entrada ou permanência em casa alheia ou em suas dependências: a qualquer hora do dia ou da noite, quando algum crime está sendo ali praticado ou na iminência de o ser') c/c Tema 280 da Repercussão Geral do STF.",
            legalArticleOrPrecedent = "Art. 150, § 3º, II do CP e Tema 280/STF",
            wrongAlternativesReasons = mapOf(
                "A" to "Gabarito Correto. O Art. 150, § 3º, II do CP c/c Art. 5º, XI da CF e Tema 280 do STF excluem a tipicidade/ilicitude se houver fundadas razões de flagrante delito.",
                "B" to "Mera suspeita desprovida de fundadas razões não autoriza entrada e contamina a legalidade da atuação policial.",
                "C" to "O consentimento deve emanar exclusivamente do morador; terceiros vizinhos não têm legitimidade para franquear o acesso.",
                "D" to "Mandado judicial para busca domiciliar restringe-se estritamente ao período diurno (Art. 5º, XI da CF)."
            )
        ),
        Questao(
            questionId = "penal_q3",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "No Direito Penal (Crimes praticados por funcionário público contra a Administração em Geral), caso o servidor policial retarde ou deixe de praticar, indevidamente, ato de ofício para satisfazer interesse ou sentimento pessoal, incide nas penas do crime de:",
            alternatives = listOf(
                Alternative("A", "Prevaricação (Art. 319 do Código Penal), crime formal e próprio."),
                Alternative("B", "Concussão consumada (Art. 316 do Código Penal)."),
                Alternative("C", "Corrupção passiva privilegiada tentada (Art. 317, § 2º do CP)."),
                Alternative("D", "Mera infração administrativa disciplinar sem relevância penal.")
            ),
            correctLetter = "A",
            legalBasis = "Art. 319 do Código Penal: 'Retardar ou deixar de praticar, indevidamente, ato de ofício, ou praticá-lo contra disposição expressa de lei, para satisfazer interesse ou sentimento pessoal: Pena - detenção, de três meses a um ano, e multa'.",
            legalArticleOrPrecedent = "Art. 319 do Código Penal (Prevaricação)",
            wrongAlternativesReasons = mapOf(
                "A" to "Gabarito Correto. O dolo específico 'para satisfazer interesse ou sentimento pessoal' caracteriza a prevaricação (Art. 319 do CP).",
                "B" to "Concussão tipifica a conduta de 'exigir, para si ou para outrem, vantagem indevida', o que difere da simples omissão por sentimento pessoal.",
                "C" to "Corrupção passiva privilegiada consiste em ceder a pedido ou influência de outrem, enquanto na prevaricação a motivação é estritamente pessoal.",
                "D" to "A subsunção ao art. 319 do CP é direta, gerando responsabilização penal plena sem prejuízo da esfera disciplinar."
            )
        ),
        Questao(
            questionId = "penal_q_1_1",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "No ordenamento jurídico brasileiro, a única fonte formal imediata do Direito Penal é a lei em sentido estrito (lei ordinária), sendo as medidas provisórias consideradas fontes formais mediatas.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O erro reside em classificar a medida provisória como fonte formal mediata. As fontes formais mediatas são os costumes, os princípios gerais do Direito e os atos administrativos. A lei em sentido estrito é, de facto, a única fonte formal imediata, mas a medida provisória não se insere em nenhuma das duas categorizações regulares para criação originária de matéria incriminadora, não fazendo parte das fontes formais mediatas no esquema clássico.",
            legalArticleOrPrecedent = "Fontes do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A assertiva tenta falsear o conceito de fontes secundárias (mediatas) inserindo diplomas do executivo (Medidas Provisórias) que não compõem a matriz de formação periférica do Direito Penal (costume, princípios e atos administrativos).", "E" to "Gabarito Correto. O erro reside em classificar a medida provisória como fonte formal mediata. As fontes formais mediatas são os costumes, os princípios gerais do Direito e os atos administrativos. A lei em sentido estrito é, de facto, a única fonte formal imediata, mas a medida provisória não se insere em nenhuma das duas categorizações regulares para criação originária de matéria incriminadora, não fazendo parte das fontes formais mediatas no esquema clássico.")
        ),
        Questao(
            questionId = "penal_q_1_2",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Apesar da vedação constitucional genérica, a corrente que prevalece no Supremo Tribunal Federal admite a edição de Medida Provisória sobre matéria penal, desde que o seu conteúdo seja favorável ao arguido.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Existe uma forte divergência doutrinária e jurisprudencial sobre o tema. A primeira corrente rejeita em absoluto o uso de MP em matéria penal, contudo, a segunda corrente (adotada pelo STF) pacifica que é admitido o seu uso desde que regule matéria favorável ao réu, como a descriminalização de condutas.",
            legalArticleOrPrecedent = "Princípio da Legalidade • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Existe uma forte divergência doutrinária e jurisprudencial sobre o tema. A primeira corrente rejeita em absoluto o uso de MP em matéria penal, contudo, a segunda corrente (adotada pelo STF) pacifica que é admitido o seu uso desde que regule matéria favorável ao réu, como a descriminalização de condutas.", "E" to "Não existe qualquer lapso na formulação, espelhando fielmente a exceção consolidada pelo STF (RE 254.818-PR) aos rigores da reserva legal.")
        ),
        Questao(
            questionId = "penal_q_1_3",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "As normas penais em branco em sentido estrito, também denominadas de heterogéneas, são aquelas cujo complemento normativo é ditado pelo mesmo órgão legislativo que produziu a norma penal primária.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "As normas penais em branco em sentido estrito (heterogéneas) são aquelas cuja complementação é originada por uma fonte heteróloga, ou seja, por um órgão diverso (como uma portaria da ANVISA) daquele que emanou a lei principal.",
            legalArticleOrPrecedent = "Princípio da Legalidade • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A alínea efetua uma inversão concetual, imputando a definição das normas homogéneas (onde a fonte complementadora é o próprio órgão legislador primário) à denominação estrita das normas heterogéneas.", "E" to "Gabarito Correto. As normas penais em branco em sentido estrito (heterogéneas) são aquelas cuja complementação é originada por uma fonte heteróloga, ou seja, por um órgão diverso (como uma portaria da ANVISA) daquele que emanou a lei principal.")
        ),
        Questao(
            questionId = "penal_q_1_4",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Enquanto a analogia in malam partem é proibida em homenagem à reserva legal, a interpretação extensiva, de acordo com o STF, pode ser aplicada no Direito Penal mesmo quando for prejudicial ao réu.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A assertiva capta uma distinção técnica primordial: a analogia suprimi lacunas, sendo defesa quando prejudica o agente ('in malam partem'). Por sua vez, a interpretação extensiva não cria normas, apenas extrai o alcance máximo de uma lei já escrita de forma estrita. O entendimento do Supremo Tribunal Federal tem admitido esta modalidade interpretativa mesmo sob efeitos desfavoráveis ao arguido.",
            legalArticleOrPrecedent = "Princípio da Legalidade • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A assertiva capta uma distinção técnica primordial: a analogia suprimi lacunas, sendo defesa quando prejudica o agente ('in malam partem'). Por sua vez, a interpretação extensiva não cria normas, apenas extrai o alcance máximo de uma lei já escrita de forma estrita. O entendimento do Supremo Tribunal Federal tem admitido esta modalidade interpretativa mesmo sob efeitos desfavoráveis ao arguido.", "E" to "Não apresenta qualquer invalidade descritiva face à distinção dogmática adotada pelo STF em sede jurisprudencial.")
        ),
        Questao(
            questionId = "penal_q_1_5",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Se a lei penal for alterada de forma favorável ao condenado após o trânsito em julgado da sentença que impôs pena privativa de liberdade, a referida condenação torna-se imutável e a nova lei não retroagirá.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A retroatividade de uma lei mais branda ('lex mitior') opera de forma absoluta. A Carta Magna consagra (art. 5º, XL) que a retroação benéfica aplica-se a factos pretéritos e alcança mesmo os réus que já cumprem pena definitiva por sentença com trânsito em julgado.",
            legalArticleOrPrecedent = "Aplicação da Lei Penal no Tempo • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A barreira do trânsito em julgado não detém capacidade para refrear o vetor constitucional da benignidade da lei penal.", "E" to "Gabarito Correto. A retroatividade de uma lei mais branda ('lex mitior') opera de forma absoluta. A Carta Magna consagra (art. 5º, XL) que a retroação benéfica aplica-se a factos pretéritos e alcança mesmo os réus que já cumprem pena definitiva por sentença com trânsito em julgado.")
        ),
        Questao(
            questionId = "penal_q_1_6",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "A edição de uma nova lei que cessa de considerar determinado facto como crime (abolitio criminis) aplica-se aos processos em curso, gerando a imediata extinção da punibilidade do agente.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A 'abolitio criminis' afigura-se como a consagração máxima da lei retroativa benéfica. Se o aparelho estatal compreende que dada conduta deixou de exigir reprimenda criminal, não subsiste fundamento lógico para preservar persecuções penais ou execuções sobre a mesma, fulminando toda e qualquer punibilidade inerente.",
            legalArticleOrPrecedent = "Aplicação da Lei Penal no Tempo • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A 'abolitio criminis' afigura-se como a consagração máxima da lei retroativa benéfica. Se o aparelho estatal compreende que dada conduta deixou de exigir reprimenda criminal, não subsiste fundamento lógico para preservar persecuções penais ou execuções sobre a mesma, fulminando toda e qualquer punibilidade inerente.", "E" to "Encontra-se perfeita na sua construção analítica e nos corolários práticos extraídos da descriminalização legal.")
        ),
        Questao(
            questionId = "penal_q_1_7",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "As leis temporárias consagram uma hipótese anómala de abolitio criminis imediata, uma vez que, findo o seu prazo de validade, a conduta proibida torna-se lícita e os processos abertos são arquivados.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "As normas de vigência precária (leis temporárias e excecionais) gozam do atributo da ultra-atividade. Quando esgotam o seu intervalo de vida jurídica, não ocorre descriminalização ('abolitio criminis'). O sujeito que cometeu o delito enquanto a lei vigorava continua adstrito à responsabilidade penal mesmo após o termo do referido decreto legal.",
            legalArticleOrPrecedent = "Aplicação da Lei Penal no Tempo • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Equiparar indevidamente o epílogo do prazo da lei temporária a uma amnistia ou revogação comutada por 'abolitio criminis' deturpa totalmente o artigo 3.º do CP.", "E" to "Gabarito Correto. As normas de vigência precária (leis temporárias e excecionais) gozam do atributo da ultra-atividade. Quando esgotam o seu intervalo de vida jurídica, não ocorre descriminalização ('abolitio criminis'). O sujeito que cometeu o delito enquanto a lei vigorava continua adstrito à responsabilidade penal mesmo após o termo do referido decreto legal.")
        ),
        Questao(
            questionId = "penal_q_1_8",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Na primeira fase da individualização da pena (esfera legislativa), cabe ao juiz determinar as agravantes e atenuantes do réu, ao passo que a fase judicial se limita à progressão de regime.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O esquema delineia incorretamente a matriz trifásica. A esfera legislativa (1.ª fase) é efetuada abstratamente pelos legisladores que fixam as penas mínimas e máximas da conduta. É na fase judicial (2.ª fase) que o magistrado avalia antecedentes, agravantes e a cominação direta; relegando-se para a fase de execução (administrativa/3.ª fase) a progressão de regimes carcerários.",
            legalArticleOrPrecedent = "Princípio da Individualização da Pena • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A questão padece de erro grosseiro, trocando as atribuições funcionais dos diferentes ramos (legislador e juiz das execuções) no decurso da adequação punitiva.", "E" to "Gabarito Correto. O esquema delineia incorretamente a matriz trifásica. A esfera legislativa (1.ª fase) é efetuada abstratamente pelos legisladores que fixam as penas mínimas e máximas da conduta. É na fase judicial (2.ª fase) que o magistrado avalia antecedentes, agravantes e a cominação direta; relegando-se para a fase de execução (administrativa/3.ª fase) a progressão de regimes carcerários.")
        ),
        Questao(
            questionId = "penal_q_1_9",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "O ditame constitucional que estabelece o cumprimento da pena em estabelecimentos distintos, orientados consoante a natureza do delito, a idade e o sexo do condenado, é corolário material do princípio da individualização da pena.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O arranjo do art. 5º, XLVIII da Carta Magna brasileira cristaliza-se como uma emanação evidente da individualização sancionatória na sua dimensão de cumprimento (execução). Ditar restrições apartadas conforme os perfis protege o condenado e rege a resposta corretiva na medida exata e particular da sua demografia criminal.",
            legalArticleOrPrecedent = "Princípio da Individualização da Pena • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O arranjo do art. 5º, XLVIII da Carta Magna brasileira cristaliza-se como uma emanação evidente da individualização sancionatória na sua dimensão de cumprimento (execução). Ditar restrições apartadas conforme os perfis protege o condenado e rege a resposta corretiva na medida exata e particular da sua demografia criminal.", "E" to "O exarado na afirmação afigura-se dogmaticamente idóneo, sem quaisquer inverdades concetuais à luz da CF/88.")
        ),
        Questao(
            questionId = "penal_q_1_10",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Por força do princípio da intranscendência da pena, na eventualidade de morte do réu, é vedado transferir para os herdeiros quer a pena privativa de liberdade quer a pena de multa, extinguindo-se integralmente a punibilidade.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A asserção descreve na plenitude os efeitos excludentes advindos do óbito do infrator. As penas, quer o encarceramento, quer a multa (sendo esta uma espécie legal de pena), detêm caráter manifestamente pessoal e perecem automaticamente na ocorrência mortuária. Não existe viabilidade de cobrança ou execução face aos ascendentes ou descendentes.",
            legalArticleOrPrecedent = "Princípio da Intranscendência • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A asserção descreve na plenitude os efeitos excludentes advindos do óbito do infrator. As penas, quer o encarceramento, quer a multa (sendo esta uma espécie legal de pena), detêm caráter manifestamente pessoal e perecem automaticamente na ocorrência mortuária. Não existe viabilidade de cobrança ou execução face aos ascendentes ou descendentes.", "E" to "O item ostenta precisão extrema, porquanto traça uma linha vermelha entre o conceito de reparações cíveis (estas transmissíveis) e a punibilidade (intransmissível).")
        ),
        Questao(
            questionId = "penal_q_1_11",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "O princípio da humanidade consagra, sob a figura de cláusula pétrea na Constituição, que é defeso forçar o recluso a exercer atividade laboral dentro das instalações prisionais se não houver a correspondente remuneração e mitigação penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "As amarras constitucionais face aos castigos degradantes vetaram as chamadas sentenças de trabalhos forçados. Consequentemente, as funções desempenhadas pelos detentos no âmbito penal geram para o Estado a vinculação de remuneração compulsória e a conceção dos respetivos descontos temporais no plano da reclusão efetiva, sendo um direito cimeiro e irredutível.",
            legalArticleOrPrecedent = "Princípios Limitadores das Penas • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. As amarras constitucionais face aos castigos degradantes vetaram as chamadas sentenças de trabalhos forçados. Consequentemente, as funções desempenhadas pelos detentos no âmbito penal geram para o Estado a vinculação de remuneração compulsória e a conceção dos respetivos descontos temporais no plano da reclusão efetiva, sendo um direito cimeiro e irredutível.", "E" to "Não ostenta engodos técnicos, descrevendo cabalmente a mecânica legal erigida pelo Estado para obstar os abusos laborais nas cadeias.")
        ),
        Questao(
            questionId = "penal_q_1_12",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "O princípio do in dubio pro societate afasta inteiramente a presunção de inocência nas fases iniciais do processo penal, operando nas decisões de pronúncia, onde a menor dúvida condena o réu cautelarmente.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A adoção pontual do princípio in dubio pro societate aquando da receção da queixa ou sentença de pronúncia baliza-se pela autorização da prossecução da investigação com amparo em provas da materialidade e simples indícios de autoria do crime. Tal prerrogativa, de modo nenhum, revoga ou 'afasta inteiramente' a presunção de não culpabilidade, dado que não inflige, de per si, castigos, reprimendas definitivas ou sentenças condenatórias antecipadas contra o pronunciado.",
            legalArticleOrPrecedent = "Princípio da Presunção de Inocência • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "É abusivo considerar que a sociedade condena sumariamente os indivíduos apenas perante um limiar preambular de dúvidas sem ofensa às diretrizes elementares constitucionais.", "E" to "Gabarito Correto. A adoção pontual do princípio in dubio pro societate aquando da receção da queixa ou sentença de pronúncia baliza-se pela autorização da prossecução da investigação com amparo em provas da materialidade e simples indícios de autoria do crime. Tal prerrogativa, de modo nenhum, revoga ou 'afasta inteiramente' a presunção de não culpabilidade, dado que não inflige, de per si, castigos, reprimendas definitivas ou sentenças condenatórias antecipadas contra o pronunciado.")
        ),
        Questao(
            questionId = "penal_q_1_13",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Na sua dimensão externa, a presunção de inocência protege o indivíduo que responde a processos-crime ainda em decurso, inibindo que entidades públicas o alijem preliminarmente de certames ou provas para ingresso em quadros do funcionalismo.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O alicerce não-culpabilístico fragmenta-se em esferas inter-processuais (internas) e na sua amplitude de garantias externas. Por esta vertente externa, o facto de suportar persecuções cíveis ou penais sem julgamento definitivo extingue os pretextos para valorações deletérias extrajudiciais, prevenindo perdas arbitrárias de garantias nos certames governamentais por presunção ilícita de ilicitude.",
            legalArticleOrPrecedent = "Princípio da Presunção de Inocência • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O alicerce não-culpabilístico fragmenta-se em esferas inter-processuais (internas) e na sua amplitude de garantias externas. Por esta vertente externa, o facto de suportar persecuções cíveis ou penais sem julgamento definitivo extingue os pretextos para valorações deletérias extrajudiciais, prevenindo perdas arbitrárias de garantias nos certames governamentais por presunção ilícita de ilicitude.", "E" to "O enunciado não detém anomalias na formatação jurídica, evidenciando exemplarmente os pilares consolidados pelo Supremo Tribunal Federal em defesa dos civis não transitados.")
        ),
        Questao(
            questionId = "penal_q_1_14",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "O princípio da ofensividade pressupõe, como exigência inabalável, que todas as infrações penais produzam forçosamente lesões concretas (consumadas) sobre os bens jurídicos, tornando os ditos crimes de mero perigo inconstitucionais.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A doutrina pátria orientada ao axioma de lesividade encerra na sua conceção o abarcamento não unicamente das ofendentes diretas, admitindo plenamente as incursões que precipitam os interesses vitais para limiares de incerteza (exposição ao risco e ao perigo). Por força desta premissa, os crimes de perigo são idóneos à ótica da fragmentariedade, não contundindo contra a Carta Magna.",
            legalArticleOrPrecedent = "Princípio da Ofensividade • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Assumir inconstitucionalidade e abolir por completo a relevância do perigo na órbita protetiva (ex: porte de arma irresponsável, condução inebriada) é falso na exegese e desastroso no plano analítico material.", "E" to "Gabarito Correto. A doutrina pátria orientada ao axioma de lesividade encerra na sua conceção o abarcamento não unicamente das ofendentes diretas, admitindo plenamente as incursões que precipitam os interesses vitais para limiares de incerteza (exposição ao risco e ao perigo). Por força desta premissa, os crimes de perigo são idóneos à ótica da fragmentariedade, não contundindo contra a Carta Magna.")
        ),
        Questao(
            questionId = "penal_q_1_15",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Um magistrado detém a capacidade de absolver integralmente um infrator se certificar que a conduta, outrora penalizada gravemente por lei, padece atualmente de plena adequação social nos quadros de conduta coletiva modernos.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O conceito vertido amolda-se à mecânica da excludente de tipicidade em materialidade forjada pela adequação social. Ainda que um dispositivo conste positivamente na compilação legislativa vigente (tipicidade formal intacta), o magistrado que aferir uma absoluta banalização complacente do ato (v.g. caso primitivo do crime de adultério no passado) profere juízos absolutórios escudados nesse mesmo vazio material do dolo.",
            legalArticleOrPrecedent = "Princípio da Adequação Social • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O conceito vertido amolda-se à mecânica da excludente de tipicidade em materialidade forjada pela adequação social. Ainda que um dispositivo conste positivamente na compilação legislativa vigente (tipicidade formal intacta), o magistrado que aferir uma absoluta banalização complacente do ato (v.g. caso primitivo do crime de adultério no passado) profere juízos absolutórios escudados nesse mesmo vazio material do dolo.", "E" to "Não ostenta incoerências, dado que reproduz de forma inatacável as vias hermenêuticas disponíveis no escopo do julgador nos tribunais.")
        ),
        Questao(
            questionId = "penal_q_1_16",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "A Constituição da República assegura que a competência magna do Tribunal do Júri se prolonga também para os crimes paralelos e conexos associados aos crimes dolosos contra a vida.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A soberania dos julgamentos levados a escrutínio comunitário absorve imperativamente não apenas o foco nuclear do seu âmbito preestabelecido (crimes dolosos contra a vida - v.g. homicídios e abortos). O corpo jurado arrasta consigo o domínio analítico para todas as eventuais atuações penais justapostas à execução primeira, num fenómeno tipicamente cognominado 'atração por conexão' processual.",
            legalArticleOrPrecedent = "Disposições Constitucionais Relevantes • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A soberania dos julgamentos levados a escrutínio comunitário absorve imperativamente não apenas o foco nuclear do seu âmbito preestabelecido (crimes dolosos contra a vida - v.g. homicídios e abortos). O corpo jurado arrasta consigo o domínio analítico para todas as eventuais atuações penais justapostas à execução primeira, num fenómeno tipicamente cognominado 'atração por conexão' processual.", "E" to "A presente declaração subsiste livre de eivas normativas, sendo o alinhamento jurídico processual mais adequado a este domínio.")
        ),
        Questao(
            questionId = "penal_q_1_17",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Em virtude do rol fechado de vedações da Carta Magna, o ilícito relativo ao terrorismo partilha com os crimes de preconceito de raça as categorias restritas da inafiançabilidade, insuscetibilidade de graça e da imprescritibilidade perene.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A norma basilar afixada (artigo 5º, incisos XLII, XLIII e XLIV da CF) cria ilhas incomunicáveis entre os crimes gravíssimos. Por um prisma, o racismo atrai fiança negada e imprescritibilidade rigorosa. Por outro bordo, o terrorismo (inserido no feixe TTTH) incorpora unicamente a inafiançabilidade acompanhada de veto incontestável de privilégios como graça e anistia, mas sem deter o epíteto da imprescritibilidade perene.",
            legalArticleOrPrecedent = "Disposições Constitucionais Relevantes • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Transita falsamente as valências perpétuas em julgamento (crimes sem decaimento de prazo para Estado atuar) para a fatia terrorista e hedionda, o que conflita com as amarras explícitas do diploma fundador pátrio.", "E" to "Gabarito Correto. A norma basilar afixada (artigo 5º, incisos XLII, XLIII e XLIV da CF) cria ilhas incomunicáveis entre os crimes gravíssimos. Por um prisma, o racismo atrai fiança negada e imprescritibilidade rigorosa. Por outro bordo, o terrorismo (inserido no feixe TTTH) incorpora unicamente a inafiançabilidade acompanhada de veto incontestável de privilégios como graça e anistia, mas sem deter o epíteto da imprescritibilidade perene.")
        ),
        Questao(
            questionId = "penal_q_1_18",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "No silêncio intencional da Constituição, a União dispõe de prerrogativa excludente para decretar leis primárias punitivas no Brasil, sendo formalmente inviável que um Estado-membro interceda normativamente em áreas de tipologia penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A competência principal incriminadora e legislativa pertence privativamente à União, amparada no art. 22 do documento constitucional. Não obstante, a preclusão não se revela hermética e inviável. Admite-se com lastro jurídico excecional que o Governo e as Assembleias Estaduais estatuam matérias restritamente focadas nos seus provimentos locais se a União transferir a batuta dessa alçada por via legislativa expressa e complementar.",
            legalArticleOrPrecedent = "Fontes do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Descrever uma paralisia e exclusividade incontornáveis da entidade federal omite o fragmento suplementador (via LC de competências locais delegadas) que figura abertamente no Parágrafo Único do citado artigo de delegação federativa.", "E" to "Gabarito Correto. A competência principal incriminadora e legislativa pertence privativamente à União, amparada no art. 22 do documento constitucional. Não obstante, a preclusão não se revela hermética e inviável. Admite-se com lastro jurídico excecional que o Governo e as Assembleias Estaduais estatuam matérias restritamente focadas nos seus provimentos locais se a União transferir a batuta dessa alçada por via legislativa expressa e complementar.")
        ),
        Questao(
            questionId = "penal_q_1_19",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "A despeito da insignificância do prejuízo e do valor do entorpecente transacionado por um utente miúdo no tráfico local, o vetor da infração bagatelar reveste-se de compatibilidade formal perante o crime tipificado de comercialização de drogas.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A hermenêutica estatuída à escala da Jurisprudência assentou entendimento peremptório repudiando in totum as pretensões que conclamam isenção material despenalizadora em negócios circunscritos aos compostos narcóticos. Não existem divisórias atenuantes sobre o tráfico ilícito; o dano foca-se na macro-estrutura de proteção da Saúde Pública, não restando margem para avaliações de pequenas quotas quantitativas neste postulado bagatelar.",
            legalArticleOrPrecedent = "Princípio da Insignificância • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Afiançar compatibilidade de isenção no tráfico fere mortalmente a relação das exceções restritivas impostas pelo STF, incorrendo numa grave inobservância casuística dogmática.", "E" to "Gabarito Correto. A hermenêutica estatuída à escala da Jurisprudência assentou entendimento peremptório repudiando in totum as pretensões que conclamam isenção material despenalizadora em negócios circunscritos aos compostos narcóticos. Não existem divisórias atenuantes sobre o tráfico ilícito; o dano foca-se na macro-estrutura de proteção da Saúde Pública, não restando margem para avaliações de pequenas quotas quantitativas neste postulado bagatelar.")
        ),
        Questao(
            questionId = "penal_q_1_20",
            phaseId = "penal_fase_1",
            disciplineId = "direito_penal",
            statement = "Nos idos hodiernos, a Súmula nº 09 do STJ mantém-se amplamente eficaz perante o Superior Tribunal de Justiça, sustentando a premissa de que o prévio aprisionamento cautelar do arguido ofende abertamente os ditames da admissibilidade recursal para intentar manobras de recurso e apelo nos autos.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A exegese subjacente à Súmula nº 09 ditava que o encarceramento como pré-requisito obrigatório para apelabilidade era condizente com a Inocência de base. Todavia, com a evolução da marcha garantista, a sobredita tese sumular quedou-se manifestamente por superada, abolindo de modo cabal a exigência opressiva do recolhimento coercivo físico do cidadão aos meandros prisionais para efeito singular de impulsionar a sua defesa nas instâncias de segundo grau do pleito.",
            legalArticleOrPrecedent = "Súmulas Pertinentes / Prisão Cautelar • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Aponta validade e vigor numa fonte superada pelos preceitos da ampla defesa material e processual em pleno Estado de Direito.", "E" to "Gabarito Correto. A exegese subjacente à Súmula nº 09 ditava que o encarceramento como pré-requisito obrigatório para apelabilidade era condizente com a Inocência de base. Todavia, com a evolução da marcha garantista, a sobredita tese sumular quedou-se manifestamente por superada, abolindo de modo cabal a exigência opressiva do recolhimento coercivo físico do cidadão aos meandros prisionais para efeito singular de impulsionar a sua defesa nas instâncias de segundo grau do pleito.")
        )
    )
}
