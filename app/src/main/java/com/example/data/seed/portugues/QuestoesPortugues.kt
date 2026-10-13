package com.example.data.seed.portugues

import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesPortugues {

    fun getPhases(): List<PhaseEntity> = listOf(
        PhaseEntity(
            id = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            phaseNumber = 1,
            title = "Fase 01: Fonética, Acentuação e Ortografia Básica",
            subtitle = "20 Questões • Padrão Policial",
            focusDescription = "Oxítonas, Monossílabos, Regras de Hiato, Dígrafos e Ortografia Geral",
            requiredScorePercent = 70,
            isUnlocked = true
        ),
        PhaseEntity(
            id = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            phaseNumber = 2,
            title = "Fase 02: Hífen, Prosódia e Regras Especiais da Nova Ortografia",
            subtitle = "20 Questões • Padrão Policial",
            focusDescription = "Prefixação, Hífen com H/R/S, Dupla Prosódia, Proparoxítonas e Sufixos",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
        PhaseEntity(
            id = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            phaseNumber = 3,
            title = "Fase 03: Semântica, Parônimos, Acentos Diferenciais e Siglas",
            subtitle = "20 Questões • Padrão Policial",
            focusDescription = "Trás vs Traz, Porquês, Hífen Avançado, Acentos Diferenciais e Siglação",
            requiredScorePercent = 70,
            isUnlocked = false
        ),
        PhaseEntity(
            id = "portugues_fase_4",
            disciplineId = "lingua_portuguesa",
            phaseNumber = 4,
            title = "Fase 04: Bateria de Provas Policiais (Cebraspe / IBGE / TRE)",
            subtitle = "5 Questões de Elite • Futuro Policial",
            focusDescription = "Questões de bancas examinadoras policiais sobre Ortografia e Hífen",
            requiredScorePercent = 70,
            isUnlocked = false
        )
    )

    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "port_q1",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a alternativa em que todas as palavras são acentuadas graficamente pela mesma regra aplicável a 'sofá' e 'também':",
            alternatives = listOf(
                Alternative("A", "Céu, dói, réis."),
                Alternative("B", "Fácil, tórax, júri."),
                Alternative("C", "Gambá, refém, jiló."),
                Alternative("D", "História, série, médio."),
                Alternative("E", "Saúde, saída, faísca.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A norma ortográfica estipula que se acentuam as palavras oxítonas terminadas em A, E, O, Em e Ens. Os vocábulos 'gambá', 'refém' e 'jiló' encaixam-se perfeitamente nesta classificação, à semelhança de 'sofá' e 'também'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As restantes opções contêm palavras monossilábicas (Céu), paroxítonas (Fácil, História) ou enquadradas na regra do hiato (Saúde), estando assim sujeitas a preceitos de acentuação distintos.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q2",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "A palavra 'dói' recebe acento gráfico. Qual das palavras abaixo obedece rigorosamente à mesma regra de acentuação?",
            alternatives = listOf(
                Alternative("A", "Herói."),
                Alternative("B", "Anzóis."),
                Alternative("C", "Céu."),
                Alternative("D", "Papéis."),
                Alternative("E", "Troféu.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A palavra 'dói' é um monossílabo tónico terminado em ditongo aberto ('ói'), tal como o vocábulo 'céu' (monossílabo terminado no ditongo 'éu').",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Apesar de possuírem ditongos abertos e acentos, as palavras 'herói', 'anzóis', 'papéis' e 'troféu' são classificadas morfologicamente como oxítonas (possuem mais de uma sílaba), pertencendo a uma regra gramatical diferente daquela que rege os monossílabos.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q3",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Na palavra 'tempo', as letras 'em' formam um dígrafo nasal. Assinale a opção que contém um vocábulo em que ocorre DITONGO nasal e não dígrafo:",
            alternatives = listOf(
                Alternative("A", "Vento."),
                Alternative("B", "Lindo."),
                Alternative("C", "Falam."),
                Alternative("D", "Ombro."),
                Alternative("E", "Tumba.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O vocábulo 'falam' termina em 'am', o que representa foneticamente dois sons vocálicos pronunciados como 'AU' no final da palavra, constituindo um ditongo nasal.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Nas restantes palavras (vento, lindo, ombro e tumba), as letras 'em', 'in', 'om' e 'um' surgem no interior da palavra, antecedendo outra sílaba, e formam um dígrafo nasal (representando apenas um fonema/som).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q4",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Segundo a regra geral de uso do hífen, como se grafa corretamente a união do prefixo 'anti' com a palavra 'inflamatório'?",
            alternatives = listOf(
                Alternative("A", "Antiinflamatório."),
                Alternative("B", "Anti-inflamatório."),
                Alternative("C", "Antiflamatório."),
                Alternative("D", "Anti-inflamatorio."),
                Alternative("E", "Ant-inflamatório.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A regra geral da língua portuguesa determina que se emprega o hífen para separar vogais idênticas, justificando assim a grafia 'anti-inflamatório'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A junção direta 'antiinflamatório' constitui um erro face às diretrizes do Acordo Ortográfico. Da mesma forma, suprimir uma das vogais resultaria numa palavra incorreta.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q5",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Qual a grafia correta da união do prefixo 'sub' com a palavra 'reitor'?",
            alternatives = listOf(
                Alternative("A", "Subreitor."),
                Alternative("B", "Surreitor."),
                Alternative("C", "Sub-reitor."),
                Alternative("D", "Subrreitor."),
                Alternative("E", "Su-reitor.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O normativo ortográfico estipula que, quando se utilizam os prefixos 'sub' e 'sob' seguidos de uma palavra iniciada por 'R' ou 'B', o uso do hífen passa a ser absolutamente obrigatório (ex: sub-reitor, sub-região).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Não existe neste prefixo a regra de dobrar a consoante (subrreitor) nem a aglutinação direta (subreitor), sendo o traço de união indispensável nestes casos específicos.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q6",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Por que razão a palavra 'pesquisar' escreve-se com 'S' e a palavra 'aterrorizar' com 'Z'?",
            alternatives = listOf(
                Alternative("A", "Porque 'pesquisar' é um verbo de ação e 'aterrorizar' é um verbo de estado."),
                Alternative("B", "Porque ambas derivam de substantivos abstratos sem qualquer consoante sibilante na raiz."),
                Alternative("C", "Porque a origem etimológica de 'terror' é latina e a de 'pesquisa' é grega."),
                Alternative("D", "Porque a palavra primitiva 'pesquisa' já possui 'S', recebendo o sufixo '-ar', enquanto 'terror' não possui 'S', recebendo o sufixo '-izar'."),
                Alternative("E", "O uso da letra é meramente facultativo na língua portuguesa.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. A norma morfológica determina que os verbos terminados em '-isar' mantêm o 'S' quando a palavra primitiva já possuir essa mesma letra (pesquisa = pesquisar). Quando a palavra primitiva não possuir 'S' (como terror), grafam-se com a letra 'Z' proveniente do sufixo '-izar'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A escolha entre 'S' e 'Z' não depende da função do verbo ou da origem clássica, sendo estritamente governada pela presença (ou ausência) da letra 'S' no vocábulo de base.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q7",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "A palavra 'limpeza' grafa-se com 'Z'. Qual é a justificação morfológica oficial para esta regra?",
            alternatives = listOf(
                Alternative("A", "Trata-se de um substantivo concreto derivado de um verbo."),
                Alternative("B", "É um substantivo abstrato proveniente de um adjetivo, indicando a existência de uma qualidade."),
                Alternative("C", "É uma palavra de origem africana, tal como os vocábulos grafados com 'J'."),
                Alternative("D", "Constitui uma exceção à regra dos verbos terminados em '-isar'."),
                Alternative("E", "Deriva de um vocábulo primitivo que já possuía a letra 'Z' na sua raiz.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A regra gramatical prevê que os substantivos abstratos derivados de adjetivos e que indicam a existência de uma qualidade (como limpo gerando limpeza) devem ser obrigatoriamente grafados com o sufixo '-eza'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Palavras terminadas em '-ês' e '-esa' com letra 'S' destinam-se unicamente a indicar nacionalidades (português), títulos (duquesa) ou nomes próprios. Substantivos referentes a qualidades exigem invariavelmente a letra 'Z'.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q8",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "A regra dita que as palavras terminadas em '-gem' se escrevem com 'G'. Qual das palavras abaixo constitui uma exceção clássica e escreve-se com 'J'?",
            alternatives = listOf(
                Alternative("A", "Coragem."),
                Alternative("B", "Ferrugem."),
                Alternative("C", "Pajem."),
                Alternative("D", "Personagem."),
                Alternative("E", "Penugem.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. Os vocábulos 'pajem' e 'lambujem' assumem o papel de exceções clássicas a esta regra fonética, sendo obrigatoriamente escritos com a letra 'J'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "O normativo padrão define que termos finalizados em '-gem' se escrevem com 'G', abarcando palavras estruturais como coragem, ferrugem, personagem e penugem.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q9",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "A norma ortográfica dita o uso da letra 'X' após a sílaba inicial 'mex-'. Assinale a principal exceção a esta regra (grafada com 'CH'):",
            alternatives = listOf(
                Alternative("A", "Mexilhão."),
                Alternative("B", "Mexerico."),
                Alternative("C", "Mexerica."),
                Alternative("D", "Mecha."),
                Alternative("E", "Mexido.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. A palavra 'mecha' (frequentemente associada a madeixas de cabelo) constitui, a par da palavra 'enchova', a principal e mais cobrada exceção ortográfica a esta norma.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Todas as outras alternativas enumeradas (mexilhão, mexerico, mexerica, mexido) respeitam escrupulosamente a regra geral e grafam-se com a letra 'X'.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q10",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a frase com o uso gramaticalmente CORRETO da expressão 'por que':",
            alternatives = listOf(
                Alternative("A", "Fui aprovado por que estudei intensamente."),
                Alternative("B", "Não sei por que você se foi sem avisar."),
                Alternative("C", "Estude bastante, por que a prova vai ser muito difícil."),
                Alternative("D", "Você está rindo de por que motivo oculto?"),
                Alternative("E", "O por que de tudo isto acontecer ainda é um mistério impenetrável.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A expressão 'por que' (separada e sem acento) é aplicada em frases interrogativas indiretas (sem ponto de interrogação), possuindo o significado de 'por qual motivo'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Na alternativa E exige-se o substantivo 'porquê' com artigo. Nas alternativas A e C exige-se a conjunção explicativa e causal 'porque' (junto e sem acento). Na alternativa D, a formulação interrogativa está deturpada pelas próprias regras de sintaxe da língua.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q11",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Preencha corretamente as lacunas: 'Chegaremos ao destino daqui ___ 15 minutos. ___ dias em que sinto muita falta daquele lugar.'",
            alternatives = listOf(
                Alternative("A", "há / Há"),
                Alternative("B", "a / Há"),
                Alternative("C", "a / A"),
                Alternative("D", "há / A"),
                Alternative("E", "à / Há")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A preposição 'a' deve ser empregue para exprimir uma ideia de distância física ou tempo futuro (daqui a 15 minutos). A forma verbal 'Há' traduz o sentido de existir ou descreve um lapso de tempo passado (Há dias em que sinto falta).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A inversão de ordem ou o uso do acento grave (crase) em 'à' violam as conceções semânticas de distância (preposição simples) e existência (verbo impessoal).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q12",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Na frase 'Não acho nada ___ deste filme; no entanto, sei que este filme é bom ___!', as lacunas devem ser preenchidas respetivamente por:",
            alternatives = listOf(
                Alternative("A", "demais / demais"),
                Alternative("B", "de mais / de mais"),
                Alternative("C", "de mais / demais"),
                Alternative("D", "demais / de mais"),
                Alternative("E", "d'mais / de mais")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A locução 'de mais' (separada) representa o oposto semântico de 'de menos' (nada de mais). O vocábulo 'demais' (junto) funciona como advérbio com o significado de 'muito' ou para referir 'o restante' (bom demais).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "O preenchimento homogéneo das lacunas (ambas com 'demais' ou ambas com 'de mais') incorre em erro interpretativo, pois as expressões cumprem papéis sintáticos e lexicais opostos na frase em questão.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q13",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Qual das frases utiliza de forma EQUIVOCADA a locução 'ao invés de' (devendo o autor ter usado 'em vez de')?",
            alternatives = listOf(
                Alternative("A", "Ao invés de subir para o sótão, desceu para a cave."),
                Alternative("B", "Ao invés de chorar copiosamente, sorriu para a multidão."),
                Alternative("C", "Ao invés de comer peixe ao almoço, comeu carne de frango."),
                Alternative("D", "Ao invés de avançar no terreno, a tropa recuou rapidamente."),
                Alternative("E", "Ao invés de virar à direita, virou imediatamente à esquerda.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está incorreta. A expressão 'ao invés de' destina-se apenas a ações caracterizadas por antónimos ou reações opostas (fazer o inverso). Peixe e frango não são opostos polares, pelo que a locução adequada seria 'em vez de' (uma coisa no lugar de outra).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As restantes frases (subir/descer, chorar/sorrir, avançar/recuar, direita/esquerda) exploram oposições diretas e absolutas, enquadrando-se perfeitamente no domínio do uso de 'ao invés de'.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q14",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Sabendo que verbos terminados em '-gredir' geram derivados com 'SS', como se grafam corretamente os substantivos derivados de 'progredir' e 'transgredir'?",
            alternatives = listOf(
                Alternative("A", "Progreção e transgreção."),
                Alternative("B", "Progreção e transgressor."),
                Alternative("C", "Progresso e transgressor."),
                Alternative("D", "Progressão e transgreção."),
                Alternative("E", "Progreso e transgresor.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A ortografia da língua portuguesa estabelece que os vocábulos derivados de verbos terminados em '-gredir' (agredir, progredir) devem ser grafados unicamente com a terminação '-gress-' (originando palavras como agressão, progresso e transgressor).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "O uso de 'ç' ou 's' simples na escrita destas palavras provenientes de verbos terminados em '-gredir' constitui um erro crasso nas normas morfológicas, devendo os termos manter o dígrafo 'ss'.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q15",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Por que motivo a palavra 'Estado', na frase 'O Estado deve garantir a segurança pública', escreve-se obrigatoriamente com letra maiúscula inicial?",
            alternatives = listOf(
                Alternative("A", "Porque o termo atua como um logradouro público ou morada."),
                Alternative("B", "Porque marca a particularidade e notoriedade da palavra com o sentido de Nação, em oposição às unidades federativas comuns."),
                Alternative("C", "Porque todas as palavras derivadas de verbos de ligação exigem maiúscula."),
                Alternative("D", "Porque a expressão se refere a uma data festiva ou solenidade cívica."),
                Alternative("E", "Porque se trata do título de um livro ou obra célebre no âmbito da segurança.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. O uso das letras maiúsculas em nomes comuns ocorre quando estes são individualizados, distinguindo a palavra 'Estado' (com significado de Nação) de 'estados' (não específicos, assumidos apenas como divisões regionais).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Esta aplicação do vocábulo não descreve logradouros, obras ou solenidades (entidades que também requerem inicial maiúscula, mas num contexto manifestamente diferente).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q16",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "O Manual de Redação estipula regras claras para o plural de siglas. Como se escreve o plural correto das siglas CPF e UPP?",
            alternatives = listOf(
                Alternative("A", "CPF's e UPP's."),
                Alternative("B", "CPFs e UPPs."),
                Alternative("C", "CPFS e UPPS."),
                Alternative("D", "Cpfs e Upps."),
                Alternative("E", "CPFes e UPPes.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A regra ortográfica dita expressamente que a pluralização destas siglas se realiza apenas com o acréscimo de um simples 's' minúsculo no fim do conjunto de letras.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Qualquer adição de apóstrofo (CPF's) ou a conversão de toda a sigla para caracteres de caixa mista (Cpfs) encontra-se em divergência direta com o acordo normativo ortográfico atual.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q17",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Preencha as lacunas corretamente com os termos adequados: 'Espero sinceramente que eles ___ amanhã e que a ___ corra pelo melhor.'",
            alternatives = listOf(
                Alternative("A", "viagem / viajem."),
                Alternative("B", "viajem / viajem."),
                Alternative("C", "viajem / viagem."),
                Alternative("D", "viagem / viagem."),
                Alternative("E", "viagém / viajem.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A forma 'viajem' com 'J' é a conjugação do verbo viajar (presente do conjuntivo). Já a palavra 'viagem' escrita com 'G' desempenha a função puramente de substantivo.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As regras determinam que as palavras terminadas em '-gem' se escrevem com 'G' (como coragem e viagem). No entanto, os verbos que terminam em '-jar' (como viajar) mantêm o 'J' em toda a sua conjugação, pelo que a construção da frase exige primeiro o verbo (viajem) e depois o substantivo (viagem).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q18",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Qual é a grafia correta dos verbos 'crer' e 'ler' flexionados na terceira pessoa do plural do presente do indicativo, após a entrada em vigor da nova ortografia?",
            alternatives = listOf(
                Alternative("A", "Crêem e Lêem."),
                Alternative("B", "Creêm e Leêm."),
                Alternative("C", "Créem e Léem."),
                Alternative("D", "Creem e Leem."),
                Alternative("E", "Creeim e Leeim.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. A nova lei ortográfica consagrou que os hiatos duplos, tais como 'eem' e 'oo(s)' (presentes em vocábulos como creem, veem, leem e enjoo), deixaram em absoluto de ser acentuados graficamente.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A manutenção do acento circunflexo (quer na primeira quer na segunda vogal repetida) constitui atualmente um erro derivado da antiga ortografia, hoje abolida.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q19",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "As palavras 'pé' e 'café' recebem acento gráfico. É correto afirmar que ambas são acentuadas pelas mesmas regras ortográficas?",
            alternatives = listOf(
                Alternative("A", "Sim, ambas são justificadas por terminarem na vogal tónica 'E'."),
                Alternative("B", "Sim, ambas são enquadradas na norma geral das oxítonas."),
                Alternative("C", "Não, pois 'pé' é acentuada como monossílabo tónico e 'café' como oxítona."),
                Alternative("D", "Não, pois 'pé' obedece à regra do hiato e 'café' à regra das paroxítonas."),
                Alternative("E", "Sim, porque ambas representam exceções ligadas à formação de ditongos abertos.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A palavra 'pé' detém apenas uma sílaba, recebendo acento por obediência direta à regra dos monossílabos tónicos terminados em A, E ou O. A palavra 'café' contém duas sílabas, sendo acentuada pela regra geral das oxítonas terminadas em A, E ou O.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Duas palavras que possuam diferentes classificações em relação à localização da sílaba tónica (monossílabo vs oxítona) jamais podem ser consideradas como justificadas pela mesma regra ortográfica formal.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q20",
            phaseId = "portugues_fase_1",
            disciplineId = "lingua_portuguesa",
            statement = "Na distinção ortográfica e semântica entre 'trás' e 'traz', como devem ser preenchidas as lacunas da frase: 'O novo funcionário nunca ___ o material de segurança e fica sempre para ___ nas missões'?",
            alternatives = listOf(
                Alternative("A", "trás / trás"),
                Alternative("B", "trás / traz"),
                Alternative("C", "traz / trás"),
                Alternative("D", "traz / traz"),
                Alternative("E", "traz / traz-lhe")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O vocábulo 'traz' (escrito com Z) corresponde à conjugação natural do verbo trazer, indicando a ação de transportar (ele traz). O termo 'trás' (escrito com S e acento agudo) assume a função de advérbio e expressa a direção de lugar ou posição retaguarda (fica para trás).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Trocar o verbo pelo advérbio inviabiliza a coerência frásica e constitui um erro muito frequente de paronímia, passível de penalização em contexto de prova.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q21",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Sobre a palavra 'comprava', podemos afirmar corretamente que:",
            alternatives = listOf(
                Alternative("A", "apresenta dois dígrafos."),
                Alternative("B", "é proparoxítona."),
                Alternative("C", "tem o mesmo número de letras e fonemas."),
                Alternative("D", "apresenta encontro consonantal e dígrafo vocálico."),
                Alternative("E", "não possui encontros consonantais.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. Na palavra 'comprava' (Com-pra-va), existe o encontro consonantal 'PR' e o dígrafo vocálico 'OM'. O dígrafo apresenta duas letras ('o' e 'm') que representam apenas um fonema (som nasal).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A palavra possui 8 letras, mas apenas 7 fonemas devido ao dígrafo 'OM'. Sendo classificada como paroxítona, excluem-se as hipóteses de ter o mesmo número de letras e fonemas, ser proparoxítona ou não ter encontros consonantais.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q22",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a palavra que apresenta um ditongo decrescente na sua sílaba tónica ou átona:",
            alternatives = listOf(
                Alternative("A", "História."),
                Alternative("B", "Série."),
                Alternative("C", "Água."),
                Alternative("D", "Saudade."),
                Alternative("E", "Médio.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. Na palavra 'saudade', ocorre um ditongo decrescente, pois temos primeiro a vogal forte 'a' seguida da semivogal fraca 'u'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Nas restantes alternativas ('história', 'série', 'água', 'médio'), ocorrem ditongos crescentes, nos quais a semivogal fraca antecede a vogal forte (por exemplo, a terminação '-ia' ou '-io').",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q23",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Em qual das palavras abaixo a terminação nasal representa um 'ditongo nasal' (dois sons) e não um 'dígrafo nasal' (um único som)?",
            alternatives = listOf(
                Alternative("A", "Campo."),
                Alternative("B", "Tempo."),
                Alternative("C", "Falam."),
                Alternative("D", "Limbo."),
                Alternative("E", "Tumba.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O vocábulo 'falam' termina em 'am', o que representa dois sons vocálicos (ditongo nasal) pronunciados como 'AU' no final da palavra.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Nas restantes palavras ('campo', 'tempo', 'limbo', 'tumba'), as letras 'am', 'em', 'im' e 'um' antecedem outra sílaba e formam um dígrafo nasal, representando apenas um som vocálico nasal.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q24",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "As palavras 'três' e 'até' são acentuadas graficamente por causa de regras diferentes. Assinale a justificativa correta:",
            alternatives = listOf(
                Alternative("A", "Ambas são palavras oxítonas terminadas em 'E'."),
                Alternative("B", "'Três' é monossílabo tónico; 'até' é oxítona."),
                Alternative("C", "Ambas são justificadas pela regra do hiato tónico."),
                Alternative("D", "'Três' é paroxítona terminada em 'S'; 'até' é oxítona."),
                Alternative("E", "'Três' recebe acento diferencial; 'até' é oxítona.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A palavra 'três' recebe acento gráfico por ser um monossílabo tónico terminado em 'E'. Por outro lado, 'até' é acentuada por ser uma palavra oxítona terminada em 'E'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Palavras que não partilham a mesma classificação tónica não são acentuadas pela mesma regra, pelo que 'três' e 'até' têm justificações gramaticais completamente distintas e não integram a mesma norma.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q25",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Segundo o Acordo Ortográfico, as chamadas 'proparoxítonas aparentes' são palavras que terminam em sequências vocálicas átonas. Qual palavra abaixo se encaixa nesta definição?",
            alternatives = listOf(
                Alternative("A", "Álibi."),
                Alternative("B", "Glória."),
                Alternative("C", "Lâmpada."),
                Alternative("D", "Fácil."),
                Alternative("E", "Vândalo.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. O Acordo Ortográfico prevê as chamadas 'proparoxítonas aparentes', que são palavras (como 'glória') que terminam em sequências vocálicas átonas (como '-ia') praticamente consideradas como ditongos crescentes.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As palavras 'álibi', 'lâmpada' e 'vândalo' são exemplos de proparoxítonas clássicas ou puras. A palavra 'fácil' classifica-se como uma paroxítona terminada em 'L'.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q26",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Qual das palavras abaixo NÃO é acentuada por constituir uma exceção muito específica à regra geral do hiato?",
            alternatives = listOf(
                Alternative("A", "Faísca."),
                Alternative("B", "Saúde."),
                Alternative("C", "Moinho."),
                Alternative("D", "Saúva."),
                Alternative("E", "Balaústre.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A regra excecional dita que o hiato seguido do dígrafo 'nh' na sílaba seguinte não deve ser acentuado (como em 'moinho', 'rainha' e 'bainha').",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As palavras 'faísca', 'saúde', 'saúva' e 'balaústre' seguem a regra principal que manda acentuar o 'I' ou 'U' tónico quando este se encontra sozinho na sílaba ou seguido apenas da letra 'S', formando hiato com a sílaba anterior.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q27",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "A palavra 'Piauí' mantém o acento agudo na letra 'i' após um ditongo, ao contrário da palavra 'feiura' (que perdeu o acento). Por que razão isto ocorre sob a ótica da nova ortografia?",
            alternatives = listOf(
                Alternative("A", "A exceção que retira o acento após ditongo aplica-se apenas às paroxítonas; nas oxítonas o acento permanece."),
                Alternative("B", "Porque 'Piauí' é uma palavra de origem indígena e não se sujeita ao Acordo Ortográfico."),
                Alternative("C", "Porque a palavra 'Piauí' é classificada como uma proparoxítona aparente."),
                Alternative("D", "O acento em 'Piauí' é facultativo, enquanto em 'feiura' a sua remoção foi mandatória."),
                Alternative("E", "Porque o ditongo em 'Piauí' é classificado foneticamente como um ditongo nasal.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa A está correta. A exceção que retira o acento do 'u' ou 'i' tónico após ditongo aplica-se exclusivamente às palavras paroxítonas (como 'feiura' e 'baiuca'). Se a palavra for oxítona (sílaba tónica no final), como 'Piauí' e 'teiú', o acento mantém-se obrigatoriamente.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Não existem justificações relacionadas com a origem da palavra, opcionalidade do acento ou nasalidade do ditongo. A regra baseia-se unicamente na posição da sílaba tónica (paroxítona vs oxítona).",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q28",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Algumas palavras na língua portuguesa admitem 'dupla prosódia', isto é, duas pronúncias e grafias corretas em simultâneo. Assinale a alternativa que NÃO apresenta um caso de dupla prosódia oficial:",
            alternatives = listOf(
                Alternative("A", "Acróbata / acrobata."),
                Alternative("B", "Zângão / zangão."),
                Alternative("C", "Projétil / projetil."),
                Alternative("D", "Rubrica / rúbrica."),
                Alternative("E", "Hieróglifo / hieroglifo.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. A palavra 'rubrica' é obrigatoriamente paroxítona (ru-bri-ca), não existindo a dupla prosódia 'rúbrica', que constitui um erro comum de acentuação e pronúncia.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "O texto documenta claramente que as palavras 'acróbata/acrobata', 'zângão/zangão', 'projétil/projetil' e 'hieróglifo/hieroglifo' admitem dupla prosódia e mantêm a sua grafia correta em ambas as formas consoante a pronúncia adotada.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q29",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Qual das palavras abaixo possui um acento diferencial considerado FACULTATIVO pela nova ortografia?",
            alternatives = listOf(
                Alternative("A", "Pôde (pretérito perfeito)."),
                Alternative("B", "Pôr (verbo)."),
                Alternative("C", "Têm (plural)."),
                Alternative("D", "Fôrma (objeto)."),
                Alternative("E", "Vêm (plural).")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. Segundo a ortografia oficial, existe acento diferencial facultativo nas palavras forma/fôrma (objeto), permitindo ambas as formas na escrita corrente.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Os acentos nos verbos 'pôde' (pretérito), 'pôr' (verbo) e nos plurais 'têm' e 'vêm' constituem regras restritas e obrigatórias que se mantiveram inalteradas após a implementação do Novo Acordo Ortográfico.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q30",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Com a utilização dos prefixos 'sub' e 'sob', o uso do hífen passa a ser obrigatório diante de palavras iniciadas exclusivamente por quais letras?",
            alternatives = listOf(
                Alternative("A", "Vogais."),
                Alternative("B", "H ou S."),
                Alternative("C", "R ou B."),
                Alternative("D", "L ou M."),
                Alternative("E", "Consoantes iguais.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O Acordo Ortográfico estipula que, com os prefixos 'sub' e 'sob', deve utilizar-se hífen antes de palavras iniciadas pela letra 'R' ou 'B' (como em sub-região, sub-raça e sub-reitor).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As restantes letras propostas (vogais, L, M, S) não provocam a inserção obrigatória do hífen em prefixos terminados em 'sub' ou 'sob', exceto a letra 'H' que é regida por uma norma universal.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q31",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a palavra cuja grafia aglutinada com os prefixos 'vice' ou 'ex' está INCORRETA:",
            alternatives = listOf(
                Alternative("A", "Vice-presidente."),
                Alternative("B", "Ex-presidente."),
                Alternative("C", "Vice-rei."),
                Alternative("D", "Vicerrei."),
                Alternative("E", "Ex-aluno.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. A palavra 'Vicerrei' (unida) está escrita de forma incorreta. A regra estabelece que, com os prefixos 'recém', 'além', 'aquém', 'sem', 'ex' e 'vice', há sempre o uso obrigatório de hífen.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A forma correta da locução seria 'vice-rei', à semelhança de 'vice-presidente', 'ex-presidente' e 'ex-aluno', que estão redigidas com o hífen devidamente colocado e em conformidade com as exigências ortográficas.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q32",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Em relação ao uso normativo do hífen, por que razão palavras como 'bem-te-vi', 'erva-doce' e 'pimenta-do-reino' continuam a ser grafadas com separação após o Novo Acordo Ortográfico?",
            alternatives = listOf(
                Alternative("A", "Porque são caracterizadas por compostos unidos por preposições."),
                Alternative("B", "Porque se tratam de designações consagradas de espécies botânicas e zoológicas."),
                Alternative("C", "Porque os falantes perderam completamente a noção de composição das palavras."),
                Alternative("D", "Porque apresentam a repetição rítmica de radicais idênticos."),
                Alternative("E", "Porque integram advérbios de intensidade na sua formação.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. O Novo Acordo Ortográfico manteve o uso do hífen de forma excecional nas palavras compostas que designam espécies botânicas e zoológicas, tais como 'bem-te-vi', 'erva-doce' e 'pimenta-do-reino'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Regra geral, não se usa hífen entre palavras ligadas por preposições (como 'mão de obra') nem naquelas que perderam a noção de composição (como 'girassol' ou 'mandachuva'). As plantas e animais mantêm o hífen para preservar o seu significado particular.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q33",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Os substantivos abstratos correspondentes a verbos derivados do verbo 'ter' (como manter, deter e reter) são grafados corretamente com que terminação?",
            alternatives = listOf(
                Alternative("A", "-tenssão."),
                Alternative("B", "-tenção."),
                Alternative("C", "-tensão."),
                Alternative("D", "-temção."),
                Alternative("E", "-tenessão.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A regra ortográfica dita que se escrevem com a terminação '-tenção' os substantivos que correspondem a verbos derivados do verbo 'ter'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Como exemplos práticos da aplicação desta regra, temos: manter gera 'manutenção', reter gera 'retenção' e deter gera 'detenção'. As restantes terminações (como -tenssão ou -tensão) não têm validade gramatical nestes derivados específicos.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q34",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "A palavra 'imersão' é escrita com a letra 'S'. Qual é a regra morfológica que justifica obrigatoriamente esta grafia?",
            alternatives = listOf(
                Alternative("A", "Escrevem-se com 'S' as palavras derivadas de verbos terminados em -erter, -ertir e -ergir."),
                Alternative("B", "Escrevem-se com 'S' os substantivos derivados de ações terminadas em -to, -tor e -tivo."),
                Alternative("C", "Escrevem-se com 'S' as palavras derivadas de verbos terminados exclusivamente em -ceder."),
                Alternative("D", "Escrevem-se com 'S' os vocábulos derivados de verbos terminados em -primir."),
                Alternative("E", "Escrevem-se com 'S' as palavras resultantes de verbos de conjugação terminada em -pelir.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa A está correta. A regra gramatical prevê expressamente que se escrevem com a letra 'S' as palavras derivadas de verbos terminados em '-erter', '-ertir' e '-ergir'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "É sob esta norma que verbos como 'imergir' e 'converter' originam substantivos grafados com a consoante 'S' (imersão e conversão, respetivamente). Os verbos finalizados em '-ceder' originam palavras com '-cess' (excesso), enquanto verbos com '-to', '-tor' formam palavras com '-ção'.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q35",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "As palavras finalizadas em -ágio, -égio, -ígio, -ógio, -úgio e -gem são, por regra, grafadas com a letra 'G'. Qual das opções abaixo constitui uma EXCEÇÃO e escreve-se com 'J'?",
            alternatives = listOf(
                Alternative("A", "Ferrugem."),
                Alternative("B", "Coragem."),
                Alternative("C", "Refúgio."),
                Alternative("D", "Pajem."),
                Alternative("E", "Privilégio.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. As palavras 'pajem' e 'lambujem' são exceções clássicas à regra fonética em questão e grafam-se com a letra 'J'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A norma oficial estabelece que os termos que finalizam em -ágio, -égio, -ígio, -ógio, -úgio e -gem devem ser invariavelmente grafados com 'G', abrangendo palavras comuns como refúgio, privilégio, ferrugem e coragem.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q36",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "As palavras 'enxada' e 'enchente' iniciam com o prefixo 'en-', mas uma emprega a letra 'X' e a outra o dígrafo 'CH'. Porquê?",
            alternatives = listOf(
                Alternative("A", "Porque 'enxada' é uma palavra de origem estrangeira e 'enchente' deriva do vernáculo."),
                Alternative("B", "A regra dita o uso de X após 'en-', no entanto, 'enchente' deriva da palavra 'cheio' (que tem CH), mantendo a grafia primitiva."),
                Alternative("C", "Porque 'enchente' é um substantivo abstrato que exige o uso de CH por convenção."),
                Alternative("D", "A palavra 'enchente' constitui uma gralha ortográfica consagrada pelo uso que o Acordo tolerou."),
                Alternative("E", "O uso é optativo e poderia grafar-se 'enxente' sem perda de correção.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A palavra 'enchente' é derivada do vocábulo primitivo 'cheio'. Por conseguinte, a palavra derivada preserva as letras estruturais da palavra de origem, mantendo-se inalterado o uso do 'CH'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Embora a regra geral dite imperativamente a utilização da letra 'X' em vocábulos iniciados pela sílaba 'enx-' (como 'enxada' e 'enxerto'), as palavras com raízes que já possuem 'CH' constituem exceções perfeitamente lógicas na evolução da língua.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q37",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "O uso de letras iniciais maiúsculas na expressão 'A Morte' (assumida como uma entidade, e não como um simples evento final) justifica-se gramaticalmente por se tratar de:",
            alternatives = listOf(
                Alternative("A", "Um logradouro público ou área geográfica de grande escala."),
                Alternative("B", "Um evento solene consagrado por comemorações ou rituais oficiais."),
                Alternative("C", "Um nome comum quando é alvo de um processo de personificação ou individualização."),
                Alternative("D", "O título autônomo de uma tese, filme, artigo ou peça teatral célebre."),
                Alternative("E", "Um pronome de tratamento histórico adotado em épocas clássicas.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O uso da letra maiúscula justifica-se plenamente nos nomes comuns sempre que estes são personificados ou assumidos como um ser individualizado, facto aplicável à entidade 'A Morte'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As palavras em análise não constituem logradouros, pronomes de tratamento ou títulos de obras, casos esses que também exigiriam a letra inicial maiúscula com base em pressupostos ortográficos totalmente distintos.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q38",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Segundo as regras de siglação, algumas siglas apresentam letras maiúsculas e minúsculas 'misturadas' porque se consolidaram na língua como exceções. Assinale o grupo que ostenta corretamente estes exemplos:",
            alternatives = listOf(
                Alternative("A", "ONU, USP, PUC."),
                Alternative("B", "UnB, CNPq, EsSA."),
                Alternative("C", "Uerj, Detran, Masp."),
                Alternative("D", "BNDES, ICMS."),
                Alternative("E", "Detran, PM, BB.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. Apesar de a regra geral indicar que as siglas com até três letras sejam totalmente grafadas em maiúsculas (ou que acrónimos compridos tenham apenas a inicial em maiúscula), existem exceções consagradas de forma definitiva na língua.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Siglas mistas como 'UnB', 'CNPq', 'EsSA' e 'EEAr' apresentam intencionalmente uma combinação de letras maiúsculas e minúsculas. As restantes opções apenas contêm siglas que obedecem à regra de padronização geral (totalmente maiúsculas ou, em caso de acrónimo longo, só a inicial maiúscula).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q39",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a frase que emprega de forma gramaticalmente irrefutável e correta a expressão 'a par' ou 'ao par':",
            alternatives = listOf(
                Alternative("A", "Gostaria de ficar ao par de todos os acontecimentos políticos."),
                Alternative("B", "Não estou a par desse novo edital lançado pela corporação da policial."),
                Alternative("C", "Mantenha-me rigorosamente ao par das novidades ocorridas na família."),
                Alternative("D", "O real está a par do valor do dólar nas principais casas de câmbio."),
                Alternative("E", "Encontro-me totalmente ao par das fofocas que circulam no escritório.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A expressão 'a par' é utilizada para transmitir inequivocamente o sentido de o falante estar 'informado' sobre um assunto (ex: 'Não estou a par desse novo edital').",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A locução prepositiva 'ao par' detém o significado estrito de 'equivalente em valor', sendo utilizada com maior frequência em contextos de natureza financeira e cambial (ex: 'O dólar estava ao par do real').",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q40",
            phaseId = "portugues_fase_2",
            disciplineId = "lingua_portuguesa",
            statement = "Preencha a lacuna com a expressão adequada: 'O diretor de segurança pública discursou __________ das novas perspetivas criminais da cidade.'",
            alternatives = listOf(
                Alternative("A", "a cerca"),
                Alternative("B", "há cerca"),
                Alternative("C", "acerca"),
                Alternative("D", "à cerca"),
                Alternative("E", "as cerca")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A palavra 'acerca' (grafada de forma totalmente unida) é utilizada frequentemente como sinónimo das preposições 'sobre' ou 'a respeito de um assunto' na frase (ex: 'Discutiremos acerca do aumento de seu salário').",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A forma separada 'a cerca' refere-se ao artigo definido 'a' justaposto ao substantivo comum 'cerca' (ex: 'A cerca não resistiu ao vento'). A expressão 'cerca de' ou 'há cerca de' é empregada para indicar uma perspetiva de medida ou tempo aproximado.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q41",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "De acordo com as regras de uso do hífen, como devem ser grafadas as palavras formadas por prefixos terminados em vogal seguidos de palavras iniciadas por 'R' ou 'S'?",
            alternatives = listOf(
                Alternative("A", "Mantém-se o hífen obrigatoriamente (ex: anti-social, contra-regra)."),
                Alternative("B", "Retira-se o hífen e a consoante permanece única (ex: antisocial, contraregra)."),
                Alternative("C", "Retira-se o hífen e duplica-se a consoante R ou S (ex: antissocial, contrarregra)."),
                Alternative("D", "O uso do hífen passa a ser facultativo nessas consoantes."),
                Alternative("E", "Apenas o 'R' se duplica, mantendo o hífen antes do 'S'.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A regra geral do hífen determina que os diferentes se atraem, portanto, vogal não se separa de consoante por hífen. Além disso, se a consoante após a vogal do prefixo for 'S' ou 'R', ela deve ser obrigatoriamente duplicada, gerando palavras como minissaia, contrarregra e ultrassom.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Qualquer separação por hífen (anti-social) ou junção sem duplicação (antisocial) está incorreta segundo o Novo Acordo Ortográfico.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q42",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a alternativa que traz uma palavra grafada INCORRETAMENTE quanto ao uso do hífen com os prefixos 'bem' e 'mal':",
            alternatives = listOf(
                Alternative("A", "Bem-estar."),
                Alternative("B", "Bem-vindo."),
                Alternative("C", "Mal-humorado."),
                Alternative("D", "Malcriado."),
                Alternative("E", "Mal-feito.")
            ),
            correctLetter = "E",
            legalBasis = "A alternativa E está incorreta (gabarito). A regra diz que o prefixo 'mal' aglutina-se sem hífen quando a palavra seguinte for iniciada por consoante, logo, o correto é 'malfeito' (junto e sem hífen).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Com o prefixo 'bem', o hífen é exigido seja seguido de vogal ou consoante (bem-estar, bem-vindo), exceto com derivados de querer/fazer (benfeito). Com 'mal', há hífen antes de vogal ou 'H' (mal-estar, mal-humorado), mas aglutina-se antes de consoante (malcriado).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q43",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "No que tange às exceções da regra do hiato, qual destas palavras paroxítonas PERDEU o acento gráfico com o Novo Acordo Ortográfico?",
            alternatives = listOf(
                Alternative("A", "Saúde."),
                Alternative("B", "Piauí."),
                Alternative("C", "Feiura."),
                Alternative("D", "Saída."),
                Alternative("E", "Faísca.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A exceção à regra do hiato define que a letra 'U' ou 'I' tônica não recebe acento quando vier após um ditongo decrescente em uma palavra paroxítona (Ex: fei-u-ra, bai-u-ca).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As palavras 'saúde', 'saída' e 'faísca' seguem a regra clássica do hiato e continuam acentuadas. 'Piauí' continua acentuada porque o 'U' e 'I' tônicos após ditongo SÃO acentuados se a palavra for oxítona (última sílaba tônica).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q44",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Sobre as palavras que admitem 'dupla prosódia' (duas pronúncias e grafias corretas registradas), assinale a alternativa VERDADEIRA:",
            alternatives = listOf(
                Alternative("A", "Gratuito pode ser pronunciado como 'gratuíto'."),
                Alternative("B", "Rubrica pode ser pronunciada e acentuada como 'rúbrica'."),
                Alternative("C", "Réptil pode também ser grafada e pronunciada como 'reptil'."),
                Alternative("D", "Cérebro admite a pronúncia 'cerebro'."),
                Alternative("E", "Pudico deve ser acentuada obrigatoriamente como 'púdico'.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. Segundo as gramáticas, a palavra 'réptil' (paroxítona) admite a grafia e pronúncia alternativa 'reptil' (oxítona). Outros exemplos incluem acróbata/acrobata e zângão/zangão.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Não existe 'gratuíto' (o correto é gratuito, ditongo). Não existe 'rúbrica' (o correto é rubrica, paroxítona). Não existe 'púdico' (o correto é pudico, paroxítona).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q45",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a alternativa cuja formação do substantivo com a letra 'S' obedece corretamente à derivação dos verbos terminados em '-nder' e '-ndir':",
            alternatives = listOf(
                Alternative("A", "Compreender - compreenção."),
                Alternative("B", "Pretender - pretensão."),
                Alternative("C", "Expandir - expanção."),
                Alternative("D", "Defender - defenção."),
                Alternative("E", "Ascender - ascenção.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A regra ortográfica estabelece que os verbos terminados em '-nder' (como pretender) formam substantivos derivados usando a letra 'S' (pretensão).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Todas as outras alternativas utilizaram indevidamente o 'ç'. As grafias corretas são: compreensão, expansão, defesa/defensivo e ascensão.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q46",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "A regra define que verbos terminados em '-ceder' geram derivados com '-cess-' (ex: exceder = excesso). Qual das palavras abaixo é uma notória EXCEÇÃO, pois não deriva dessa raiz e é grafada com 'ç'?",
            alternatives = listOf(
                Alternative("A", "Sucesso."),
                Alternative("B", "Processo."),
                Alternative("C", "Concessão."),
                Alternative("D", "Exceção."),
                Alternative("E", "Antecessor.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. A palavra 'exceção' é uma das mais cobradas em concursos. Ela não deriva de um verbo em '-ceder', mas sim do termo 'exceto', por isso é grafada com 'ç' e não com 'ss'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As palavras concessão (conceder), sucesso (suceder), processo (proceder) e antecessor (anteceder) seguem perfeitamente a regra do '-cess-'.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q47",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "A regra geral indica que palavras iniciadas pelas sílabas 'mex-' ou 'enx-' são escritas com X. Assinale a alternativa que traz, respectivamente, uma exceção clássica para cada uma dessas duas sílabas iniciais:",
            alternatives = listOf(
                Alternative("A", "Mexilhão e enxada."),
                Alternative("B", "Mecha e enchente."),
                Alternative("C", "Mexer e enxerto."),
                Alternative("D", "Mexerica e enxergar."),
                Alternative("E", "Ameixa e charco.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A palavra 'mecha' (de cabelo) é a principal exceção à regra do 'mex-'. Já 'enchente' e 'encharcar' são exceções à regra do 'enx-' porque derivam de palavras raízes que já possuem 'ch' (cheio e charco, respectivamente).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As palavras mexilhão, enxada, mexer, enxerto, mexerica e enxergar seguem perfeitamente a regra geral do uso do X após 'mex-' e 'enx-'.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q48",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Após a Reforma Ortográfica, a imensa maioria dos acentos diferenciais foi abolida. Qual das alternativas abaixo apresenta palavras que MANTIVERAM obrigatoriamente o acento diferencial?",
            alternatives = listOf(
                Alternative("A", "Pelo (verbo) e pêlo (substantivo)."),
                Alternative("B", "Para (preposição) e pára (verbo)."),
                Alternative("C", "Pode (presente) e pôde (pretérito perfeito)."),
                Alternative("D", "Ideia (singular) e idéia (plural)."),
                Alternative("E", "Voo (substantivo) e vôo (verbo).")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O acento diferencial de timbre foi mantido no verbo PODER para diferenciar a 3ª pessoa do passado ('ele pôde') da 3ª pessoa do presente ('ele pode').",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Os acentos diferenciais foram abolidos em palavras homógrafas como pelo/pêlo e para/pára. Ditongos abertos em paroxítonas (ideia) e hiatos com vogais repetidas (voo, enjoo) também perderam o acento definitivamente.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q49",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "O acento diferencial também é usado para marcar a concordância de número (singular x plural) nos verbos 'ter' e 'vir'. Assinale a frase CORRETA:",
            alternatives = listOf(
                Alternative("A", "Os auditores do tribunal não intervém na decisão local."),
                Alternative("B", "O governo federal mantêm um orçamento de emergência."),
                Alternative("C", "As crianças têm medo do escuro."),
                Alternative("D", "Aquele aluno vêm sofrendo com as notas."),
                Alternative("E", "Nossos estoques não contem mercadorias vencidas.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O verbo 'ter' no plural deve receber o acento circunflexo diferencial (Eles têm) para concordar com o sujeito plural 'As crianças'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A letra A está incorreta (deveria ser 'intervêm' no plural). A letra B está incorreta (deveria ser 'mantém' no singular). A letra D está incorreta (deveria ser 'vem' no singular). A letra E está incorreta (deveria ser 'contêm' no plural).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q50",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a alternativa que traz um ERRO quanto ao uso de letras iniciais maiúsculas ou minúsculas:",
            alternatives = listOf(
                Alternative("A", "Moramos próximos à Avenida Paulista."),
                Alternative("B", "Estudamos a disciplina de Português e Matemática."),
                Alternative("C", "Viajaremos no feriado da Sexta-Feira Santa."),
                Alternative("D", "Eles nasceram na região nordeste do país."),
                Alternative("E", "A Morte foi a personagem principal daquele conto.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está incorreta. Quando os pontos cardeais indicam as grandes regiões do Brasil (como Nordeste e Sul), eles devem ser obrigatoriamente grafados com letra maiúscula inicial (Região Nordeste).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Logradouros públicos (Avenida Paulista) exigem maiúscula. Ramos do conhecimento/disciplinas (Português) exigem maiúscula. Datas históricas/religiosas (Sexta-Feira Santa) exigem maiúscula. Nomes comuns personificados (a Morte) exigem maiúscula.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q51",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "De acordo com o Manual de Redação, qual é a forma correta de grafar o plural das siglas?",
            alternatives = listOf(
                Alternative("A", "Com um apóstrofo e 's' minúsculo (ex: CPF's)."),
                Alternative("B", "Repetindo-se a letra final (ex: CPFF)."),
                Alternative("C", "Apenas com um 's' minúsculo simples no final (ex: CPFs)."),
                Alternative("D", "Siglas não possuem forma no plural na língua portuguesa."),
                Alternative("E", "Com a letra 'S' em maiúsculo (ex: CPFS).")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A regra oficial determina que o plural de siglas se faz simplesmente com o acréscimo de um 's' minúsculo ao final da sigla, sem nenhum outro sinal de pontuação (Ex: PDFs, PUCs, UPPs).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "O uso de apóstrofo (CPF's) ou de 'S' maiúsculo (CPFS) configura erro gramatical nas normas da língua portuguesa oficial.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q52",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a alternativa que preenche corretamente a lacuna: 'O local do crime fica ___ dois quilômetros da base. O fato ocorreu ___ cerca de cinco horas.'",
            alternatives = listOf(
                Alternative("A", "há / a"),
                Alternative("B", "a / há"),
                Alternative("C", "a / a"),
                Alternative("D", "há / há"),
                Alternative("E", "à / há")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa B está correta. A preposição 'a' é usada para expressar distância física (fica a dois quilômetros) ou tempo futuro. O verbo 'há' (do verbo haver) é usado para indicar tempo passado/decorrido (ocorreu há cinco horas).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Inverter a ordem (usar 'há' para distância e 'a' para passado) altera completamente a coerência e as regras do verbo haver impessoal.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q53",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Na diferença semântica e ortográfica entre 'Trás' e 'Traz', assinale a frase com o uso gramatical INCORRETO:",
            alternatives = listOf(
                Alternative("A", "Ele sempre traz muita alegria para a turma."),
                Alternative("B", "Chegue um pouco mais para trás, por favor."),
                Alternative("C", "Não olhe para traz quando estiver correndo."),
                Alternative("D", "Essa atitude só traz dor de cabeça."),
                Alternative("E", "Passamos pela parte de trás do prédio.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está incorreta. A palavra 'traz' (com Z) é conjugação do verbo trazer (ação de levar/portar). O correto para indicar lugar ou direção oposta à frente é o advérbio 'trás' (com S e acento), logo o certo seria: não olhe para trás.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As sentenças A e D estão corretas pois usam 'traz' como verbo (ele traz alegria/dor de cabeça). As sentenças B e E usam corretamente o advérbio de lugar 'trás' (para trás, parte de trás).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q54",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Qual é a diferença correta de aplicação para as palavras compostas 'não' e 'quase' em relação ao uso do hífen?",
            alternatives = listOf(
                Alternative("A", "Devem ser sempre grafadas com hífen (não-fumante)."),
                Alternative("B", "Devem ser sempre aglutinadas (nãofumante)."),
                Alternative("C", "Devem ser grafadas com hífen apenas antes de vogais."),
                Alternative("D", "Devem ser grafadas separadamente, sem hífen (não fumante)."),
                Alternative("E", "O hífen é facultativo e depende da origem da segunda palavra.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. A regra prevê que não se deve usar hífen nas locuções compostas pelos elementos 'não' e 'quase'. Elas atuam como palavras independentes e separadas (Exemplos: não agressão, não fumante, quase delito).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "A imposição de hifens (não-agressão) estava presente em convenções mais antigas, mas a regra consolidada determina o afastamento sem hífen de ligação.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q55",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Por qual motivo locuções como 'dia a dia', 'corpo a corpo' e 'face a face' NÃO possuem hífen?",
            alternatives = listOf(
                Alternative("A", "Porque a segunda palavra termina e começa por vogal."),
                Alternative("B", "Porque as palavras perderam a noção de composição histórica."),
                Alternative("C", "Porque são palavras idênticas separadas por um elemento de ligação (preposição)."),
                Alternative("D", "Porque referem-se a categorias do tempo cronológico."),
                Alternative("E", "Porque a primeira palavra sofre inflexão de gênero.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. A lógica do Acordo Ortográfico define que a preposição já atua como um 'elemento conector' natural das palavras. Portanto, não se usa hífen em palavras compostas com elemento de ligação (ex: dia a dia, cão de guarda, cara de pau).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Se locuções de palavras repetidas NÃO tiverem a preposição ligando-as, aí sim exige-se o hífen (como em corre-corre, pega-pega e bate-boca).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q56",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Segundo as tendências adotadas pelo Cebraspe e outras bancas principais, palavras como 'história', 'série' e 'médio' devem ser consideradas primariamente como:",
            alternatives = listOf(
                Alternative("A", "Proparoxítonas aparentes, de forma exclusiva e definitiva."),
                Alternative("B", "Oxítonas finalizadas em semivogal isolada."),
                Alternative("C", "Monossílabos tônicos por contração silábica."),
                Alternative("D", "Paroxítonas terminadas em ditongo crescente."),
                Alternative("E", "Proparoxítonas reais finalizadas em hiato.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. Embora exista a teoria minoritária das 'proparoxítonas aparentes' (me-mó-ri-a), a imensa maioria das bancas de concurso continua cobrando e gabaritando essas palavras clássicas como PAROXÍTONAS TERMINADAS EM DITONGO CRESCENTE (me-mó-ria).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "O candidato só deve marcar opções relacionadas a 'proparoxítonas eventuais/aparentes' caso a questão direcione explicitamente para essa segunda teoria. Em abordagens gerais, a regra das paroxítonas finalizadas em ditongo predomina amplamente.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q57",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Sobre o uso do pronome 'que' interrogativo (por quê / o quê), qual é a principal regra que exige o seu acento circunflexo?",
            alternatives = listOf(
                Alternative("A", "Estar posicionado logo no início do período oracional."),
                Alternative("B", "Substituir obrigatoriamente um substantivo abstrato na frase."),
                Alternative("C", "Ocorrer em final de período ou posicionado imediatamente antes de uma pausa/pontuação."),
                Alternative("D", "Estar antecedido por qualquer tipo de pronome demonstrativo."),
                Alternative("E", "Quando atuar estritamente como pronome relativo na oração subordinada.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O pronome 'que', atuando como interrogativo, é acentuado (quê) quando é tonificado por estar no final da frase ou imediatamente antes de uma pausa/sinal de pontuação (ex: 'Nunca fumou e morreu de câncer. Por quê?').",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Quando está no início ou meio da frase sem pontuação obstativa, ele permanece átono e sem acento (Por que você fez isso?).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q58",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Na união de falsos prefixos como 'geo', 'hidro' e 'bio', qual letra na segunda palavra obriga OBRIGATORIAMENTE o uso do hífen, além das letras idênticas?",
            alternatives = listOf(
                Alternative("A", "A letra R."),
                Alternative("B", "A letra S."),
                Alternative("C", "A letra M."),
                Alternative("D", "A letra H."),
                Alternative("E", "A letra P.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. Por regra transversal do Acordo Ortográfico, além da separação de letras iguais (bio-óleo), o hífen é terminantemente obrigatório sempre que a segunda palavra for iniciada pela letra 'H' (geo-história, bio-hidrogênio, hidro-halogenação).",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Se a palavra iniciar por 'R' ou 'S', aplica-se a regra de dobrar a consoante (biorreator, biossatélite), não a de utilizar o hífen.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q59",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "Assinale a alternativa em que a palavra destacada NÃO perdeu o acento agudo com o Novo Acordo Ortográfico:",
            alternatives = listOf(
                Alternative("A", "As velhas IDEIAS do partido não funcionam mais."),
                Alternative("B", "O filme apresentou um ser ANDROIDE muito avançado."),
                Alternative("C", "O CAPITEL de sua coluna sofreu erosão severa."),
                Alternative("D", "Aquela atitude foi digna de um grande HERÓI."),
                Alternative("E", "A COLMEIA produziu muito mel nesta estação.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta. A regra definiu que os ditongos abertos ('ei' e 'oi') perderam o acento APENAS na posição de palavras paroxítonas. Como a palavra 'he-rói' é uma palavra OXÍTONA (sílaba tônica no final), ela MANTÉM seu acento agudo.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As palavras i-dei-a, an-droi-de e col-mei-a são paroxítonas e, por isso, perderam seus acentos.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q60",
            phaseId = "portugues_fase_3",
            disciplineId = "lingua_portuguesa",
            statement = "No contexto da prefixação, o prefixo 'co-' possui um comportamento muito específico e amplamente cobrado em provas. Assinale a regra correta:",
            alternatives = listOf(
                Alternative("A", "Aglutina-se sem hífen, mesmo que a palavra seguinte comece com a letra 'O'."),
                Alternative("B", "Exige hífen sempre que a palavra seguinte iniciar com qualquer vogal."),
                Alternative("C", "Perde a letra 'o' se a segunda palavra começar com a letra 'a'."),
                Alternative("D", "Sempre exige hífen, independente da letra inicial da palavra posterior."),
                Alternative("E", "Atua com hífen antes de 'R' ou 'S' sem dobrá-las.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa A está correta. O prefixo 'co-' é uma grande exceção à regra de separar vogais iguais. Ele se aglutina totalmente à próxima palavra, mesmo que ela comece com 'O', formando palavras unidas como coobrigado, coautor e cooperativa.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Quando seguido de 'R' ou 'S', ele também não recebe hífen e dobra a consoante normalmente (corréu). O uso de 'co-autor' ou 'co-obrigado' está errado segundo o Acordo atual.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q61",
            phaseId = "portugues_fase_4",
            disciplineId = "lingua_portuguesa",
            statement = "(Prefeitura de Joinville-SC) São acentuadas graficamente de acordo com a mesma regra de acentuação gráfica as palavras:",
            alternatives = listOf(
                Alternative("A", "gênero, infância e lê."),
                Alternative("B", "é, só e será."),
                Alternative("C", "próprios, indivíduo e sequência."),
                Alternative("D", "décadas, acadêmicas e permitirá."),
                Alternative("E", "experiências, literários e também.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. As palavras 'próprios', 'indivíduo' e 'sequência' são acentuadas pelo mesmo motivo: todas são paroxítonas terminadas em ditongo.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Nas outras opções as regras se misturam: 'gênero', 'acadêmicas' e 'décadas' são proparoxítonas; 'é', 'lê' e 'só' são monossílabos tônicos; e 'será', 'permitirá' e 'também' são oxítonas terminadas em A, E e EM.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q62",
            phaseId = "portugues_fase_4",
            disciplineId = "lingua_portuguesa",
            statement = "(TRE-PA) Quanto às regras de ortografia e hífen, assinale a alternativa em que há uma palavra grafada incorretamente.",
            alternatives = listOf(
                Alternative("A", "super-homem, sobrenatural, cosseno."),
                Alternative("B", "cooperador, coexistente, agroindustrial."),
                Alternative("C", "anti-inflacionário, pan-americano, autoescola."),
                Alternative("D", "girassol, hiper-ativo, recém-casado."),
                Alternative("E", "micro-ondas, super-resistente, contrarregra.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa D está correta, pois aponta o erro em 'hiper-ativo'. Pela regra geral, só usamos hífen para separar letras iguais. O prefixo 'hiper' termina em 'r' e 'ativo' começa com 'a' (letras diferentes), logo, a grafia correta é 'hiperativo'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "As outras alternativas estão 100% corretas. Lembre-se que palavras com H sempre pedem hífen (super-homem). O prefixo 'co' aglutina-se sempre sem hífen (cooperador). E quando a letra após a vogal do prefixo for R ou S, ela se duplica (cosseno, contrarregra).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q63",
            phaseId = "portugues_fase_4",
            disciplineId = "lingua_portuguesa",
            statement = "(IBGE) No texto há um erro de grafia ou acentuação, segundo as novas regras, que é:",
            alternatives = listOf(
                Alternative("A", "microorganismos."),
                Alternative("B", "super-resistentes."),
                Alternative("C", "bactérias."),
                Alternative("D", "antibióticos."),
                Alternative("E", "indústrias.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa A está correta porque a palavra 'microorganismos' possui erro de grafia. Pela regra do Novo Acordo Ortográfico, o hífen deve ser usado para separar vogais iguais. O correto é 'micro-organismos'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "'Super-resistentes' usa hífen corretamente para separar consoantes iguais (R e R). 'Bactérias' e 'indústrias' são acentuadas por serem paroxítonas terminadas em ditongo. 'Antibióticos' recebe acento por ser proparoxítona.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q64",
            phaseId = "portugues_fase_4",
            disciplineId = "lingua_portuguesa",
            statement = "(UFPR) Com relação ao uso dos porquês, assinale a alternativa que preenche corretamente a sequência clássica de perguntas e respostas: '___ É SEPARADO? / NÃO É JUNTO! / MAS ___? / O ___ EU NÃO SEI!'",
            alternatives = listOf(
                Alternative("A", "POR QUÊ - PORQUE - POR QUE - PORQUÊ."),
                Alternative("B", "POR QUE - POR QUE - PORQUÊ - PORQUE."),
                Alternative("C", "PORQUÊ - POR QUE - PORQUÊ - POR QUÊ."),
                Alternative("D", "PORQUÊ - PORQUE - POR QUE - POR QUÊ."),
                Alternative("E", "POR QUE - PORQUE - POR QUÊ - PORQUÊ.")
            ),
            correctLetter = "E",
            legalBasis = "A alternativa E está correta. 1º 'Por que': interrogativa direta no início. 2º 'Porque': conjunção explicativa na resposta. 3º 'Por quê': pergunta direta antes do ponto de interrogação (final de frase atrai o acento). 4º 'Porquê': substantivo precedido do artigo 'o'.",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "Qualquer outra sequência quebra as regras básicas de uso. O 'porquê' junto e com acento só é usado quando equivale a um substantivo ('o motivo', 'a razão') e vem acompanhado de determinante (artigo).",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "C" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        ),
        Questao(
            questionId = "port_q65",
            phaseId = "portugues_fase_4",
            disciplineId = "lingua_portuguesa",
            statement = "(UFPR) Em que frase estão corretos o uso e a grafia da expressão sublinhada ('senão' x 'se não')?",
            alternatives = listOf(
                Alternative("A", "Não existiria luz senão houvesse a escuridão."),
                Alternative("B", "Pelo menos três pessoas ficaram preocupadas, senão todas."),
                Alternative("C", "Dedicar-me-ei muito, senão serei reprovado."),
                Alternative("D", "Não encontrei nenhum se não em sua tese."),
                Alternative("E", "Não era ouro nem prata, se não bijuteria.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa C está correta. O 'senão' (junto) possui valor alternativo equivalente a 'caso contrário' ('Dedicar-me-ei muito, caso contrário serei reprovado').",
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital Futuro Policial)",
            wrongAlternativesReasons = mapOf(
                "Demais opções" to "O 'se não' separado é usado quando equivale a 'se' (condição) + 'não' (negação), como na letra A, onde o correto seria 'se não houvesse'. Na letra D, o correto seria o substantivo 'nenhum senão' (nenhum defeito). Na letra E, o sentido é de 'mas sim', logo a grafia correta seria 'senão bijuteria'.",
                "A" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "B" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "D" to "Alternativa incorreta conforme a norma ortográfica/gramatical.",
                "E" to "Alternativa incorreta conforme a norma ortográfica/gramatical."
            )
        )
    )
}
