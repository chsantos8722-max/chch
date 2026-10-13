package com.example.data.seed.penal

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesPenalFase5 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "penal_q_5_1",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O princípio da insignificância ou bagatela própria é uma causa supralegal de exclusão da tipicidade material.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A assertiva está correta. A jurisprudência consolidou que o princípio da insignificância atua como causa supralegal de exclusão da tipicidade material. Isso ocorre porque, no caso concreto, a conduta não ofende de forma significativa o bem jurídico tutelado pela norma penal, restando apenas a tipicidade formal.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2023)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A assertiva está correta. A jurisprudência consolidou que o princípio da insignificância atua como causa supralegal de exclusão da tipicidade material. Isso ocorre porque, no caso concreto, a conduta não ofende de forma significativa o bem jurídico tutelado pela norma penal, restando apenas a tipicidade formal.", "E" to "Não há alternativa ou afirmação incorreta. O item está integralmente certo.")
        ),
        Questao(
            questionId = "penal_q_5_2",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "De acordo com o princípio da bagatela imprópria, julgue o item que se segue. Merece reprimenda penal a agressão que afetar os bens jurídicos de forma relevante.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O princípio que isenta a reprimenda em agressões insignificantes é o da bagatela PRÓPRIA (insignificância). O princípio da bagatela imprópria, por sua vez, ocorre quando a conduta nasce típica (material e formalmente), mas fatores posteriores (ex: arrependimento, reparação) tornam a aplicação da pena criminal desnecessária.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2023)",
            wrongAlternativesReasons = mapOf("C" to "O erro da assertiva está em vincular o princípio da bagatela imprópria à afetação relevante do bem jurídico. Ela confunde os conceitos, pois a relevância ou insignificância da lesão é o objeto de análise da bagatela própria, e não da imprópria.", "E" to "Gabarito Correto. O princípio que isenta a reprimenda em agressões insignificantes é o da bagatela PRÓPRIA (insignificância). O princípio da bagatela imprópria, por sua vez, ocorre quando a conduta nasce típica (material e formalmente), mas fatores posteriores (ex: arrependimento, reparação) tornam a aplicação da pena criminal desnecessária.")
        ),
        Questao(
            questionId = "penal_q_5_3",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O princípio penal da alteridade expressa",
            alternatives = listOf(Alternative("A", "que ninguém responderá por um resultado absolutamente imprevisível se o seu comportamento não for motivado por dolo ou culpa"), Alternative("B", "a vedação constitucional da tortura e de tratamento desumano ou degradante."), Alternative("C", "a proibição da intervenção penal à conduta puramente subjetiva do agente, sem a efetiva lesão ao bem jurídico."), Alternative("D", "que nem toda ofensa ao bem jurídico protegido tipicamente é suficiente para configurar o injusto típico."), Alternative("E", "que o comportamento que se adéqua a determinada descrição típica formal, mas materialmente irrelevante, sendo socialmente permitido, não se reveste de tipicidade.")),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O princípio da alteridade determina que a criminalização de uma conduta só é legítima quando ofende bem jurídico de terceiro (não pertencente ao próprio agente). Desse princípio decorre a proibição da intervenção penal em atitudes puramente subjetivas ou de autolesão.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2021)",
            wrongAlternativesReasons = mapOf("A" to "A) Errada. Trata do princípio da culpabilidade (impossibilidade de punição por responsabilidade objetiva sem dolo/culpa). B) Errada. Trata do princípio da humanidade das penas. D e E) Erradas. Tratam dos princípios da insignificância e da adequação social, referindo-se à tipicidade material, e não à alteridade.", "B" to "A) Errada. Trata do princípio da culpabilidade (impossibilidade de punição por responsabilidade objetiva sem dolo/culpa). B) Errada. Trata do princípio da humanidade das penas. D e E) Erradas. Tratam dos princípios da insignificância e da adequação social, referindo-se à tipicidade material, e não à alteridade.", "C" to "Gabarito Correto. A alternativa C está correta. O princípio da alteridade determina que a criminalização de uma conduta só é legítima quando ofende bem jurídico de terceiro (não pertencente ao próprio agente). Desse princípio decorre a proibição da intervenção penal em atitudes puramente subjetivas ou de autolesão.", "D" to "A) Errada. Trata do princípio da culpabilidade (impossibilidade de punição por responsabilidade objetiva sem dolo/culpa). B) Errada. Trata do princípio da humanidade das penas. D e E) Erradas. Tratam dos princípios da insignificância e da adequação social, referindo-se à tipicidade material, e não à alteridade.", "E" to "A) Errada. Trata do princípio da culpabilidade (impossibilidade de punição por responsabilidade objetiva sem dolo/culpa). B) Errada. Trata do princípio da humanidade das penas. D e E) Erradas. Tratam dos princípios da insignificância e da adequação social, referindo-se à tipicidade material, e não à alteridade.")
        ),
        Questao(
            questionId = "penal_q_5_4",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "Nenhum dos princípios que regem o direito penal veda a criminalização, pelo legislador, da tentativa de suicídio, embora, no momento, esta conduta não esteja tipificada.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Existe sim um princípio que veda tal criminalização: o princípio da alteridade. Este princípio exige que a ofensa atinja bens jurídicos de terceiros para ser legítima.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2021)",
            wrongAlternativesReasons = mapOf("C" to "O erro da questão é afirmar que 'nenhum' princípio veda essa criminalização. Por derivar da alteridade a regra de que o Direito Penal não pune a autolesão, a tentativa de suicídio não pode ser tipificada criminalmente contra o próprio autor.", "E" to "Gabarito Correto. Existe sim um princípio que veda tal criminalização: o princípio da alteridade. Este princípio exige que a ofensa atinja bens jurídicos de terceiros para ser legítima.")
        ),
        Questao(
            questionId = "penal_q_5_5",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O princípio da lesividade impede que motivações e disposições internas sejam consideradas tanto para a caracterização da tipicidade da conduta quanto para a dosimetria da pena.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Embora o princípio da lesividade (exteriorização do fato) exija ofensa ou risco de lesão a um bem jurídico e impeça a punição de meros pensamentos na fase da tipicidade, as disposições internas do agente não são totalmente descartadas pelo direito penal. Na fase da dosimetria da pena, estabelecida pelas regras do CP, as motivações (ex: fútil, torpe, nobre) devem ser valoradas pelo magistrado.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2021)",
            wrongAlternativesReasons = mapOf("C" to "O erro está na segunda parte da assertiva, ao afirmar que a lesividade impede que disposições internas sejam consideradas para a 'dosimetria da pena'. O ordenamento jurídico, mormente o CP, autoriza a valoração dos motivos do crime na fixação da pena.", "E" to "Gabarito Correto. Embora o princípio da lesividade (exteriorização do fato) exija ofensa ou risco de lesão a um bem jurídico e impeça a punição de meros pensamentos na fase da tipicidade, as disposições internas do agente não são totalmente descartadas pelo direito penal. Na fase da dosimetria da pena, estabelecida pelas regras do CP, as motivações (ex: fútil, torpe, nobre) devem ser valoradas pelo magistrado.")
        ),
        Questao(
            questionId = "penal_q_5_6",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "Pelo princípio da fragmentariedade, o direito penal só deve intervir em ofensas realmente graves aos bens jurídicos mais relevantes.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A assertiva está correta. Pela fragmentariedade, nem todos os fatos ilícitos devem ser infrações penais. Sendo o ramo mais drástico e invasivo de atuação do Estado, o Direito Penal deve tutelar apenas fragmentos das relações jurídicas: os bens jurídicos de maior relevância social contra as ofensas mais graves.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2021)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A assertiva está correta. Pela fragmentariedade, nem todos os fatos ilícitos devem ser infrações penais. Sendo o ramo mais drástico e invasivo de atuação do Estado, o Direito Penal deve tutelar apenas fragmentos das relações jurídicas: os bens jurídicos de maior relevância social contra as ofensas mais graves.", "E" to "O item está totalmente de acordo com a doutrina, não havendo erro a apontar.")
        ),
        Questao(
            questionId = "penal_q_5_7",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O desvio punível não é o que, por características intrínsecas ou ontológicas, é reconhecido em cada ocasião como imoral, como naturalmente anormal, como socialmente lesivo ou coisa semelhante. É aquele formal e previamente indicado pela lei como pressuposto necessário para a aplicação de uma pena. (Luigi Ferrajoli. Direito e razão...). O texto precedente faz referência, principalmente, aos princípios penais da",
            alternatives = listOf(Alternative("A", "legalidade e da anterioridade."), Alternative("B", "anterioridade e da individualização da pena."), Alternative("C", "culpabilidade e da extra-atividade da lei penal."), Alternative("D", "individualização da pena e da culpabilidade."), Alternative("E", "extra-atividade da lei penal e da legalidade.")),
            correctLetter = "A",
            legalBasis = "A alternativa A é a correta. Ao dizer que o crime é o fato 'formal e previamente indicado pela lei', o autor refere-se diretamente ao princípio da legalidade (o fato deve estar previsto em lei) e ao seu subprincípio da anterioridade penal (a indicação deve ser prévia à conduta) previstos no art. 1º do CP.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2019)",
            wrongAlternativesReasons = mapOf("A" to "Gabarito Correto. A alternativa A é a correta. Ao dizer que o crime é o fato 'formal e previamente indicado pela lei', o autor refere-se diretamente ao princípio da legalidade (o fato deve estar previsto em lei) e ao seu subprincípio da anterioridade penal (a indicação deve ser prévia à conduta) previstos no art. 1º do CP.", "B" to "As demais opções erram ao inserir princípios que não têm relação com a prévia cominação legal, como a individualização da pena (variação da pena conforme características do réu), culpabilidade e extra-atividade (aplicação da lei no tempo fora de sua vigência normal).", "C" to "As demais opções erram ao inserir princípios que não têm relação com a prévia cominação legal, como a individualização da pena (variação da pena conforme características do réu), culpabilidade e extra-atividade (aplicação da lei no tempo fora de sua vigência normal).", "D" to "As demais opções erram ao inserir princípios que não têm relação com a prévia cominação legal, como a individualização da pena (variação da pena conforme características do réu), culpabilidade e extra-atividade (aplicação da lei no tempo fora de sua vigência normal).", "E" to "As demais opções erram ao inserir princípios que não têm relação com a prévia cominação legal, como a individualização da pena (variação da pena conforme características do réu), culpabilidade e extra-atividade (aplicação da lei no tempo fora de sua vigência normal).")
        ),
        Questao(
            questionId = "penal_q_5_8",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "Aplicado no direito penal brasileiro, o princípio da alteridade",
            alternatives = listOf(Alternative("A", "determina que o juiz analise as especificidades do fato e do autor do fato durante o processo dosimétrico."), Alternative("B", "assevera que a pena não passará da pessoa do condenado."), Alternative("C", "afasta a tipicidade material de fatos criminosos, ao definir que não haverá crime sem ofensa significativa ao bem tutelado."), Alternative("D", "reconhece que o direito penal deve abarcar o máximo de bens possíveis para promover a paz."), Alternative("E", "assinala que, para haver crime, a conduta humana deve colocar em risco ou lesar bens de terceiros, e é proibida a incriminação de atitudes que não excedam o âmbito do próprio autor.")),
            correctLetter = "E",
            legalBasis = "A alternativa correta é a E. O princípio da alteridade exige que haja ofensa a bens de terceiros, vedando categoricamente a criminalização de atitudes que restrinjam a lesão ao âmbito do próprio autor, como é o caso da autolesão.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2019)",
            wrongAlternativesReasons = mapOf("A" to "A) Errada. Trata-se da individualização da pena. B) Errada. É o princípio da intranscendência da pena. C) Errada. Descreve o princípio da insignificância/bagatela. D) Errada. Contraria frontalmente o princípio da intervenção mínima/fragmentariedade (que busca abranger o mínimo necessário e não o máximo).", "B" to "A) Errada. Trata-se da individualização da pena. B) Errada. É o princípio da intranscendência da pena. C) Errada. Descreve o princípio da insignificância/bagatela. D) Errada. Contraria frontalmente o princípio da intervenção mínima/fragmentariedade (que busca abranger o mínimo necessário e não o máximo).", "C" to "A) Errada. Trata-se da individualização da pena. B) Errada. É o princípio da intranscendência da pena. C) Errada. Descreve o princípio da insignificância/bagatela. D) Errada. Contraria frontalmente o princípio da intervenção mínima/fragmentariedade (que busca abranger o mínimo necessário e não o máximo).", "D" to "A) Errada. Trata-se da individualização da pena. B) Errada. É o princípio da intranscendência da pena. C) Errada. Descreve o princípio da insignificância/bagatela. D) Errada. Contraria frontalmente o princípio da intervenção mínima/fragmentariedade (que busca abranger o mínimo necessário e não o máximo).", "E" to "Gabarito Correto. A alternativa correta é a E. O princípio da alteridade exige que haja ofensa a bens de terceiros, vedando categoricamente a criminalização de atitudes que restrinjam a lesão ao âmbito do próprio autor, como é o caso da autolesão.")
        ),
        Questao(
            questionId = "penal_q_5_9",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O art. 1.º do Código Penal brasileiro dispõe que 'não há crime sem lei anterior que o defina. Não há pena sem prévia cominação legal'. O presidente da República, em caso de extrema relevância e urgência, pode editar medida provisória para agravar a pena de determinado crime, desde que a aplicação da pena agravada ocorra somente após a aprovação da medida pelo Congresso Nacional.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O poder punitivo submete-se ao rigoroso princípio da reserva legal. Este princípio estabelece que somente Lei em Sentido Estrito (produzida formalmente pelo Poder Legislativo) pode criminalizar condutas, criar tipos penais ou agravar penas.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2019)",
            wrongAlternativesReasons = mapOf("C" to "O erro pontual da assertiva é prever que Medida Provisória ou decretos possam tratar do agravamento de penas. Ainda que exista relevância e urgência, é constitucionalmente vedado agravar pena via MP.", "E" to "Gabarito Correto. O poder punitivo submete-se ao rigoroso princípio da reserva legal. Este princípio estabelece que somente Lei em Sentido Estrito (produzida formalmente pelo Poder Legislativo) pode criminalizar condutas, criar tipos penais ou agravar penas.")
        ),
        Questao(
            questionId = "penal_q_5_10",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "A fim de garantir o sustento de sua família, Pedro adquiriu 500 CDs e DVDs piratas para posteriormente revendê-los. Certo dia, enquanto expunha os produtos para venda em determinada praça pública de uma cidade brasileira, Pedro foi surpreendido por policiais, que apreenderam a mercadoria e o conduziram coercitivamente até a delegacia. Com referência a essa situação hipotética, julgue o item subsequente. O princípio da adequação social se aplica à conduta de Pedro, de modo que se revoga o tipo penal incriminador em razão de se tratar de comportamento socialmente aceito.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O Superior Tribunal de Justiça (STJ) firmou entendimento sumulado rejeitando a aplicação do princípio da adequação social para a venda de mídias piratas. Nos termos da Súmula 502 do STJ, demonstrada materialidade e autoria, é típica a conduta do art. 184, § 2º do CP (pirataria).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2018)",
            wrongAlternativesReasons = mapOf("C" to "O erro da proposição é alegar que a adequação social revoga o tipo penal ou se aplica a essa conduta. Conforme a jurisprudência dominante dos tribunais superiores, a pirataria não perde a tipicidade penal pelo costume de compra social.", "E" to "Gabarito Correto. O Superior Tribunal de Justiça (STJ) firmou entendimento sumulado rejeitando a aplicação do princípio da adequação social para a venda de mídias piratas. Nos termos da Súmula 502 do STJ, demonstrada materialidade e autoria, é típica a conduta do art. 184, § 2º do CP (pirataria).")
        ),
        Questao(
            questionId = "penal_q_5_11",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O princípio da legalidade compreende",
            alternatives = listOf(Alternative("A", "a capacidade mental de entendimento do caráter ilícito do fato no momento da ação ou da omissão, bem como de ciência desse entendimento."), Alternative("B", "o juízo de censura que incide sobre a formação e a exteriorização da vontade do responsável por um fato típico e ilícito, com o propósito de aferir a necessidade de imposição de pena."), Alternative("C", "a oposição entre o ordenamento jurídico vigente e um fato típico praticado por alguém capaz de lesionar ou expor a perigo de lesão bens jurídicos penalmente protegidos."), Alternative("D", "a obediência às formas e aos procedimentos exigidos na criação da lei penal e, principalmente, na elaboração de seu conteúdo normativo."), Alternative("E", "a conformidade da conduta reprovável do agente ao modelo descrito na lei penal vigente no momento da ação ou da omissão.")),
            correctLetter = "D",
            legalBasis = "A letra D está correta. A legalidade exige respeito ao processo legislativo formal de criação da lei (reserva legal, originada por lei em sentido estrito) e exatidão no conteúdo normativo, para que seja claro e taxativo, vedando previsões incriminadoras genéricas ou imprecisas.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2018)",
            wrongAlternativesReasons = mapOf("A" to "A e B) Erradas. Tratam de institutos da culpabilidade (imputabilidade e juízo de censura/reprovação). C) Errada. Trata do conceito de ilicitude ou antijuridicidade (a oposição do fato ao Direito). E) Errada. Descreve a subsunção típica formal (encaixe da conduta no tipo) e não a diretriz imposta ao legislador pela legalidade.", "B" to "A e B) Erradas. Tratam de institutos da culpabilidade (imputabilidade e juízo de censura/reprovação). C) Errada. Trata do conceito de ilicitude ou antijuridicidade (a oposição do fato ao Direito). E) Errada. Descreve a subsunção típica formal (encaixe da conduta no tipo) e não a diretriz imposta ao legislador pela legalidade.", "C" to "A e B) Erradas. Tratam de institutos da culpabilidade (imputabilidade e juízo de censura/reprovação). C) Errada. Trata do conceito de ilicitude ou antijuridicidade (a oposição do fato ao Direito). E) Errada. Descreve a subsunção típica formal (encaixe da conduta no tipo) e não a diretriz imposta ao legislador pela legalidade.", "D" to "Gabarito Correto. A letra D está correta. A legalidade exige respeito ao processo legislativo formal de criação da lei (reserva legal, originada por lei em sentido estrito) e exatidão no conteúdo normativo, para que seja claro e taxativo, vedando previsões incriminadoras genéricas ou imprecisas.", "E" to "A e B) Erradas. Tratam de institutos da culpabilidade (imputabilidade e juízo de censura/reprovação). C) Errada. Trata do conceito de ilicitude ou antijuridicidade (a oposição do fato ao Direito). E) Errada. Descreve a subsunção típica formal (encaixe da conduta no tipo) e não a diretriz imposta ao legislador pela legalidade.")
        ),
        Questao(
            questionId = "penal_q_5_12",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O princípio da individualização da pena determina que nenhuma pena passará da pessoa do condenado, razão pela qual as sanções relativas à restrição de liberdade não alcançarão parentes do autor do delito.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O conceito que assegura que a pena criminal recairá exclusivamente sobre o autor do delito é o Princípio da INTRANSCENDÊNCIA DA PENA (ou pessoalidade da pena), previsto constitucionalmente. A individualização da pena, por outro lado, diz respeito à correspondência proporcional da sanção às características e histórico do réu.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2018)",
            wrongAlternativesReasons = mapOf("C" to "O equívoco da assertiva está em inverter os nomes dos princípios. Ela conceitua corretamente a intranscendência, mas a intitula erroneamente como 'individualização da pena'.", "E" to "Gabarito Correto. O conceito que assegura que a pena criminal recairá exclusivamente sobre o autor do delito é o Princípio da INTRANSCENDÊNCIA DA PENA (ou pessoalidade da pena), previsto constitucionalmente. A individualização da pena, por outro lado, diz respeito à correspondência proporcional da sanção às características e histórico do réu.")
        ),
        Questao(
            questionId = "penal_q_5_13",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "Em razão do princípio da legalidade penal, a tipificação de conduta como crime deve ser feita por meio de lei em sentido material, não se exigindo, em regra, a lei em sentido formal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "É exatamente o oposto: pelo princípio da legalidade (vertente da reserva legal), exige-se lei em SENTIDO FORMAL (lei em sentido estrito), sendo aquela que tramitou pelo processo legislativo regular do Congresso Nacional (Lei Ordinária ou Complementar).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2018)",
            wrongAlternativesReasons = mapOf("C" to "A assertiva erra ao afirmar que se tipifica crime por 'lei material' (como decretos ou atos administrativos) e dispensa a lei formal. Essa lógica colide com a base estrutural e garantista do CP brasileiro e da CF.", "E" to "Gabarito Correto. É exatamente o oposto: pelo princípio da legalidade (vertente da reserva legal), exige-se lei em SENTIDO FORMAL (lei em sentido estrito), sendo aquela que tramitou pelo processo legislativo regular do Congresso Nacional (Lei Ordinária ou Complementar).")
        ),
        Questao(
            questionId = "penal_q_5_14",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "É possível a aplicação do princípio da insignificância nos crimes contra a administração pública, desde que o prejuízo seja em valor inferior a um salário mínimo.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A jurisprudência do STJ sumulou (Súmula 599) a absoluta IMPOSSIBILIDADE de aplicação do princípio da insignificância aos crimes praticados em detrimento da Administração Pública (como peculato, corrupção, concussão), haja vista que a moralidade administrativa suplanta o mero valor financeiro do desvio.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2018)",
            wrongAlternativesReasons = mapOf("C" to "A alternativa erra em dois pontos: admite equivocadamente a insignificância contra a Administração e impõe um critério inventado ('inferior a um salário mínimo'), ignorando a Súmula 599 do STJ. A única exceção é o descaminho (considerado crime tributário contra o Estado).", "E" to "Gabarito Correto. A jurisprudência do STJ sumulou (Súmula 599) a absoluta IMPOSSIBILIDADE de aplicação do princípio da insignificância aos crimes praticados em detrimento da Administração Pública (como peculato, corrupção, concussão), haja vista que a moralidade administrativa suplanta o mero valor financeiro do desvio.")
        ),
        Questao(
            questionId = "penal_q_5_15",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "De acordo com o entendimento do STF, a aplicação do princípio da insignificância pressupõe a constatação de certos vetores para se caracterizar a atipicidade material do delito. Tais vetores incluem o(a)",
            alternatives = listOf(Alternative("A", "reduzidíssimo grau de reprovabilidade do comportamento."), Alternative("B", "desvalor relevante da conduta e do resultado."), Alternative("C", "mínima periculosidade social da ação."), Alternative("D", "relevante ofensividade da conduta do agente."), Alternative("E", "expressiva lesão jurídica provocada.")),
            correctLetter = "A",
            legalBasis = "A letra A está correta. O STF estabelece quatro vetores objetivos cumulativos para incidência da insignificância: (M) Mínima ofensividade da conduta, (A) Ausência de periculosidade social da ação, (R) Reduzido grau de reprovabilidade do comportamento, e (I) Inexpressividade da lesão jurídica (método mnemônico MARI).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2017)",
            wrongAlternativesReasons = mapOf("A" to "Gabarito Correto. A letra A está correta. O STF estabelece quatro vetores objetivos cumulativos para incidência da insignificância: (M) Mínima ofensividade da conduta, (A) Ausência de periculosidade social da ação, (R) Reduzido grau de reprovabilidade do comportamento, e (I) Inexpressividade da lesão jurídica (método mnemônico MARI).", "B" to "As demais alternativas alteraram maliciosamente as palavras-chave dos vetores para seus opostos lógicos. B) Cita 'desvalor relevante'. C) Cita 'mínima periculosidade' (é ausência absoluta). D) Cita 'relevante ofensividade' (é mínima). E) Cita 'expressiva lesão' (é inexpressiva).", "C" to "As demais alternativas alteraram maliciosamente as palavras-chave dos vetores para seus opostos lógicos. B) Cita 'desvalor relevante'. C) Cita 'mínima periculosidade' (é ausência absoluta). D) Cita 'relevante ofensividade' (é mínima). E) Cita 'expressiva lesão' (é inexpressiva).", "D" to "As demais alternativas alteraram maliciosamente as palavras-chave dos vetores para seus opostos lógicos. B) Cita 'desvalor relevante'. C) Cita 'mínima periculosidade' (é ausência absoluta). D) Cita 'relevante ofensividade' (é mínima). E) Cita 'expressiva lesão' (é inexpressiva).", "E" to "As demais alternativas alteraram maliciosamente as palavras-chave dos vetores para seus opostos lógicos. B) Cita 'desvalor relevante'. C) Cita 'mínima periculosidade' (é ausência absoluta). D) Cita 'relevante ofensividade' (é mínima). E) Cita 'expressiva lesão' (é inexpressiva).")
        ),
        Questao(
            questionId = "penal_q_5_16",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "João, aproveitando-se de distração de Marcos, juiz de direito, subtraiu para si uma sacola de roupas usadas a ele pertencentes. Marcos pretendia doá-las a instituição de caridade. (...) O fato de a vítima ser juiz de direito demonstra maior reprovabilidade da conduta de João, o que impede o reconhecimento do princípio da insignificância.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A aplicação do princípio da bagatela baseia-se na relevância material da lesão ao bem patrimonial (valor irrisório das roupas usadas e mínima ofensividade do agente). A condição social ou cargo da vítima não altera os requisitos objetivos firmados pelos Tribunais Superiores para a atipicidade material.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2016)",
            wrongAlternativesReasons = mapOf("C" to "A assertiva erra ao defender que o mero fato de a vítima possuir um cargo público (juiz de direito) agrega um grau de reprovabilidade impeditivo da insignificância do delito.", "E" to "Gabarito Correto. A aplicação do princípio da bagatela baseia-se na relevância material da lesão ao bem patrimonial (valor irrisório das roupas usadas e mínima ofensividade do agente). A condição social ou cargo da vítima não altera os requisitos objetivos firmados pelos Tribunais Superiores para a atipicidade material.")
        ),
        Questao(
            questionId = "penal_q_5_17",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "Segundo o princípio da intervenção mínima, o direito penal somente deverá cuidar da proteção dos bens mais relevantes e imprescindíveis à vida social.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O item é preciso. O princípio da intervenção mínima conjuga as noções de fragmentariedade (protege apenas fragmentos/bens de suma importância) e subsidiariedade (atua só quando outros ramos do direito não resolvem), justificando-se apenas na proteção dos bens mais relevantes e imprescindíveis à sociedade.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2015)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O item é preciso. O princípio da intervenção mínima conjuga as noções de fragmentariedade (protege apenas fragmentos/bens de suma importância) e subsidiariedade (atua só quando outros ramos do direito não resolvem), justificando-se apenas na proteção dos bens mais relevantes e imprescindíveis à sociedade.", "E" to "Não existe fundamentação errada. A afirmação segue a mais estrita doutrina penal garantista.")
        ),
        Questao(
            questionId = "penal_q_5_18",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O princípio da legalidade pode ser desdobrado em três: princípio da reserva legal, princípio da taxatividade e princípio da retroatividade como regra, a fim de garantir justiça na aplicação de qualquer norma.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O princípio da legalidade bifurca-se classicamente em Reserva Legal e Anterioridade da Lei Penal. No que atine à lei no tempo, a regra geral absoluta do CP e da CF é a IRRETROATIVIDADE; a retroatividade é apenas a exceção restrita às hipóteses que beneficiam o réu.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2016)",
            wrongAlternativesReasons = mapOf("C" to "O grave erro do item é promover a retroatividade da norma incriminadora penal como uma 'regra' de justiça, sendo que a Constituição proíbe sua aplicação a fatos pretéritos, salvo quando o retrocesso for para beneficiar.", "E" to "Gabarito Correto. O princípio da legalidade bifurca-se classicamente em Reserva Legal e Anterioridade da Lei Penal. No que atine à lei no tempo, a regra geral absoluta do CP e da CF é a IRRETROATIVIDADE; a retroatividade é apenas a exceção restrita às hipóteses que beneficiam o réu.")
        ),
        Questao(
            questionId = "penal_q_5_19",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "Em razão do princípio da legalidade, a analogia não pode ser usada em matéria penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O ordenamento jurídico penal, pautado pela legalidade, apenas proíbe a analogia prejudicial ('in malam partem'), pois ninguém pode ser penalizado por lacuna na lei ou via interpretação ampliativa que desfavoreça a defesa. A analogia benéfica ('in bonam partem') é totalmente autorizada.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2016)",
            wrongAlternativesReasons = mapOf("C" to "A assertiva peca por sua natureza taxativa extremada, generalizando e errando ao afirmar que nenhuma analogia pode ser usada, ignorando a possibilidade vital do emprego da analogia 'in bonam partem'.", "E" to "Gabarito Correto. O ordenamento jurídico penal, pautado pela legalidade, apenas proíbe a analogia prejudicial ('in malam partem'), pois ninguém pode ser penalizado por lacuna na lei ou via interpretação ampliativa que desfavoreça a defesa. A analogia benéfica ('in bonam partem') é totalmente autorizada.")
        ),
        Questao(
            questionId = "penal_q_5_20",
            phaseId = "penal_fase_5",
            disciplineId = "direito_penal",
            statement = "O princípio da fragmentariedade ou o caráter fragmentário do direito penal quer dizer que a pessoa cometerá o crime se sua conduta coincidir com qualquer verbo da descrição desse crime, ou seja, com qualquer fragmento de seu tipo penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A fragmentariedade assevera que, de todo o arcabouço de ilícitos (civis, trabalhistas, tributários), o Direito Penal só se ocupa de um pequeno fragmento, destinado às ofensas graves dirigidas aos bens jurídicos de excelência na sociedade.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2016)",
            wrongAlternativesReasons = mapOf("C" to "O examinador criou uma armadilha retórica ao jogar com a palavra 'fragmento', utilizando-a no sentido errôneo de 'pedaço de um artigo de lei' (os verbos nucleares). A coincidência com os verbos diz respeito à tipicidade formal (ou crimes de ação múltipla/alternativos), o que nada tem a ver com fragmentariedade.", "E" to "Gabarito Correto. A fragmentariedade assevera que, de todo o arcabouço de ilícitos (civis, trabalhistas, tributários), o Direito Penal só se ocupa de um pequeno fragmento, destinado às ofensas graves dirigidas aos bens jurídicos de excelência na sociedade.")
        ),
    )
}
