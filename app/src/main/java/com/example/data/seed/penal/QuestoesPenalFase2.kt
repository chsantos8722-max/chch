package com.example.data.seed.penal

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesPenalFase2 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "penal_q_2_1",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "O princípio da legalidade divide-se em duas vertentes essenciais: o princípio da reserva legal e o princípio da anterioridade da lei penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O princípio da legalidade comporta dois desdobramentos lógicos fundamentais. Por um lado, a reserva legal, que impõe a elaboração de normas incriminadoras exclusivamente por meio de lei em sentido estrito (emanada do legislativo). Por outro, a anterioridade da lei penal, ditando que a referida lei deve existir antes da ocorrência do facto criminoso.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O princípio da legalidade comporta dois desdobramentos lógicos fundamentais. Por um lado, a reserva legal, que impõe a elaboração de normas incriminadoras exclusivamente por meio de lei em sentido estrito (emanada do legislativo). Por outro, a anterioridade da lei penal, ditando que a referida lei deve existir antes da ocorrência do facto criminoso.", "E" to "Não há erro na formulação apresentada. A doutrina e o texto expresso estabelecem essa dupla vertente para garantir a proteção integral face ao poder punitivo do Estado.")
        ),
        Questao(
            questionId = "penal_q_2_2",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "As normas penais em branco classificadas como homogéneas (em sentido amplo) são aquelas cujo complemento normativo provém de um órgão distinto daquele que produziu a norma penal originária.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A doutrina categoriza as normas penais em branco como heterogéneas (ou em sentido estrito) quando o seu complemento é editado por um órgão distinto (fonte heteróloga) daquele que criou a lei criminal. As normas homogéneas ocorrem quando a complementação brota da mesma instância legislativa (fonte homóloga).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A assertiva baralhou os conceitos doutrinais, atribuindo a definição de norma penal em branco heterogénea à nomenclatura das normas homogéneas.", "E" to "Gabarito Correto. A doutrina categoriza as normas penais em branco como heterogéneas (ou em sentido estrito) quando o seu complemento é editado por um órgão distinto (fonte heteróloga) daquele que criou a lei criminal. As normas homogéneas ocorrem quando a complementação brota da mesma instância legislativa (fonte homóloga).")
        ),
        Questao(
            questionId = "penal_q_2_3",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "É absolutamente vedado, no ordenamento jurídico penal, o recurso a qualquer espécie de analogia, seja ela in malam partem ou in bonam partem.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Em virtude da salvaguarda garantida pela reserva legal, o ordenamento proíbe terminantemente apenas a analogia in malam partem, ou seja, aquela efetuada em desfavor do arguido para criar condutas criminosas ou agravar sanções.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A falácia assenta na imposição de uma interdição total. O Direito Penal brasileiro é perfeitamente recetivo à analogia in bonam partem, destinada a suprir lacunas da lei em benefício da defesa.", "E" to "Gabarito Correto. Em virtude da salvaguarda garantida pela reserva legal, o ordenamento proíbe terminantemente apenas a analogia in malam partem, ou seja, aquela efetuada em desfavor do arguido para criar condutas criminosas ou agravar sanções.")
        ),
        Questao(
            questionId = "penal_q_2_4",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "Uma lei penal superveniente que estabeleça sanções menos gravosas para um determinado crime possui efeitos retroativos, alcançando factos ocorridos antes da sua entrada em vigor.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Embora o princípio-regra obste à retroatividade da lei penal (proteção decorrente da anterioridade), existe uma exceção inabalável disposta no art. 5º, XL da Constituição Federal. A legislação que beneficie o agente (lex mitior) tem força retroativa obrigatória, regendo factos consolidados no passado.",
            legalArticleOrPrecedent = "Aplicação da Lei Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Embora o princípio-regra obste à retroatividade da lei penal (proteção decorrente da anterioridade), existe uma exceção inabalável disposta no art. 5º, XL da Constituição Federal. A legislação que beneficie o agente (lex mitior) tem força retroativa obrigatória, regendo factos consolidados no passado.", "E" to "A frase é irrepreensível, expondo com precisão a capacidade extra-ativa (retroatividade benéfica) de diplomas legais inovadores e favoráveis.")
        ),
        Questao(
            questionId = "penal_q_2_5",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "O término do período de vigência de uma lei temporária configura uma hipótese de abolitio criminis, extinguindo-se a punibilidade dos indivíduos que nela incorreram durante o seu vigor.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "As normas temporárias possuem ultra-atividade. Significa que a cessação do prazo da sua vigência não constitui abolitio criminis, e os infratores que cometeram delitos na janela temporal em que a norma vigorava responderão perante as suas sanções posteriormente.",
            legalArticleOrPrecedent = "Aplicação da Lei Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Equiparar o fim do limite temporal a abolitio criminis destruiria a eficácia dissuasória das leis transitórias (ex. leis de período eleitoral), já que todos os infratores aguardariam o fim do termo para saírem impunes.", "E" to "Gabarito Correto. As normas temporárias possuem ultra-atividade. Significa que a cessação do prazo da sua vigência não constitui abolitio criminis, e os infratores que cometeram delitos na janela temporal em que a norma vigorava responderão perante as suas sanções posteriormente.")
        ),
        Questao(
            questionId = "penal_q_2_6",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "A regra probatória do in dubio pro reo é absoluta no processo penal, devendo o juiz aplicá-la em todas as fases, incluindo no momento de receber a denúncia ou de pronunciar o réu para o Tribunal do Júri.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "No quadro dogmático, a regra in dubio pro reo sofre exceções em estádios específicos do andamento processual, mormente naqueles sem reflexo condenatório definitivo. Na fase de receção de denúncia e na pronúncia ao Tribunal do Júri impera a tese in dubio pro societate, determinando-se o seguimento do pleito com alicerce em indícios e materialidade, visando a resolução da dúvida na fase de provas subsequente.",
            legalArticleOrPrecedent = "Princípios do Processo Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A assertiva incorre em erro ao generalizar inflexivelmente a presunção de dúvida a favor do arguido em instâncias processuais que se cingem, simplesmente, à autorização formal para processamento de averiguações mais fundas.", "E" to "Gabarito Correto. No quadro dogmático, a regra in dubio pro reo sofre exceções em estádios específicos do andamento processual, mormente naqueles sem reflexo condenatório definitivo. Na fase de receção de denúncia e na pronúncia ao Tribunal do Júri impera a tese in dubio pro societate, determinando-se o seguimento do pleito com alicerce em indícios e materialidade, visando a resolução da dúvida na fase de provas subsequente.")
        ),
        Questao(
            questionId = "penal_q_2_7",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "A decretação de prisões provisórias ou cautelares, devidamente fundamentadas, não representa uma violação do princípio da presunção de inocência.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A jurisprudência concilia de forma sólida o encarceramento cautelar com a presunção de não culpabilidade. Contanto que baseada nos fundamentos legalmente dispostos para a prisão preventiva (necessidade da instrução, evitar fuga iminente, etc.), a prisão provisória funciona em regime de salvaguarda do processo e nunca como uma penalização criminal antecipada.",
            legalArticleOrPrecedent = "Prisão e Liberdade Provisória • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A jurisprudência concilia de forma sólida o encarceramento cautelar com a presunção de não culpabilidade. Contanto que baseada nos fundamentos legalmente dispostos para a prisão preventiva (necessidade da instrução, evitar fuga iminente, etc.), a prisão provisória funciona em regime de salvaguarda do processo e nunca como uma penalização criminal antecipada.", "E" to "O enunciado transmite uma premissa juridicamente válida em Portugal e no Brasil; a constrição de liberdades a título acautelatório não suprime o manto de inocência sobre a substância do crime.")
        ),
        Questao(
            questionId = "penal_q_2_8",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "A regressão de um recluso para um regime de cumprimento de pena mais severo pressupõe, obrigatoriamente, o trânsito em julgado da condenação referente ao novo crime cometido no decorrer da execução.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "É de jurisprudência sumulada e firmada (STJ e STF) que a simples consumação de falta grave ou a prática fática que corresponda a infração penal dolosa basta para que o juízo executório determine a regressão imediata de regime disciplinar prisional (ex. recuo do semiaberto ao fechado).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "O enunciado tenta exigir um grau de estabilização punitiva final (sentença trânsita) que inviabilizaria o controlo e a disciplina intraprisional diários ditados no artigo 118º da LEP.", "E" to "Gabarito Correto. É de jurisprudência sumulada e firmada (STJ e STF) que a simples consumação de falta grave ou a prática fática que corresponda a infração penal dolosa basta para que o juízo executório determine a regressão imediata de regime disciplinar prisional (ex. recuo do semiaberto ao fechado).")
        ),
        Questao(
            questionId = "penal_q_2_9",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "Uma conduta enquadrada num tipo penal legal configura sempre infração criminal material, sendo dispensável a aferição do grau de ofensa ou exposição a perigo do bem jurídico protegido.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O princípio garantista da ofensividade estatui que a tipicidade formal (meramente preencher os requisitos redigidos na lei) afigura-se categoricamente insuficiente. Impondo-se uma lesão palpável ou de exposição efetiva a perigo (tipicidade material) do bem amparado na norma sob pretexto de evitar sanções drásticas sobre fatos banais.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "O equívoco centralizado advém do esvaziamento total do sentido garantista de ofensividade, reduzindo o Direito Penal a uma subsunção mecanicista formal vazia de valoração ético-social perante o grau e qualidade da agressão.", "E" to "Gabarito Correto. O princípio garantista da ofensividade estatui que a tipicidade formal (meramente preencher os requisitos redigidos na lei) afigura-se categoricamente insuficiente. Impondo-se uma lesão palpável ou de exposição efetiva a perigo (tipicidade material) do bem amparado na norma sob pretexto de evitar sanções drásticas sobre fatos banais.")
        ),
        Questao(
            questionId = "penal_q_2_10",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "O princípio da adequação social pressupõe que uma conduta formalmente típica pode perder a sua relevância criminal material caso se torne amplamente aceite e tolerada pelo tecido social, perdendo a sua reprovabilidade penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A assertiva molda, na perfeição, a matriz conceptual da adequação social no crime. Pautas comportamentais de aceitação universal (como historicamente adveio com os furos nas orelhas ou a abolição do adultério) elidem a essência da proibição, demonstrando o declínio fático do vigor sancionatório social sobre o preceito legalmente escrito.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A assertiva molda, na perfeição, a matriz conceptual da adequação social no crime. Pautas comportamentais de aceitação universal (como historicamente adveio com os furos nas orelhas ou a abolição do adultério) elidem a essência da proibição, demonstrando o declínio fático do vigor sancionatório social sobre o preceito legalmente escrito.", "E" to "Não ocorre erro algum. A redação reflete o debate e a aplicação da revogação ou inação dogmática perante os comportamentos interiorizados pelo civismo dominante.")
        ),
        Questao(
            questionId = "penal_q_2_11",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "Enquanto o princípio da fragmentariedade seleciona os bens jurídicos mais importantes a tutelar, o princípio da subsidiariedade estipula que a intervenção penal atua como ultima ratio, intervindo apenas quando outros ramos do direito se revelarem ineficazes.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A formulação procede a uma destrinça perfeitamente exata entre os dois vetores primários que, fundidos, criam o apanágio do princípio maior da Intervenção Mínima: fragmentariedade lida com a seleção da importância do bem tutelado; e a subsidiariedade atua sobre a falência prévia de respostas não sancionatórias civis.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A formulação procede a uma destrinça perfeitamente exata entre os dois vetores primários que, fundidos, criam o apanágio do princípio maior da Intervenção Mínima: fragmentariedade lida com a seleção da importância do bem tutelado; e a subsidiariedade atua sobre a falência prévia de respostas não sancionatórias civis.", "E" to "A precisão linguística da alínea encontra-se resguardada e irrefutável.")
        ),
        Questao(
            questionId = "penal_q_2_12",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "O princípio do non bis in idem impede que uma mesma circunstância fática, como o motivo torpe, seja valorada simultaneamente como qualificadora do crime e como agravante genérica na dosimetria da pena.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A asserção transcreve de modo claro o reflexo do non bis in idem aquando da etapa judiciária da aferição e dosimetria quantitativa do castigo penal. O juiz encontra-se coartado de contabilizar o exato mesmo enquadramento (v.g. torpeza no homicídio qualificado) duas ou mais vezes no ato decisório penal, prevenindo uma repressão injustamente dupla sobre o autor.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A asserção transcreve de modo claro o reflexo do non bis in idem aquando da etapa judiciária da aferição e dosimetria quantitativa do castigo penal. O juiz encontra-se coartado de contabilizar o exato mesmo enquadramento (v.g. torpeza no homicídio qualificado) duas ou mais vezes no ato decisório penal, prevenindo uma repressão injustamente dupla sobre o autor.", "E" to "Em boa verdade não se antolha vício neste postulado, porquanto está enraizado como doutrina cimeira da proibição processual penal.")
        ),
        Questao(
            questionId = "penal_q_2_13",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "O princípio da confiança no direito penal determina que as autoridades persecutórias atuem sempre no pressuposto da boa-fé objetiva dos arguidos, até prova em contrário.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O conceito dogmático de 'confiança', conforme concebido primariamente no seio dos delitos por negligência ou responsabilidade, dirige-se à expectativa lícita entre administrados perante os regimentos da vida moderna (por exemplo: um peão atravessa uma passadeira crente que o tráfego rodoviário suspenderá o rumo).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A afirmação erra redondamente. A confiança não baliza o foro de atuações persecutórias ou policiais nas suas pressuposições institucionais a respeito dos infratores; mas sim a tolerância e licitude na atuação individual em malhas normativas do dia a dia.", "E" to "Gabarito Correto. O conceito dogmático de 'confiança', conforme concebido primariamente no seio dos delitos por negligência ou responsabilidade, dirige-se à expectativa lícita entre administrados perante os regimentos da vida moderna (por exemplo: um peão atravessa uma passadeira crente que o tráfego rodoviário suspenderá o rumo).")
        ),
        Questao(
            questionId = "penal_q_2_14",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "De acordo com o entendimento recente do Supremo Tribunal Federal, o reconhecimento da reincidência de um infrator obsta, de modo automático e absoluto, a aplicação do princípio da insignificância.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O STF consolidou recentemente entendimentos orientados numa perspetiva que não repele, com foros apriorísticos e inexoráveis, a benevolência do vetor bagatelar em torno de executantes reincidentes. A averiguação recai sobre minúcias casuísticas atinentes a não dedicação vitalícia a crimes patrimoniais violentos.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Sendo a tese focada no impedimento 'automático e absoluto', o postulado esbarra de encontro aos precedentes jurídicos da flexibilidade perante quadros contumazes mas não sistémicos nos atos ilícitos desprovidos de afetação real.", "E" to "Gabarito Correto. O STF consolidou recentemente entendimentos orientados numa perspetiva que não repele, com foros apriorísticos e inexoráveis, a benevolência do vetor bagatelar em torno de executantes reincidentes. A averiguação recai sobre minúcias casuísticas atinentes a não dedicação vitalícia a crimes patrimoniais violentos.")
        ),
        Questao(
            questionId = "penal_q_2_15",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "Ao abrigo do princípio da presunção de inocência, o STJ sumulou entendimento vedando expressamente a utilização de inquéritos policiais ou ações penais em curso para justificar o agravamento da pena-base.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Tal estipulação figura sacramentada pela Súmula nº 444 promanada pelo Tribunal do STJ. Em obediência e homenagem irrestrita ao pilar constitucional atinente à não culpabilidade declarada sem trânsito da decisão final de condenação, recusa-se categoricamente a inflação das fixações condenatórias baseada meramente em registos provisórios de inquérito e certidões procedimentais incipientes.",
            legalArticleOrPrecedent = "Súmulas Pertinentes • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Tal estipulação figura sacramentada pela Súmula nº 444 promanada pelo Tribunal do STJ. Em obediência e homenagem irrestrita ao pilar constitucional atinente à não culpabilidade declarada sem trânsito da decisão final de condenação, recusa-se categoricamente a inflação das fixações condenatórias baseada meramente em registos provisórios de inquérito e certidões procedimentais incipientes.", "E" to "Não ostenta distorções ao nível dogmático, uma vez que plasma na sua integralidade a transcrição sumular supracitada e a sua fonte inspiradora.")
        ),
        Questao(
            questionId = "penal_q_2_16",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "A lei ordinária federal e os diplomas legislativos emanados pelo Congresso Nacional constituem o que a doutrina classifica como as únicas fontes materiais do Direito Penal no Brasil.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A premissa exibe um manifesto intercâmbio de classes doutrinais. Fontes ditas materiais reportam-se às entidades/órgãos detentores de atribuição criadora (União/Parlamento na generalidade da lei criminal no país). As produções legislativas, como as leis ordinárias votadas, designam-se perante o espetro académico de fontes formais de revelação do diploma estrito legal.",
            legalArticleOrPrecedent = "Fontes do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A alternativa cede em absoluto ao fundir e titular incorretamente as formas cognitivas e processuais externas (Lei) no âmbito restrito dos agentes detentores da substância impulsionadora para criar penalizações.", "E" to "Gabarito Correto. A premissa exibe um manifesto intercâmbio de classes doutrinais. Fontes ditas materiais reportam-se às entidades/órgãos detentores de atribuição criadora (União/Parlamento na generalidade da lei criminal no país). As produções legislativas, como as leis ordinárias votadas, designam-se perante o espetro académico de fontes formais de revelação do diploma estrito legal.")
        ),
        Questao(
            questionId = "penal_q_2_17",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "No Direito Penal brasileiro, os costumes e os princípios gerais do Direito figuram como fontes formais imediatas de conformação do poder punitivo estatal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O corpo dogmático aponta no Brasil a subordinação singular da fonte formal cognoscitiva estrita apenas à feição de lei estatuída formalmente em parlamento (lei em sentido lato/rito ordinário). Práticas cívicas (costumes) em sinergia com os princípios elementares exercem a função complementar na órbita das fontes formais estritamente mediatas (secundárias).",
            legalArticleOrPrecedent = "Fontes do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Qualificar recursos axiológicos e práticas coletivas com o dístico das providências punitivas diretas e principais no encalço penal atenta com o pilar nuclear da reserva ditada pela legalidade.", "E" to "Gabarito Correto. O corpo dogmático aponta no Brasil a subordinação singular da fonte formal cognoscitiva estrita apenas à feição de lei estatuída formalmente em parlamento (lei em sentido lato/rito ordinário). Práticas cívicas (costumes) em sinergia com os princípios elementares exercem a função complementar na órbita das fontes formais estritamente mediatas (secundárias).")
        ),
        Questao(
            questionId = "penal_q_2_18",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "O tráfico ilícito de entorpecentes, a prática de tortura e os crimes hediondos são constitucionalmente classificados como inafiançáveis e imprescritíveis.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A disposição alocada no art. 5º da CF dita com precisão os rótulos associados ao tráfico ilícito, tortura, terrorismo e hediondos, designando os contornos rigorosos da inafiançabilidade acumulada da insuscetibilidade de graça ou anistia. Eles não albergam a classificação da figura da imprescritibilidade na pena punitiva temporal do Estado, como preceituado para racismo e esquadrões golpistas.",
            legalArticleOrPrecedent = "Disposições Constitucionais Relevantes • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Associa fraudulentamente o pacote dos denominados crimes de extrema barbárie face à imprescritibilidade dos prazos legais do exercício punitivo sobre arguidos, um atributo do qual não fruem por texto expresso na Carta.", "E" to "Gabarito Correto. A disposição alocada no art. 5º da CF dita com precisão os rótulos associados ao tráfico ilícito, tortura, terrorismo e hediondos, designando os contornos rigorosos da inafiançabilidade acumulada da insuscetibilidade de graça ou anistia. Eles não albergam a classificação da figura da imprescritibilidade na pena punitiva temporal do Estado, como preceituado para racismo e esquadrões golpistas.")
        ),
        Questao(
            questionId = "penal_q_2_19",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "Dada a ocorrência do evento morte, o crime de lesão corporal seguida de morte (lesão corporal com resultado letal) está afeto à competência constitucional do Tribunal do Júri, tal como o homicídio.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O fórum do júri cidadão destina-se irrevogavelmente à tutela restrita de atentados de cariz doloso intentados, fundamental e singularmente, para extrair a vida biológica (ex: homicídio doloso ou induções ao enforcamento). A lesão corporal na qual escorraça a morte a título de culpa ou resultado derivado secundário e fortuito (crime preterdoloso) evade esse foro, transitando para trâmites no julgamento singular.",
            legalArticleOrPrecedent = "Disposições Constitucionais Relevantes • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Suscita equívoco ostensivo atrelando à conduta um foro especial de cariz imperativo assentado unicamente no aspeto epilogar macabro, desprezando a verificação de dolo específico contraposto aos ataques à vida em sede de tribunal singular e comum.", "E" to "Gabarito Correto. O fórum do júri cidadão destina-se irrevogavelmente à tutela restrita de atentados de cariz doloso intentados, fundamental e singularmente, para extrair a vida biológica (ex: homicídio doloso ou induções ao enforcamento). A lesão corporal na qual escorraça a morte a título de culpa ou resultado derivado secundário e fortuito (crime preterdoloso) evade esse foro, transitando para trâmites no julgamento singular.")
        ),
        Questao(
            questionId = "penal_q_2_20",
            phaseId = "penal_fase_2",
            disciplineId = "direito_penal",
            statement = "A legislação constitucional brasileira consagra a inimputabilidade penal dos menores de dezoito anos, submetendo as infrações cometidas por estes à alçada de legislação e sanções de natureza socioeducativa próprias.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Consagrado incontornavelmente no artigo 228 da Carta Magna, estipula-se no plano basilar do crivo etário e da culpa social que toda a franja populacional em degrau etário inframenor dos 18 anos detém perfil alheio a imputações penais de castigo formalizado. Assumindo tais eventos na conformação reguladora perante a tutela garantista do preceito singular designado no Estatuto da Criança e do Adolescente (ECA).",
            legalArticleOrPrecedent = "Disposições Constitucionais Relevantes • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Consagrado incontornavelmente no artigo 228 da Carta Magna, estipula-se no plano basilar do crivo etário e da culpa social que toda a franja populacional em degrau etário inframenor dos 18 anos detém perfil alheio a imputações penais de castigo formalizado. Assumindo tais eventos na conformação reguladora perante a tutela garantista do preceito singular designado no Estatuto da Criança e do Adolescente (ECA).", "E" to "Este item perfaz a veracidade analítica e sistêmica estatuída pelas leis de base, não padecendo de elementos insustentáveis à face das linhas penais protetivas brasileiras.")
        ),
    )
}
