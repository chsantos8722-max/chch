package com.example.data.seed.penal

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesPenalFase4 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "penal_q_4_1",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "O princípio da insignificância no direito penal dispõe que nenhuma vida humana será considerada insignificante, sendo que todas deverão ser protegidas.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O reconhecimento da insignificância da conduta implica a assunção de que a conduta não é materialmente típica. Ou seja, reconhece-se que a ação não se enquadra no conceito material de crime por não gerar lesão relevante.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2016)",
            wrongAlternativesReasons = mapOf("C" to "O princípio não aborda a insignificância ou valor inerente da vida humana, mas sim a incapacidade de determinadas condutas de ofenderem ou lesionarem de maneira significativa o bem jurídico tutelado pela norma penal.", "E" to "Gabarito Correto. O reconhecimento da insignificância da conduta implica a assunção de que a conduta não é materialmente típica. Ou seja, reconhece-se que a ação não se enquadra no conceito material de crime por não gerar lesão relevante.")
        ),
        Questao(
            questionId = "penal_q_4_2",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "O princípio da ultima ratio ou da intervenção mínima do direito penal significa que a pessoa só cometerá um crime se a pessoa a ser prejudicada por esse crime o permitir.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O princípio da intervenção mínima (ultima ratio) sustenta que o Direito Penal somente deve ser utilizado em último caso. A sua aplicação ocorre apenas quando for estritamente necessária para a proteção de bens jurídicos relevantes, decorrendo da fragmentariedade e da subsidiariedade.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2016)",
            wrongAlternativesReasons = mapOf("C" to "O consentimento do ofendido em nada se relaciona com o princípio da intervenção mínima. A afirmação inventa um conceito jurídico falso, confundindo o limite do poder estatal com a anuência da vítima para a prática delitiva.", "E" to "Gabarito Correto. O princípio da intervenção mínima (ultima ratio) sustenta que o Direito Penal somente deve ser utilizado em último caso. A sua aplicação ocorre apenas quando for estritamente necessária para a proteção de bens jurídicos relevantes, decorrendo da fragmentariedade e da subsidiariedade.")
        ),
        Questao(
            questionId = "penal_q_4_3",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Um dos princípios basilares do direito penal diz respeito à não transcendência da pena, que significa que a pena deve estar expressamente prevista no tipo penal, não havendo possibilidade de aplicar pena cominada a outro crime.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O princípio da intranscendência (ou não transcendência) da pena determina a impossibilidade de a pena passar da pessoa do infrator. Assim, a pena criminal não pode ser aplicada a pessoa diversa daquela que efetivamente praticou o delito, de acordo com o art. 5º, XLV da CRFB/88.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2014)",
            wrongAlternativesReasons = mapOf("C" to "A exigência de previsão expressa no tipo penal corresponde ao princípio da legalidade e ao da reserva legal, e não ao princípio da não transcendência da pena, estando o conceito totalmente trocado.", "E" to "Gabarito Correto. O princípio da intranscendência (ou não transcendência) da pena determina a impossibilidade de a pena passar da pessoa do infrator. Assim, a pena criminal não pode ser aplicada a pessoa diversa daquela que efetivamente praticou o delito, de acordo com o art. 5º, XLV da CRFB/88.")
        ),
        Questao(
            questionId = "penal_q_4_4",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "É legítima a criação de tipos penais por meio de decreto.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A tipificação de crimes por decretos violaria o princípio da reserva legal. O ordenamento jurídico brasileiro exige que apenas diplomas emanados do Poder Legislativo (leis em sentido estrito) possam criar figuras criminosas e cominar sanções penais.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2014)",
            wrongAlternativesReasons = mapOf("C" to "A afirmação erra por ignorar a reserva legal, dado que os decretos são atos não subordinados ao rigoroso processo legislativo ordinário exigido pela Constituição para a tipificação de um ilícito penal.", "E" to "Gabarito Correto. A tipificação de crimes por decretos violaria o princípio da reserva legal. O ordenamento jurídico brasileiro exige que apenas diplomas emanados do Poder Legislativo (leis em sentido estrito) possam criar figuras criminosas e cominar sanções penais.")
        ),
        Questao(
            questionId = "penal_q_4_5",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Conforme o STF, viola o princípio da presunção de inocência a exclusão de certame público de candidato que responda a inquérito policial ou a ação penal sem trânsito em julgado de sentença condenatória.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A asserção reflete rigorosamente a tese do Supremo Tribunal Federal. O STF firmou jurisprudência (como no ARE 753331 AgR) de que fere a presunção de inocência prejudicar um candidato em certame público baseando-se unicamente em inquéritos ou processos que ainda não transitaram em julgado.",
            legalArticleOrPrecedent = "Princípios do Processo Penal / Presunção de Inocência • CEBRASPE (CESPE) (2014)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A asserção reflete rigorosamente a tese do Supremo Tribunal Federal. O STF firmou jurisprudência (como no ARE 753331 AgR) de que fere a presunção de inocência prejudicar um candidato em certame público baseando-se unicamente em inquéritos ou processos que ainda não transitaram em julgado.", "E" to "A afirmação não contém incorreções processuais, transcrevendo fielmente as garantias constitucionais consolidadas pelo STF em sede de concursos públicos e seleções.")
        ),
        Questao(
            questionId = "penal_q_4_6",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Conforme o STF, para que incida o princípio da insignificância e, consequentemente, seja afastada a recriminação penal, é indispensável que a conduta do agente seja marcada por ofensividade mínima ao bem jurídico tutelado, reduzido grau de reprovabilidade, inexpressividade da lesão, e nenhuma periculosidade social.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "A assertiva enumera corretamente os quatro vetores fixados pela jurisprudência do STF (como exposto no HC 114097). Exige-se cumulativamente: a) mínima ofensividade da conduta; b) ausência de periculosidade social da ação; c) reduzido grau de reprovabilidade do comportamento; d) inexpressividade da lesão jurídica.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2014)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. A assertiva enumera corretamente os quatro vetores fixados pela jurisprudência do STF (como exposto no HC 114097). Exige-se cumulativamente: a) mínima ofensividade da conduta; b) ausência de periculosidade social da ação; c) reduzido grau de reprovabilidade do comportamento; d) inexpressividade da lesão jurídica.", "E" to "A proposição é exata em toda a sua amplitude, descrevendo minuciosamente os pressupostos objetivos indispensáveis à incidência da bagatela para descaracterizar a tipicidade material.")
        ),
        Questao(
            questionId = "penal_q_4_7",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "De acordo com o entendimento pacificado no STJ e no STF, a venda de CDs e DVDs piratas é conduta atípica, devido à incidência do princípio da adequação social.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A jurisprudência brasileira superior não admite a descriminalização da venda de produtos piratas sob o pretexto de adequação social. A conduta está consubstanciada na Súmula 502 do STJ, que assenta como típica, material e formalmente, a conduta prevista no art. 184, § 2º, do CP (exposição à venda de CDs e DVDs piratas).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2013)",
            wrongAlternativesReasons = mapOf("C" to "O equívoco recai na afirmação de que existiria uma aceitação por parte dos Tribunais. As instâncias superiores entendem que os crimes de violação de direitos autorais mantêm a sua ilicitude intacta e penalmente punível.", "E" to "Gabarito Correto. A jurisprudência brasileira superior não admite a descriminalização da venda de produtos piratas sob o pretexto de adequação social. A conduta está consubstanciada na Súmula 502 do STJ, que assenta como típica, material e formalmente, a conduta prevista no art. 184, § 2º, do CP (exposição à venda de CDs e DVDs piratas).")
        ),
        Questao(
            questionId = "penal_q_4_8",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Dado o princípio da fragmentariedade, o direito penal só deve ser utilizado quando insuficientes as outras formas de controle social.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "A formulação conceitual da frase refere-se ao caráter subsidiário inerente ao princípio da intervenção mínima (o Direito Penal atua apenas quando as demais vertentes do direito falham). O princípio da fragmentariedade estipula que a tutela penal dirige-se exclusivamente aos bens jurídicos e fragmentos sociais mais relevantes.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2013)",
            wrongAlternativesReasons = mapOf("C" to "A banca tentou baralhar os examinandos trocando os conceitos entre os princípios. Utilizou a descrição clássica da intervenção mínima (caráter subsidiário) apelidando-a de fragmentariedade.", "E" to "Gabarito Correto. A formulação conceitual da frase refere-se ao caráter subsidiário inerente ao princípio da intervenção mínima (o Direito Penal atua apenas quando as demais vertentes do direito falham). O princípio da fragmentariedade estipula que a tutela penal dirige-se exclusivamente aos bens jurídicos e fragmentos sociais mais relevantes.")
        ),
        Questao(
            questionId = "penal_q_4_9",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Em consequência da fragmentariedade do direito penal, ainda que haja outras formas de sanção ou outros meios de controle social para a tutela de determinado bem jurídico, a criminalização, pelo direito penal, de condutas que invistam contra esse bem será adequada e recomendável.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Dado o caráter subsidiário (vertente da intervenção mínima) do Direito Penal, este ramo atua como 'ultima ratio'. Isto significa que o Direito Penal apenas atua perante bens jurídicos muito relevantes quando os demais ramos do Direito falham. Se as sanções alternativas são eficazes, a ação penal passa a ser inadmissível.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2015)",
            wrongAlternativesReasons = mapOf("C" to "A menção de que a criminalização seria 'adequada e recomendável' contraria de modo pleno as matrizes protetivas, visto que a intervenção do Direito Penal é invasiva e só justificada diante de insuficiência absoluta das vias extra-penais.", "E" to "Gabarito Correto. Dado o caráter subsidiário (vertente da intervenção mínima) do Direito Penal, este ramo atua como 'ultima ratio'. Isto significa que o Direito Penal apenas atua perante bens jurídicos muito relevantes quando os demais ramos do Direito falham. Se as sanções alternativas são eficazes, a ação penal passa a ser inadmissível.")
        ),
        Questao(
            questionId = "penal_q_4_10",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Depreende-se do princípio da lesividade que a autolesão, via de regra, não é punível.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "O princípio da lesividade assenta na premissa de que a relevância penal surge unicamente aquando da afetação a bens jurídicos pertencentes a terceiros. Consequentemente, o facto de lesar bens do próprio sujeito afasta qualquer ilicitude penal para a conduta (autolesão não pune).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2015)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. O princípio da lesividade assenta na premissa de que a relevância penal surge unicamente aquando da afetação a bens jurídicos pertencentes a terceiros. Consequentemente, o facto de lesar bens do próprio sujeito afasta qualquer ilicitude penal para a conduta (autolesão não pune).", "E" to "A afirmação harmoniza-se de forma perfeita com o escopo da teoria do crime, não havendo base errada.")
        ),
        Questao(
            questionId = "penal_q_4_11",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Depreende-se da aplicação do princípio da insignificância a determinado caso que a conduta em questão é formal e materialmente atípica.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Quando se reconhece a conduta como abrangida pela insignificância criminal, cessa unicamente a sua tipicidade MATERIAL (incapacidade da conduta ofender efetivamente o bem tutelado). A tipicidade FORMAL, definida pela subsunção literal do facto à previsão na lei (por exemplo, apropriação indevida), mantém-se inviolada.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2015)",
            wrongAlternativesReasons = mapOf("C" to "O item comete o erro grave de extinguir a tipicidade formal associada à ação da bagatela, ignorando que o enquadramento dogmático do preceito apenas subtrai o dano do espectro material.", "E" to "Gabarito Correto. Quando se reconhece a conduta como abrangida pela insignificância criminal, cessa unicamente a sua tipicidade MATERIAL (incapacidade da conduta ofender efetivamente o bem tutelado). A tipicidade FORMAL, definida pela subsunção literal do facto à previsão na lei (por exemplo, apropriação indevida), mantém-se inviolada.")
        ),
        Questao(
            questionId = "penal_q_4_12",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "A respeito dos princípios aplicáveis ao direito penal, assinale a opção correta.",
            alternatives = listOf(Alternative("A", "Do princípio da individualização da pena decorre a exigência de que a dosimetria obedeça ao perfil do sentenciado, não havendo correlação do referido princípio com a atividade legislativa incriminadora, isto é, com a feitura de normas penais incriminadoras."), Alternative("B", "Conforme o entendimento doutrinário dominante relativamente ao princípio da intervenção mínima, o direito penal somente deve ser aplicado quando as demais esferas de controle não se revelarem eficazes para garantir a paz social. Decorrem de tal princípio a fragmentariedade e o caráter subsidiário do direito penal."), Alternative("C", "Ao se referir ao princípio da lesividade ou ofensividade, a doutrina majoritária aponta que somente haverá infração penal se houver efetiva lesão ao bem jurídico tutelado."), Alternative("D", "Em decorrência do princípio da confiança, há presunção de legitimidade e legalidade dos atos dos órgãos oficiais de persecução penal, razão pela qual a coletividade deve guardar confiança em relação a eles."), Alternative("E", "Dado o princípio da intranscendência da pena, o condenado não pode permanecer mais tempo preso do que aquele estipulado pela sentença transitada em julgado.")),
            correctLetter = "B",
            legalBasis = "A alínea B encerra a formulação doutrinária exata do Princípio da Intervenção Mínima: consubstanciado nos aspetos de subsidiariedade (atuar perante falência de outros ramos do Direito) e da fragmentariedade (apenas sobre factos vitais à paz social).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2016)",
            wrongAlternativesReasons = mapOf("A" to "A) Errada: O princípio da individualização estende-se nas suas três fases - judicial, administrativa e legislativa. C) Errada: A ofensividade alberga também situações de mero risco/perigo, não impondo uma lesão consumada/efetiva a todo instante. D) Errada: O princípio foca-se nas reações recíprocas em sociedade e não em preceitos de validade administrativa dos órgãos punitivos. E) Errada: A intranscendência impede que as sanções ultrapassem o autor e não estabelece as balizas da temporalidade da reclusão.", "B" to "Gabarito Correto. A alínea B encerra a formulação doutrinária exata do Princípio da Intervenção Mínima: consubstanciado nos aspetos de subsidiariedade (atuar perante falência de outros ramos do Direito) e da fragmentariedade (apenas sobre factos vitais à paz social).", "C" to "A) Errada: O princípio da individualização estende-se nas suas três fases - judicial, administrativa e legislativa. C) Errada: A ofensividade alberga também situações de mero risco/perigo, não impondo uma lesão consumada/efetiva a todo instante. D) Errada: O princípio foca-se nas reações recíprocas em sociedade e não em preceitos de validade administrativa dos órgãos punitivos. E) Errada: A intranscendência impede que as sanções ultrapassem o autor e não estabelece as balizas da temporalidade da reclusão.", "D" to "A) Errada: O princípio da individualização estende-se nas suas três fases - judicial, administrativa e legislativa. C) Errada: A ofensividade alberga também situações de mero risco/perigo, não impondo uma lesão consumada/efetiva a todo instante. D) Errada: O princípio foca-se nas reações recíprocas em sociedade e não em preceitos de validade administrativa dos órgãos punitivos. E) Errada: A intranscendência impede que as sanções ultrapassem o autor e não estabelece as balizas da temporalidade da reclusão.", "E" to "A) Errada: O princípio da individualização estende-se nas suas três fases - judicial, administrativa e legislativa. C) Errada: A ofensividade alberga também situações de mero risco/perigo, não impondo uma lesão consumada/efetiva a todo instante. D) Errada: O princípio foca-se nas reações recíprocas em sociedade e não em preceitos de validade administrativa dos órgãos punitivos. E) Errada: A intranscendência impede que as sanções ultrapassem o autor e não estabelece as balizas da temporalidade da reclusão.")
        ),
        Questao(
            questionId = "penal_q_4_13",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Decorre do princípio da ofensividade a vedação ao legislador de criminalizar condutas que causem potencial lesão a bem jurídico relevante.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "O princípio da ofensividade pressupõe que as sanções recaiam quer em atos que efetivem lesões ou que criem perigo de lesão (lesões em potência) sobre o bem em análise. Não existe, deste modo, restrição que iniba o poder legislativo de tipificar ofensas pontuais não culminadas em dano.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2013)",
            wrongAlternativesReasons = mapOf("C" to "A proposição assevera erroneamente a proibição em criminalizar crimes tidos como 'de perigo', olvidando as regras de que o preceito abarca o risco da lesão (lesão potencial).", "E" to "Gabarito Correto. O princípio da ofensividade pressupõe que as sanções recaiam quer em atos que efetivem lesões ou que criem perigo de lesão (lesões em potência) sobre o bem em análise. Não existe, deste modo, restrição que iniba o poder legislativo de tipificar ofensas pontuais não culminadas em dano.")
        ),
        Questao(
            questionId = "penal_q_4_14",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "De acordo com o entendimento do STF, para a incidência do princípio da insignificância, basta que a conduta do agente tenha mínima ofensividade.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Os julgados do STF impõem como obrigatória a cumulação irrevogável de quatro parâmetros centrais, os quais têm de estar forçosamente reunidos: mínima ofensividade da conduta, nula periculosidade, reduzida reprovabilidade e lesão materialmente inexpressiva.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2013)",
            wrongAlternativesReasons = mapOf("C" to "A falácia constrói-se na preposição 'basta'. A existência isolada de apenas um dos vetores nega o deferimento do princípio despenalizador.", "E" to "Gabarito Correto. Os julgados do STF impõem como obrigatória a cumulação irrevogável de quatro parâmetros centrais, os quais têm de estar forçosamente reunidos: mínima ofensividade da conduta, nula periculosidade, reduzida reprovabilidade e lesão materialmente inexpressiva.")
        ),
        Questao(
            questionId = "penal_q_4_15",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "A respeito dos princípios do direito penal e da aplicação da lei penal no espaço e no tempo, assinale a opção correta. É permitida a criação de tipos penais por meio de medida provisória.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Por imperativo basilar exposto no princípio da reserva legal (ramificação da legalidade), as infrações punitivas no Brasil devem ser aprovadas na Assembleia legislativa através do formato exclusivo de Lei em Sentido Estrito.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2013)",
            wrongAlternativesReasons = mapOf("C" to "A afirmação admite, de forma equivocada, a figura da Medida Provisória (dispositivo unilateral presidencial). Contudo, essa via jamais preenche a condição estrita legislativa postulada pelas garantias constitucionais.", "E" to "Gabarito Correto. Por imperativo basilar exposto no princípio da reserva legal (ramificação da legalidade), as infrações punitivas no Brasil devem ser aprovadas na Assembleia legislativa através do formato exclusivo de Lei em Sentido Estrito.")
        ),
        Questao(
            questionId = "penal_q_4_16",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Considere que Manoel, penalmente imputável, tenha sequestrado uma criança com o intuito de receber certa quantia como resgate. Um mês depois, estando a vítima ainda em cativeiro, nova lei entrou em vigor, prevendo pena mais severa para o delito. Nessa situação, a lei mais gravosa não incidirá sobre a conduta de Manoel.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Tendo o crime de sequestro um perfil permanente, a continuidade da detenção estende os contornos materiais do ato ao longo do tempo. Com a Súmula 711 do Supremo Tribunal, ficou ditado que a legislação nova de tom agravante ser-lhe-á infligida, isto caso as regras se iniciem com o evento ainda inacabado (a continuidade na consumação).",
            legalArticleOrPrecedent = "Aplicação da Lei Penal • CEBRASPE (CESPE) (2013)",
            wrongAlternativesReasons = mapOf("C" to "O equívoco manifesta-se através da aplicação incorreta dos moldes de irretroatividade. Nos crimes de permanência longa (onde o delito renova-se ao instante) os ditames supervenientes graves são plenamente aceites sem colidirem com os princípios temporais em tese.", "E" to "Gabarito Correto. Tendo o crime de sequestro um perfil permanente, a continuidade da detenção estende os contornos materiais do ato ao longo do tempo. Com a Súmula 711 do Supremo Tribunal, ficou ditado que a legislação nova de tom agravante ser-lhe-á infligida, isto caso as regras se iniciem com o evento ainda inacabado (a continuidade na consumação).")
        ),
        Questao(
            questionId = "penal_q_4_17",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "A prática constante de comportamentos contrários à lei penal, ainda que insignificantes, implica a perda da característica de bagatela desses comportamentos, devendo o agente submeter- se ao direito penal, dada a reprovabilidade da conduta.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Num posicionamento mais recente (visível na deliberação HC 114.723/MG), o órgão Supremo determinou que a prática delitiva reiterada e a reincidência per si não revogam automaticamente o atributo da insignificância do objeto lesado (mormente em delitos sem cariz patrimonial severo).",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2014)",
            wrongAlternativesReasons = mapOf("C" to "O item pauta-se num enquadramento superado do qual a contumácia bloqueia na sua totalidade a incidência benéfica da lei. O quadro moderno exige exames casuísticos ponderados ao invés de regras restritivas herméticas sobre os hábitos antecedentes do indivíduo.", "E" to "Gabarito Correto. Num posicionamento mais recente (visível na deliberação HC 114.723/MG), o órgão Supremo determinou que a prática delitiva reiterada e a reincidência per si não revogam automaticamente o atributo da insignificância do objeto lesado (mormente em delitos sem cariz patrimonial severo).")
        ),
        Questao(
            questionId = "penal_q_4_18",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "Segundo a jurisprudência do STF e do STJ, a aplicação do princípio da insignificância no direito penal está condicionada ao atendimento, concomitante, dos seguintes requisitos: primariedade do agente, valor do objeto material da infração inferior a um salário mínimo, não contribuição da vítima para a deflagração da ação criminosa, ausência de violência ou grave ameaça à pessoa.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "E",
            legalBasis = "Os quatro requisitos consagrados pela ordem do STJ e STF abrigam balizas puramente objetivas na conduta: Ofensividade em escala diminuta, nulidade do perigo inerente, grau de reprovação ameno no facto executado e inexpressividade visível de danos provocados na esfera jurídica.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2013)",
            wrongAlternativesReasons = mapOf("C" to "O enunciado inventou condições excludentes inexistentes. Nem a qualificação de primário obsta à fruição, bem como o ordenamento dispensa um valor fixado inflexível em norma (como a limitação descrita de 'um salário mínimo'), constituindo exigências imaginárias que subvertem as súmulas dos tribunais.", "E" to "Gabarito Correto. Os quatro requisitos consagrados pela ordem do STJ e STF abrigam balizas puramente objetivas na conduta: Ofensividade em escala diminuta, nulidade do perigo inerente, grau de reprovação ameno no facto executado e inexpressividade visível de danos provocados na esfera jurídica.")
        ),
        Questao(
            questionId = "penal_q_4_19",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "O direito penal só deve se preocupar com a proteção dos bens jurídicos mais essenciais à vida em sociedade, constituindo a sua intervenção a ultima ratio, ou seja, tal intervenção somente será exigida quando não se fizer suficiente a proteção proporcionada pelos demais ramos do direito. Tal conceito tem relação com o princípio da",
            alternatives = listOf(Alternative("A", "anterioridade."), Alternative("B", "reserva legal."), Alternative("C", "intervenção mínima."), Alternative("D", "proporcionalidade."), Alternative("E", "intranscendência.")),
            correctLetter = "C",
            legalBasis = "O texto transcreve na perfeição as delimitações dogmáticas do princípio da intervenção mínima (traduzido como ultima ratio), impondo limites à jurisdição punitiva que recai de maneira seletiva perante falhas notórias no crivo das instâncias jurídicas não-penais.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2013)",
            wrongAlternativesReasons = mapOf("A" to "Os desvios listados abordam: A e B - Preceitos do tempo e da forma exigida (leis fixadas antes do desfecho fático e originárias do parlamento); D - Relações proporcionais sobre o castigo ditado face à culpa; E - Impossibilidade do castigo ultrapassar fisicamente os sujeitos incriminados nas suas penas de privação de direitos e/ou liberdades.", "B" to "Os desvios listados abordam: A e B - Preceitos do tempo e da forma exigida (leis fixadas antes do desfecho fático e originárias do parlamento); D - Relações proporcionais sobre o castigo ditado face à culpa; E - Impossibilidade do castigo ultrapassar fisicamente os sujeitos incriminados nas suas penas de privação de direitos e/ou liberdades.", "C" to "Gabarito Correto. O texto transcreve na perfeição as delimitações dogmáticas do princípio da intervenção mínima (traduzido como ultima ratio), impondo limites à jurisdição punitiva que recai de maneira seletiva perante falhas notórias no crivo das instâncias jurídicas não-penais.", "D" to "Os desvios listados abordam: A e B - Preceitos do tempo e da forma exigida (leis fixadas antes do desfecho fático e originárias do parlamento); D - Relações proporcionais sobre o castigo ditado face à culpa; E - Impossibilidade do castigo ultrapassar fisicamente os sujeitos incriminados nas suas penas de privação de direitos e/ou liberdades.", "E" to "Os desvios listados abordam: A e B - Preceitos do tempo e da forma exigida (leis fixadas antes do desfecho fático e originárias do parlamento); D - Relações proporcionais sobre o castigo ditado face à culpa; E - Impossibilidade do castigo ultrapassar fisicamente os sujeitos incriminados nas suas penas de privação de direitos e/ou liberdades.")
        ),
        Questao(
            questionId = "penal_q_4_20",
            phaseId = "penal_fase_4",
            disciplineId = "direito_penal",
            statement = "É inaplicável o princípio da insignificância aos crimes contra a administração pública, pois a punição do agente, nesse caso, tem o propósito de resguardar não apenas o aspecto patrimonial, mas, principalmente, a moral administrativa.",
            alternatives = listOf(Alternative("C", "Certo"), Alternative("E", "Errado")),
            correctLetter = "C",
            legalBasis = "Esta tese sustém alicerces sólidos que provêm do Supremo Tribunal de Justiça, cuja edição sumulada (Súmula 599) exclui de modo terminante o abrigo deste princípio na seara dos crimes orientados no desfavorecimento das finanças e moral públicas do Estado.",
            legalArticleOrPrecedent = "Princípios do Direito Penal • CEBRASPE (CESPE) (2012)",
            wrongAlternativesReasons = mapOf("C" to "Gabarito Correto. Esta tese sustém alicerces sólidos que provêm do Supremo Tribunal de Justiça, cuja edição sumulada (Súmula 599) exclui de modo terminante o abrigo deste princípio na seara dos crimes orientados no desfavorecimento das finanças e moral públicas do Estado.", "E" to "Em boa verdade não subsistem deficiências na afirmação, encontrando correspondência plena sobre os propósitos de punição da violação funcional - não sendo estes restritos a avaliações pecuniárias irrelevantes face ao desvalor provocado no corpo de valores das administrações (excecionado amiúde o caso dos descaminhos tributários).")
        ),
    )
}
