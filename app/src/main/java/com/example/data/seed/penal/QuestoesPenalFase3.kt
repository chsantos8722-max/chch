package com.example.data.seed.penal

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesPenalFase3 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "penal_q_3_1",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "O princípio da reserva legal admite a criação de figuras criminosas por meio de Medida Provisória, desde que haja manifesta relevância e urgência, conforme pacificado pelo STF.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O princípio da reserva legal dita que apenas a lei em sentido estrito (aprovada pelo Poder Legislativo) possui o condão de definir crimes e impor penas. Embora a corrente prevalecente no Supremo Tribunal Federal autorize o uso de Medidas Provisórias em matérias penais, tal admissibilidade é rigidamente restringida a diplomas de caráter favorável ao arguido (como a descriminalização).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A asserção erra flagrantemente ao sugerir que se pode criar e incriminar condutas (prejudicando os cidadãos) através de instrumentos normativos provisórios editados pelo Poder Executivo, ofendendo a dogmática da legalidade penal.", "E" to "Gabarito Correto. O princípio da reserva legal dita que apenas a lei em sentido estrito (aprovada pelo Poder Legislativo) possui o condão de definir crimes e impor penas. Embora a corrente prevalecente no Supremo Tribunal Federal autorize o uso de Medidas Provisórias em matérias penais, tal admissibilidade é rigidamente restringida a diplomas de caráter favorável ao arguido (como a descriminalização).")
        ),
        Questao(
            questionId = "penal_q_3_2",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "A interpretação extensiva em matéria penal é absolutamente vedada, equiparando-se à analogia in malam partem, conforme o entendimento adotado pelo Supremo Tribunal Federal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Ao contrário da analogia prejudicial (que colmata uma lacuna criando penalização), a interpretação extensiva procura o alcance autêntico de uma norma cujo texto legal ficou aquém da vontade do legislador. Para efeitos de resolução em exames, o entendimento firmado pelo STF admite a interpretação extensiva, inclusivamente quando esta resulta num juízo desfavorável ao arguido.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A falácia assenta na confusão técnica entre lacuna (onde a analogia atua) e texto restrito (onde atua a interpretação), não havendo paridade entre a interdição total da analogia in malam partem e a prática de estender o sentido de um preceito já expresso.", "E" to "Gabarito Correto. Ao contrário da analogia prejudicial (que colmata uma lacuna criando penalização), a interpretação extensiva procura o alcance autêntico de uma norma cujo texto legal ficou aquém da vontade do legislador. Para efeitos de resolução em exames, o entendimento firmado pelo STF admite a interpretação extensiva, inclusivamente quando esta resulta num juízo desfavorável ao arguido.")
        ),
        Questao(
            questionId = "penal_q_3_3",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Se o legislador editar uma nova lei retirando o caráter criminoso de uma conduta (abolitio criminis), a lei nova será aplicada retroativamente, desde que o réu não tenha sido ainda condenado por sentença transitada em julgado.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O fenómeno da abolitio criminis rege-se pelo princípio da retroatividade benéfica, sendo esta dotada de eficácia absoluta no espaço e no tempo processual. A supressão da figura penal atinge retroativamente o facto ilícito sem quaisquer amarras inerentes ao trânsito em julgado.",
            legalArticleOrPrecedent = "Aplicação da Lei Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "O enunciado formula indevidamente uma barreira baseada na condenação transitada, olvidando que o condenado já em sede de cumprimento prisional tem garantida a libertação imediata e a extinção integral da sua sanção caso sobrevenha a abolitio criminis.", "E" to "Gabarito Correto. O fenómeno da abolitio criminis rege-se pelo princípio da retroatividade benéfica, sendo esta dotada de eficácia absoluta no espaço e no tempo processual. A supressão da figura penal atinge retroativamente o facto ilícito sem quaisquer amarras inerentes ao trânsito em julgado.")
        ),
        Questao(
            questionId = "penal_q_3_4",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "A declaração de inconstitucionalidade do regime integralmente fechado para crimes hediondos fundamentou-se na violação da terceira fase da individualização da pena.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O modelo da individualização sancionatória estipula três esferas: abstrata/legislativa, concreta/judicial e executória/administrativa. O STF anulou o regime integralmente fechado previsto na Lei de Crimes Hediondos porque essa imposição hermética e apriorística extinguia o processo natural de flexibilização durante a terceira etapa (progressão de regimes no cumprimento), ferindo a matriz constitucional da reabilitação penal.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O modelo da individualização sancionatória estipula três esferas: abstrata/legislativa, concreta/judicial e executória/administrativa. O STF anulou o regime integralmente fechado previsto na Lei de Crimes Hediondos porque essa imposição hermética e apriorística extinguia o processo natural de flexibilização durante a terceira etapa (progressão de regimes no cumprimento), ferindo a matriz constitucional da reabilitação penal.", "E" to "Esta formulação não evidencia anomalias de pendor normativo ou constitucional, ilustrando com rigor o preceito pátrio.")
        ),
        Questao(
            questionId = "penal_q_3_5",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Em face do princípio da intranscendência da pena, é absolutamente vedado que a obrigação de reparar o dano causado por um crime ultrapasse a pessoa do infrator e atinja os seus sucessores.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A proibição imposta pelo artigo 5º, XLV da Constituição atrela-se estritamente à pena criminal (ex: prisão, sanções pecuniárias estatais). Contudo, a norma exceciona categoricamente que a obrigação patrimonial cível de reparação do dano à vítima passa sim aos herdeiros (até à quota recebida na herança).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A falácia detona a salvaguarda reparatória, equiparando ilicitamente a execução cível de dívidas à transmissibilidade das punições processuais penais, concebendo, destarte, uma imunidade familiar descabida perante a vítima do delito.", "E" to "Gabarito Correto. A proibição imposta pelo artigo 5º, XLV da Constituição atrela-se estritamente à pena criminal (ex: prisão, sanções pecuniárias estatais). Contudo, a norma exceciona categoricamente que a obrigação patrimonial cível de reparação do dano à vítima passa sim aos herdeiros (até à quota recebida na herança).")
        ),
        Questao(
            questionId = "penal_q_3_6",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Segundo a jurisprudência consolidada do STF e do STJ, a regressão cautelar de regime prisional exige o prévio trânsito em julgado de sentença penal condenatória pelo novo crime cometido.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Tanto o Supremo Tribunal Federal quanto o Superior Tribunal de Justiça repudiam a espera pelo desenlace irrecorrível nos casos de transgressão disciplinar continuada. A mera ocorrência de um facto correspondente a crime doloso no gozo da pena deflagra o mecanismo de sanção executiva e regride de imediato o arguido, sem que tal ato constitua violação da inocência presumida.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A asserção cria artificialmente um escudo fundado na presunção de inocência, o que paralisa as regras expressas da Lei de Execução Penal relativas ao dever de cumprimento das condições do reclusão perante novas imputações de dolo.", "E" to "Gabarito Correto. Tanto o Supremo Tribunal Federal quanto o Superior Tribunal de Justiça repudiam a espera pelo desenlace irrecorrível nos casos de transgressão disciplinar continuada. A mera ocorrência de um facto correspondente a crime doloso no gozo da pena deflagra o mecanismo de sanção executiva e regride de imediato o arguido, sem que tal ato constitua violação da inocência presumida.")
        ),
        Questao(
            questionId = "penal_q_3_7",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "A revogação do benefício da suspensão condicional do processo, justificada pela prática de um novo crime pelo acusado, não viola o princípio da presunção de inocência, mesmo sem sentença transitada em julgado.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O acordo da suspensão estipula o compromisso solene de isenção delitiva. O STJ e o STF harmonizaram as suas posições estabelecendo que basta o cometimento superveniente de conduta criminal para romper os pressupostos desse favor legal (previsto na Lei 9.099/95), sem dependência protelatória de um trânsito em julgado vindouro, restabelecendo-se o regular andamento do processo pretérito.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O acordo da suspensão estipula o compromisso solene de isenção delitiva. O STJ e o STF harmonizaram as suas posições estabelecendo que basta o cometimento superveniente de conduta criminal para romper os pressupostos desse favor legal (previsto na Lei 9.099/95), sem dependência protelatória de um trânsito em julgado vindouro, restabelecendo-se o regular andamento do processo pretérito.", "E" to "A construção apresentada perfila-se em conformidade inatacável com as regras procedimentais que limitam e ponderam o preceito do in dubio pro reo em incidentes paralelos.")
        ),
        Questao(
            questionId = "penal_q_3_8",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "O princípio da alteridade estabelece que a ofensa deve atingir bens de terceiros, de modo que o indivíduo que se automutila para obter indevidamente um prêmio de seguro responde apenas pelo crime de fraude, e não por lesão corporal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "No limiar do postulado da alteridade, exige-se a externalização ofensiva, não merecendo relevo criminal o facto que agride o património material ou físico pertencente ao agente (autolesão). Logo, o sujeito que destrói o seu corpo foge ao delito de ofensa corporal, incriminando-se, no máximo, a fraude consumada contra as entidades seguradoras (terceiros lesados materialmente).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. No limiar do postulado da alteridade, exige-se a externalização ofensiva, não merecendo relevo criminal o facto que agride o património material ou físico pertencente ao agente (autolesão). Logo, o sujeito que destrói o seu corpo foge ao delito de ofensa corporal, incriminando-se, no máximo, a fraude consumada contra as entidades seguradoras (terceiros lesados materialmente).", "E" to "O item afigura-se dogmaticamente imaculado. Exemplifica na perfeição as limitações materiais perante a criminalização de condutas subjetivas e isoladas.")
        ),
        Questao(
            questionId = "penal_q_3_9",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "A revogação do crime de adultério no ordenamento jurídico brasileiro materializou a adoção legislativa da adequação social, pois a sociedade já não via tal conduta com o status de infração penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O adultério perfaz o arquétipo doutrinário mais célere a comprovar a desuetude das normas perante as transições do tecido social. Esgotada a valoração social de lesividade, a tipicidade resumia-se a um arcabouço morto, suprimindo o legislador essa proibição penal exata pelo decaimento fático providenciado pela adequação social preexistente.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O adultério perfaz o arquétipo doutrinário mais célere a comprovar a desuetude das normas perante as transições do tecido social. Esgotada a valoração social de lesividade, a tipicidade resumia-se a um arcabouço morto, suprimindo o legislador essa proibição penal exata pelo decaimento fático providenciado pela adequação social preexistente.", "E" to "Sendo uma tradução acurada das raízes do princípio explanadas pelos autores e pela doutrina geral, o enunciado espelha sem defeito a abolição histórica dessa conduta.")
        ),
        Questao(
            questionId = "penal_q_3_10",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "O princípio da fragmentariedade dita que o Direito Penal só deverá intervir quando os outros ramos do Direito forem insuficientes; por sua vez, a subsidiariedade orienta a tutela apenas para os bens jurídicos mais relevantes.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A assertiva confunde propositadamente os dois pilares formadores da intervenção penal estrita. A fragmentariedade confere ao Direito Penal a premissa de que a proteção confina-se a ilhas e fragmentos, abarcando unicamente as lesões gravíssimas aos valores cardeais da sociedade. Já a subsidiariedade atua consoante o axioma do 'último rácio', entrando em marcha quando a tutela cível, laborai ou administrativa naufraga e se revela impotente.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "O examinador efetuou uma permutação enganadora dos lexemas. O sentido material da formulação foi emaranhado, cruzando os objetivos tutelados para confundir o candidato que desconheça a etimologia garantista.", "E" to "Gabarito Correto. A assertiva confunde propositadamente os dois pilares formadores da intervenção penal estrita. A fragmentariedade confere ao Direito Penal a premissa de que a proteção confina-se a ilhas e fragmentos, abarcando unicamente as lesões gravíssimas aos valores cardeais da sociedade. Já a subsidiariedade atua consoante o axioma do 'último rácio', entrando em marcha quando a tutela cível, laborai ou administrativa naufraga e se revela impotente.")
        ),
        Questao(
            questionId = "penal_q_3_11",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "No ordenamento jurídico penal brasileiro, consagra-se a revisão criminal pro societate, permitindo o duplo processamento de um réu se surgirem novas provas inequívocas após a absolvição transitada em julgado.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A imutabilidade oriunda da absolvição consolida-se em pleno respeito à proibição imperiosa do duplo constrangimento (ne bis in idem). Ainda que a comunidade sofra abalos após descobertas de culpa irrefutáveis, subsiste a nulidade da repetição de instâncias inquisitoriais sobre eventos findos, repelindo liminarmente em toda a sua amplitude as denominadas revisões pro societate desfavoráveis.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "A falsidade encontra asento na afirmação de que existiria uma abertura sancionatória perante factos transitados em desagravo estatal, menosprezando os cimentos constitucionais atinentes à estabilidade jurídica que impedem o duplo escrutínio ditado ao réu.", "E" to "Gabarito Correto. A imutabilidade oriunda da absolvição consolida-se em pleno respeito à proibição imperiosa do duplo constrangimento (ne bis in idem). Ainda que a comunidade sofra abalos após descobertas de culpa irrefutáveis, subsiste a nulidade da repetição de instâncias inquisitoriais sobre eventos findos, repelindo liminarmente em toda a sua amplitude as denominadas revisões pro societate desfavoráveis.")
        ),
        Questao(
            questionId = "penal_q_3_12",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "O magistrado ofende o princípio do non bis in idem se utilizar o motivo torpe simultaneamente para qualificar o crime de homicídio e, na segunda fase da dosimetria, para agravar a pena baseada na mesma circunstância genérica.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Para além das vedações recaídas na duplicação de processos (duplo processo pelo mesmo facto) e da punição repetida em acórdãos díspares, o axioma do non bis in idem irradia os seus vetos para a atividade jurisdicional na dosimetria, inviabilizando o castigo quantitativo e sobreposto baseando-se nas mesmas variantes de base ou qualificadoras em fases subsequentes da individualização (ex: o mesmo motivo agravar na primeira e na segunda fase).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Para além das vedações recaídas na duplicação de processos (duplo processo pelo mesmo facto) e da punição repetida em acórdãos díspares, o axioma do non bis in idem irradia os seus vetos para a atividade jurisdicional na dosimetria, inviabilizando o castigo quantitativo e sobreposto baseando-se nas mesmas variantes de base ou qualificadoras em fases subsequentes da individualização (ex: o mesmo motivo agravar na primeira e na segunda fase).", "E" to "A estrutura deste item detém inteira precisão analítica no tangente ao impedimento da dupla valoração desfavorável sobre a contabilidade punitiva.")
        ),
        Questao(
            questionId = "penal_q_3_13",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Para além dos requisitos objetivos estipulados pelo Supremo Tribunal Federal, o STJ exige um requisito de ordem subjetiva para a insignificância: a importância do objeto material do crime para a vítima.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Embora partilhem os pilares consabidos erigidos pelo STF (ofensa nula, inexpressividade de danos, ausência absoluta de periculosidade e leveza reprovativa), os julgadores do STJ densificaram a matriz de verificação através da indagação da condição pessoal da vítima ofendida, sopesando o impacto pecuniário à escala das suas posses – requisito rotulado como avaliador da real expressividade perante a casuística material do processo.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Embora partilhem os pilares consabidos erigidos pelo STF (ofensa nula, inexpressividade de danos, ausência absoluta de periculosidade e leveza reprovativa), os julgadores do STJ densificaram a matriz de verificação através da indagação da condição pessoal da vítima ofendida, sopesando o impacto pecuniário à escala das suas posses – requisito rotulado como avaliador da real expressividade perante a casuística material do processo.", "E" to "Não existe contradição no enunciado perante as regras estabelecidas pelo material jurisprudencial; expõe fielmente o crivo subjetivo suplementar adotado em sede do STJ.")
        ),
        Questao(
            questionId = "penal_q_3_14",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Por ser considerado crime contra a Administração Pública, não se aplica o princípio da insignificância ao delito de descaminho, segundo pacificado nas Súmulas do STJ.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A tese cinge uma exclusão de relevo notável. Embora inserto no capítulo dos atentados funcionais e lesões administrativas estaduais, a jurisprudência uniformizou a categorização do descaminho primacialmente como um delito de raiz tributária e fiscal. Tal feição exceciona o dogma severo da Súmula 599 do STJ e legitima a benesse bagatelar para sonegações dentro dos patamares legalizados (designadamente infrações não superiores a vinte mil reais).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Ao subsumir indiscriminadamente a figura tributária de evasão sob o teto da proibição total perante os crimes administrativos genéricos, a questão atraiçoa a exceção notória e explícita sedimentada no seio dos tribunais de topo.", "E" to "Gabarito Correto. A tese cinge uma exclusão de relevo notável. Embora inserto no capítulo dos atentados funcionais e lesões administrativas estaduais, a jurisprudência uniformizou a categorização do descaminho primacialmente como um delito de raiz tributária e fiscal. Tal feição exceciona o dogma severo da Súmula 599 do STJ e legitima a benesse bagatelar para sonegações dentro dos patamares legalizados (designadamente infrações não superiores a vinte mil reais).")
        ),
        Questao(
            questionId = "penal_q_3_15",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Nos precisos termos da Constituição Federal, são categorizados simultaneamente como imprescritíveis, inafiançáveis e insuscetíveis de graça ou anistia a tortura, o terrorismo e os crimes hediondos.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A leitura rigorosa das normas magnas dita que apenas o recrudescimento da figura de ação de esquadrões armados contra o Estado e as incidências relativas ao preconceito racial acolhem a blindagem da imprescritibilidade. O rol que engloba delitos de perversidade hedionda e tráfico acolhe apenas a negação irrevogável das indulgências penais de graça/anistia em consórcio com a rejeição da caução (fiança).",
            legalArticleOrPrecedent = "Disposições Constitucionais Relevantes • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "O aspeto frágil situa-se na extensão desmedida da qualidade de infração insuscetível da perda punitiva pelo tempo (imprescritível) para o espectro terrorista e para a tipologia dos hediondos, falseando a literalidade impositiva do artigo 5º da CF.", "E" to "Gabarito Correto. A leitura rigorosa das normas magnas dita que apenas o recrudescimento da figura de ação de esquadrões armados contra o Estado e as incidências relativas ao preconceito racial acolhem a blindagem da imprescritibilidade. O rol que engloba delitos de perversidade hedionda e tráfico acolhe apenas a negação irrevogável das indulgências penais de graça/anistia em consórcio com a rejeição da caução (fiança).")
        ),
        Questao(
            questionId = "penal_q_3_16",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "O crime de latrocínio encontra-se submetido à competência do Tribunal do Júri por consubstanciar um resultado que ofende o bem jurídico tutelado da vida.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O alicerce da jurisdição popular assenta imperativamente no desígnio doloso do agente contra a proteção da vida como fim primordial (crimes dolosos contra a vida - ex: homicídio, aborto, instigação ao suicídio). A ofensa no latrocínio possui matriz ontologicamente patrimonial com um epílogo letal (dolo no roubo, culpa ou dolo face à morte em resultado conexo do ataque à propriedade), ficando relegado na íntegra para as barras judiciais monocráticas (singulares).",
            legalArticleOrPrecedent = "Tribunal do Júri • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "O erro brota ao associar a competência inabalável do Júri com um resultado fático qualquer em vez do dolo principal que tipifica a conduta patrimonial de latrocínio.", "E" to "Gabarito Correto. O alicerce da jurisdição popular assenta imperativamente no desígnio doloso do agente contra a proteção da vida como fim primordial (crimes dolosos contra a vida - ex: homicídio, aborto, instigação ao suicídio). A ofensa no latrocínio possui matriz ontologicamente patrimonial com um epílogo letal (dolo no roubo, culpa ou dolo face à morte em resultado conexo do ataque à propriedade), ficando relegado na íntegra para as barras judiciais monocráticas (singulares).")
        ),
        Questao(
            questionId = "penal_q_3_17",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Pelo princípio limitador das penas, é terminantemente defeso obrigar o condenado ao trabalho sem a respetiva remuneração, o que caracterizaria pena de trabalhos forçados proibida pela CF.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Inserido na grelha dos princípios humanistas da interdição das crueldades (que rejeitam perpetuidade e banimentos), a constituição veda qualquer aproveitamento escravagista da mão de obra prisional. A execução da tarefa do apenado deságua, coercivamente, numa prestação pecuniária compensatória bem como no decréscimo efetivo dos dias de punição decretados perante o tribunal competente (remição temporal).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Inserido na grelha dos princípios humanistas da interdição das crueldades (que rejeitam perpetuidade e banimentos), a constituição veda qualquer aproveitamento escravagista da mão de obra prisional. A execução da tarefa do apenado deságua, coercivamente, numa prestação pecuniária compensatória bem como no decréscimo efetivo dos dias de punição decretados perante o tribunal competente (remição temporal).", "E" to "A presente declaração materializa as defesas elementares contra as execuções laborais severas e as imposições degradantes na custódia do Estado, sendo isenta de inverdades analíticas.")
        ),
        Questao(
            questionId = "penal_q_3_18",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Os estados-membros detêm competência legislativa concorrente plena para criar normas penais, figurando em pé de igualdade com a União enquanto fontes materiais da legislação penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O texto magno do país afasta a plenitude concursal na lavra de leis punitivas, circunscrevendo a matéria penal, de forma restrita e preferencial, à competência legiferante da esfera da União (art. 22 da CF). A intervenção emanada do estado-membro pauta-se pelo caráter acessório excecional, balizado irrevogavelmente a pormenores locais urgentes cujo assentimento deriva de autorização por via de Lei Complementar.",
            legalArticleOrPrecedent = "Fontes do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Ao colocar o estado-membro em idêntica escala originária, estipulando atuações de preenchimento concorrente puro (que inexistem), a formulação colide com a primazia unitária do Direito Substantivo punitivo pátrio.", "E" to "Gabarito Correto. O texto magno do país afasta a plenitude concursal na lavra de leis punitivas, circunscrevendo a matéria penal, de forma restrita e preferencial, à competência legiferante da esfera da União (art. 22 da CF). A intervenção emanada do estado-membro pauta-se pelo caráter acessório excecional, balizado irrevogavelmente a pormenores locais urgentes cujo assentimento deriva de autorização por via de Lei Complementar.")
        ),
        Questao(
            questionId = "penal_q_3_19",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "No sistema jurídico brasileiro, os costumes, os atos administrativos e os princípios gerais do Direito constituem fontes formais mediatas (ou secundárias) que amparam a conformação do Direito Penal.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Sendo do foro dogmático pacífico que apenas os editalistas formais produzem matéria estrita punitiva de modo perentório (fontes imediatas ligadas unicamente à lei legislativa stricto sensu), os vetores consuetudinários e os ditames da administração, aliados ao espiríto de princípio basilar, operam de modo conexo. A sua capacidade expressa atua apenas pela periferia (fontes de conhecimento mediato), amparando lacunas interpretativas perante o julgador.",
            legalArticleOrPrecedent = "Fontes do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Sendo do foro dogmático pacífico que apenas os editalistas formais produzem matéria estrita punitiva de modo perentório (fontes imediatas ligadas unicamente à lei legislativa stricto sensu), os vetores consuetudinários e os ditames da administração, aliados ao espiríto de princípio basilar, operam de modo conexo. A sua capacidade expressa atua apenas pela periferia (fontes de conhecimento mediato), amparando lacunas interpretativas perante o julgador.", "E" to "Não ostenta refutações válidas, dado que cataloga acertadamente as origens doutrinais do subsistema penal.")
        ),
        Questao(
            questionId = "penal_q_3_20",
            phaseId = "penal_fase_3",
            disciplineId = "direito_penal",
            statement = "Em prol do princípio da individualização, a Súmula 492 do STJ preconiza que o ato infracional análogo ao tráfico de drogas acarreta de forma impositiva e automática a imposição de internação ao adolescente.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O tribunal Superior afixou no texto das sumulações a doutrina contra as automatizações de punição nas faixas da menoridade imputável. Em abono irrestrito à individualização socioeducativa preconizada pelo Estatuto (ECA), a referida súmula repudia que o simples ilícito de tráfico acione automaticamente a imposição da reclusão e privações do menor perante instalações de correção fechada (internamento).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • Inédita (Derivada) (2026)",
            wrongAlternativesReasons = mapOf("C" to "O item falsifica o postulado judicial ao encabeçar o enunciado de teor flexível da corte com um viés de enclausuramento obrigatório sumário, chocando fatalmente contra o pilar da Súmula e da menoridade que a sustenta.", "E" to "Gabarito Correto. O tribunal Superior afixou no texto das sumulações a doutrina contra as automatizações de punição nas faixas da menoridade imputável. Em abono irrestrito à individualização socioeducativa preconizada pelo Estatuto (ECA), a referida súmula repudia que o simples ilícito de tráfico acione automaticamente a imposição da reclusão e privações do menor perante instalações de correção fechada (internamento).")
        ),
    )
}
