import json
import re

raw_json_data = """
[
  [
    {
      "pergunta": "Assinale a alternativa em que todas as palavras são acentuadas graficamente pela mesma regra aplicável a 'sofá' e 'também':",
      "alternativas": [
        "A) Céu, dói, réis.",
        "B) Fácil, tórax, júri.",
        "C) Gambá, refém, jiló.",
        "D) História, série, médio.",
        "E) Saúde, saída, faísca."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A norma ortográfica estipula que se acentuam as palavras oxítonas terminadas em A, E, O, Em e Ens[cite: 15]. Os vocábulos 'gambá', 'refém' e 'jiló' encaixam-se perfeitamente nesta classificação, à semelhança de 'sofá' e 'também'[cite: 15].",
      "fundamentacaoErrada": "As restantes opções contêm palavras monossilábicas (Céu), paroxítonas (Fácil, História) ou enquadradas na regra do hiato (Saúde), estando assim sujeitas a preceitos de acentuação distintos[cite: 14, 16, 22]."
    },
    {
      "pergunta": "A palavra 'dói' recebe acento gráfico. Qual das palavras abaixo obedece rigorosamente à mesma regra de acentuação?",
      "alternativas": [
        "A) Herói.",
        "B) Anzóis.",
        "C) Céu.",
        "D) Papéis.",
        "E) Troféu."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A palavra 'dói' é um monossílabo tónico terminado em ditongo aberto ('ói'), tal como o vocábulo 'céu' (monossílabo terminado no ditongo 'éu')[cite: 14].",
      "fundamentacaoErrada": "Apesar de possuírem ditongos abertos e acentos, as palavras 'herói', 'anzóis', 'papéis' e 'troféu' são classificadas morfologicamente como oxítonas (possuem mais de uma sílaba), pertencendo a uma regra gramatical diferente daquela que rege os monossílabos[cite: 14, 15]."
    },
    {
      "pergunta": "Na palavra 'tempo', as letras 'em' formam um dígrafo nasal. Assinale a opção que contém um vocábulo em que ocorre DITONGO nasal e não dígrafo:",
      "alternativas": [
        "A) Vento.",
        "B) Lindo.",
        "C) Falam.",
        "D) Ombro.",
        "E) Tumba."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O vocábulo 'falam' termina em 'am', o que representa foneticamente dois sons vocálicos pronunciados como 'AU' no final da palavra, constituindo um ditongo nasal[cite: 13].",
      "fundamentacaoErrada": "Nas restantes palavras (vento, lindo, ombro e tumba), as letras 'em', 'in', 'om' e 'um' surgem no interior da palavra, antecedendo outra sílaba, e formam um dígrafo nasal (representando apenas um fonema/som)[cite: 13]."
    },
    {
      "pergunta": "Segundo a regra geral de uso do hífen, como se grafa corretamente a união do prefixo 'anti' com a palavra 'inflamatório'?",
      "alternativas": [
        "A) Antiinflamatório.",
        "B) Anti-inflamatório.",
        "C) Antiflamatório.",
        "D) Anti-inflamatorio.",
        "E) Ant-inflamatório."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A regra geral da língua portuguesa determina que se emprega o hífen para separar vogais idênticas, justificando assim a grafia 'anti-inflamatório'[cite: 34].",
      "fundamentacaoErrada": "A junção direta 'antiinflamatório' constitui um erro face às diretrizes do Acordo Ortográfico[cite: 34]. Da mesma forma, suprimir uma das vogais resultaria numa palavra incorreta[cite: 34]."
    },
    {
      "pergunta": "Qual a grafia correta da união do prefixo 'sub' com a palavra 'reitor'?",
      "alternativas": [
        "A) Subreitor.",
        "B) Surreitor.",
        "C) Sub-reitor.",
        "D) Subrreitor.",
        "E) Su-reitor."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O normativo ortográfico estipula que, quando se utilizam os prefixos 'sub' e 'sob' seguidos de uma palavra iniciada por 'R' ou 'B', o uso do hífen passa a ser absolutamente obrigatório (ex: sub-reitor, sub-região)[cite: 40].",
      "fundamentacaoErrada": "Não existe neste prefixo a regra de dobrar a consoante (subrreitor) nem a aglutinação direta (subreitor), sendo o traço de união indispensável nestes casos específicos[cite: 40]."
    },
    {
      "pergunta": "Por que razão a palavra 'pesquisar' escreve-se com 'S' e a palavra 'aterrorizar' com 'Z'?",
      "alternativas": [
        "A) Porque 'pesquisar' é um verbo de ação e 'aterrorizar' é um verbo de estado.",
        "B) Porque ambas derivam de substantivos abstratos sem qualquer consoante sibilante na raiz.",
        "C) Porque a origem etimológica de 'terror' é latina e a de 'pesquisa' é grega.",
        "D) Porque a palavra primitiva 'pesquisa' já possui 'S', recebendo o sufixo '-ar', enquanto 'terror' não possui 'S', recebendo o sufixo '-izar'.",
        "E) O uso da letra é meramente facultativo na língua portuguesa."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A norma morfológica determina que os verbos terminados em '-isar' mantêm o 'S' quando a palavra primitiva já possuir essa mesma letra (pesquisa = pesquisar)[cite: 48]. Quando a palavra primitiva não possuir 'S' (como terror), grafam-se com a letra 'Z' proveniente do sufixo '-izar'[cite: 48].",
      "fundamentacaoErrada": "A escolha entre 'S' e 'Z' não depende da função do verbo ou da origem clássica, sendo estritamente governada pela presença (ou ausência) da letra 'S' no vocábulo de base[cite: 48]."
    },
    {
      "pergunta": "A palavra 'limpeza' grafa-se com 'Z'. Qual é a justificação morfológica oficial para esta regra?",
      "alternativas": [
        "A) Trata-se de um substantivo concreto derivado de um verbo.",
        "B) É um substantivo abstrato proveniente de um adjetivo, indicando a existência de uma qualidade.",
        "C) É uma palavra de origem africana, tal como os vocábulos grafados com 'J'.",
        "D) Constitui uma exceção à regra dos verbos terminados em '-isar'.",
        "E) Deriva de um vocábulo primitivo que já possuía a letra 'Z' na sua raiz."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A regra gramatical prevê que os substantivos abstratos derivados de adjetivos e que indicam a existência de uma qualidade (como limpo gerando limpeza) devem ser obrigatoriamente grafados com o sufixo '-eza'[cite: 47, 48].",
      "fundamentacaoErrada": "Palavras terminadas em '-ês' e '-esa' com letra 'S' destinam-se unicamente a indicar nacionalidades (português), títulos (duquesa) ou nomes próprios[cite: 47]. Substantivos referentes a qualidades exigem invariavelmente a letra 'Z'[cite: 47, 48]."
    },
    {
      "pergunta": "A regra dita que as palavras terminadas em '-gem' se escrevem com 'G'. Qual das palavras abaixo constitui uma exceção clássica e escreve-se com 'J'?",
      "alternativas": [
        "A) Coragem.",
        "B) Ferrugem.",
        "C) Pajem.",
        "D) Personagem.",
        "E) Penugem."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. Os vocábulos 'pajem' e 'lambujem' assumem o papel de exceções clássicas a esta regra fonética, sendo obrigatoriamente escritos com a letra 'J'[cite: 50].",
      "fundamentacaoErrada": "O normativo padrão define que termos finalizados em '-gem' se escrevem com 'G', abarcando palavras estruturais como coragem, ferrugem, personagem e penugem[cite: 50]."
    },
    {
      "pergunta": "A norma ortográfica dita o uso da letra 'X' após a sílaba inicial 'mex-'. Assinale a principal exceção a esta regra (grafada com 'CH'):",
      "alternativas": [
        "A) Mexilhão.",
        "B) Mexerico.",
        "C) Mexerica.",
        "D) Mecha.",
        "E) Mexido."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A palavra 'mecha' (frequentemente associada a madeixas de cabelo) constitui, a par da palavra 'enchova', a principal e mais cobrada exceção ortográfica a esta norma[cite: 51].",
      "fundamentacaoErrada": "Todas as outras alternativas enumeradas (mexilhão, mexerico, mexerica, mexido) respeitam escrupulosamente a regra geral e grafam-se com a letra 'X'[cite: 51]."
    },
    {
      "pergunta": "Assinale a frase com o uso gramaticalmente CORRETO da expressão 'por que':",
      "alternativas": [
        "A) Fui aprovado por que estudei intensamente.",
        "B) Não sei por que você se foi sem avisar.",
        "C) Estude bastante, por que a prova vai ser muito difícil.",
        "D) Você está rindo de por que motivo oculto?",
        "E) O por que de tudo isto acontecer ainda é um mistério impenetrável."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A expressão 'por que' (separada e sem acento) é aplicada em frases interrogativas indiretas (sem ponto de interrogação), possuindo o significado de 'por qual motivo'[cite: 58].",
      "fundamentacaoErrada": "Na alternativa E exige-se o substantivo 'porquê' com artigo[cite: 58]. Nas alternativas A e C exige-se a conjunção explicativa e causal 'porque' (junto e sem acento)[cite: 58]. Na alternativa D, a formulação interrogativa está deturpada pelas próprias regras de sintaxe da língua[cite: 58]."
    },
    {
      "pergunta": "Preencha corretamente as lacunas: 'Chegaremos ao destino daqui ___ 15 minutos. ___ dias em que sinto muita falta daquele lugar.'",
      "alternativas": [
        "A) há / Há",
        "B) a / Há",
        "C) a / A",
        "D) há / A",
        "E) à / Há"
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A preposição 'a' deve ser empregue para exprimir uma ideia de distância física ou tempo futuro (daqui a 15 minutos)[cite: 57]. A forma verbal 'Há' traduz o sentido de existir ou descreve um lapso de tempo passado (Há dias em que sinto falta)[cite: 57].",
      "fundamentacaoErrada": "A inversão de ordem ou o uso do acento grave (crase) em 'à' violam as conceções semânticas de distância (preposição simples) e existência (verbo impessoal)[cite: 57]."
    },
    {
      "pergunta": "Na frase 'Não acho nada ___ deste filme; no entanto, sei que este filme é bom ___!', as lacunas devem ser preenchidas respetivamente por:",
      "alternativas": [
        "A) demais / demais",
        "B) de mais / de mais",
        "C) de mais / demais",
        "D) demais / de mais",
        "E) d'mais / de mais"
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A locução 'de mais' (separada) representa o oposto semântico de 'de menos' (nada de mais)[cite: 64]. O vocábulo 'demais' (junto) funciona como advérbio com o significado de 'muito' ou para referir 'o restante' (bom demais)[cite: 64].",
      "fundamentacaoErrada": "O preenchimento homogéneo das lacunas (ambas com 'demais' ou ambas com 'de mais') incorre em erro interpretativo, pois as expressões cumprem papéis sintáticos e lexicais opostos na frase em questão[cite: 64]."
    },
    {
      "pergunta": "Qual das frases utiliza de forma EQUIVOCADA a locução 'ao invés de' (devendo o autor ter usado 'em vez de')?",
      "alternativas": [
        "A) Ao invés de subir para o sótão, desceu para a cave.",
        "B) Ao invés de chorar copiosamente, sorriu para a multidão.",
        "C) Ao invés de comer peixe ao almoço, comeu carne de frango.",
        "D) Ao invés de avançar no terreno, a tropa recuou rapidamente.",
        "E) Ao invés de virar à direita, virou imediatamente à esquerda."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está incorreta. A expressão 'ao invés de' destina-se apenas a ações caracterizadas por antónimos ou reações opostas (fazer o inverso)[cite: 64]. Peixe e frango não são opostos polares, pelo que a locução adequada seria 'em vez de' (uma coisa no lugar de outra)[cite: 64].",
      "fundamentacaoErrada": "As restantes frases (subir/descer, chorar/sorrir, avançar/recuar, direita/esquerda) exploram oposições diretas e absolutas, enquadrando-se perfeitamente no domínio do uso de 'ao invés de'[cite: 64]."
    },
    {
      "pergunta": "Sabendo que verbos terminados em '-gredir' geram derivados com 'SS', como se grafam corretamente os substantivos derivados de 'progredir' e 'transgredir'?",
      "alternativas": [
        "A) Progreção e transgreção.",
        "B) Progreção e transgressor.",
        "C) Progresso e transgressor.",
        "D) Progressão e transgreção.",
        "E) Progreso e transgresor."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A ortografia da língua portuguesa estabelece que os vocábulos derivados de verbos terminados em '-gredir' (agredir, progredir) devem ser grafados unicamente com a terminação '-gress-' (originando palavras como agressão, progresso e transgressor)[cite: 49].",
      "fundamentacaoErrada": "O uso de 'ç' ou 's' simples na escrita destas palavras provenientes de verbos terminados em '-gredir' constitui um erro crasso nas normas morfológicas, devendo os termos manter o dígrafo 'ss'[cite: 49]."
    },
    {
      "pergunta": "Por que motivo a palavra 'Estado', na frase 'O Estado deve garantir a segurança pública', escreve-se obrigatoriamente com letra maiúscula inicial?",
      "alternativas": [
        "A) Porque o termo atua como um logradouro público ou morada.",
        "B) Porque marca a particularidade e notoriedade da palavra com o sentido de Nação, em oposição às unidades federativas comuns.",
        "C) Porque todas as palavras derivadas de verbos de ligação exigem maiúscula.",
        "D) Porque a expressão se refere a uma data festiva ou solenidade cívica.",
        "E) Porque se trata do título de um livro ou obra célebre no âmbito da segurança."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. O uso das letras maiúsculas em nomes comuns ocorre quando estes são individualizados, distinguindo a palavra 'Estado' (com significado de Nação) de 'estados' (não específicos, assumidos apenas como divisões regionais)[cite: 54].",
      "fundamentacaoErrada": "Esta aplicação do vocábulo não descreve logradouros, obras ou solenidades (entidades que também requerem inicial maiúscula, mas num contexto manifestamente diferente)[cite: 54]."
    },
    {
      "pergunta": "O Manual de Redação estipula regras claras para o plural de siglas. Como se escreve o plural correto das siglas CPF e UPP?",
      "alternativas": [
        "A) CPF's e UPP's.",
        "B) CPFs e UPPs.",
        "C) CPFS e UPPS.",
        "D) Cpfs e Upps.",
        "E) CPFes e UPPes."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A regra ortográfica dita expressamente que a pluralização destas siglas se realiza apenas com o acréscimo de um simples 's' minúsculo no fim do conjunto de letras[cite: 56].",
      "fundamentacaoErrada": "Qualquer adição de apóstrofo (CPF's) ou a conversão de toda a sigla para caracteres de caixa mista (Cpfs) encontra-se em divergência direta com o acordo normativo ortográfico atual[cite: 56]."
    },
    {
      "pergunta": "Preencha as lacunas corretamente com os termos adequados: 'Espero sinceramente que eles ___ amanhã e que a ___ corra pelo melhor.'",
      "alternativas": [
        "A) viagem / viajem.",
        "B) viajem / viajem.",
        "C) viajem / viagem.",
        "D) viagem / viagem.",
        "E) viagém / viajem."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A forma 'viajem' com 'J' é a conjugação do verbo viajar (presente do conjuntivo)[cite: 50]. Já a palavra 'viagem' escrita com 'G' desempenha a função puramente de substantivo[cite: 50].",
      "fundamentacaoErrada": "As regras determinam que as palavras terminadas em '-gem' se escrevem com 'G' (como coragem e viagem)[cite: 50]. No entanto, os verbos que terminam em '-jar' (como viajar) mantêm o 'J' em toda a sua conjugação, pelo que a construção da frase exige primeiro o verbo (viajem) e depois o substantivo (viagem)[cite: 50]."
    },
    {
      "pergunta": "Qual é a grafia correta dos verbos 'crer' e 'ler' flexionados na terceira pessoa do plural do presente do indicativo, após a entrada em vigor da nova ortografia?",
      "alternativas": [
        "A) Crêem e Lêem.",
        "B) Creêm e Leêm.",
        "C) Créem e Léem.",
        "D) Creem e Leem.",
        "E) Creeim e Leeim."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A nova lei ortográfica consagrou que os hiatos duplos, tais como 'eem' e 'oo(s)' (presentes em vocábulos como creem, veem, leem e enjoo), deixaram em absoluto de ser acentuados graficamente[cite: 23].",
      "fundamentacaoErrada": "A manutenção do acento circunflexo (quer na primeira quer na segunda vogal repetida) constitui atualmente um erro derivado da antiga ortografia, hoje abolida[cite: 23]."
    },
    {
      "pergunta": "As palavras 'pé' e 'café' recebem acento gráfico. É correto afirmar que ambas são acentuadas pelas mesmas regras ortográficas?",
      "alternativas": [
        "A) Sim, ambas são justificadas por terminarem na vogal tónica 'E'.",
        "B) Sim, ambas são enquadradas na norma geral das oxítonas.",
        "C) Não, pois 'pé' é acentuada como monossílabo tónico e 'café' como oxítona.",
        "D) Não, pois 'pé' obedece à regra do hiato e 'café' à regra das paroxítonas.",
        "E) Sim, porque ambas representam exceções ligadas à formação de ditongos abertos."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A palavra 'pé' detém apenas uma sílaba, recebendo acento por obediência direta à regra dos monossílabos tónicos terminados em A, E ou O[cite: 14]. A palavra 'café' contém duas sílaba, sendo acentuada pela regra geral das oxítonas terminadas em A, E ou O[cite: 15].",
      "fundamentacaoErrada": "Duas palavras que possuam diferentes classificações em relação à localização da sílaba tónica (monossílabo vs oxítona) jamais podem ser consideradas como justificadas pela mesma regra ortográfica formal[cite: 14, 15]."
    },
    {
      "pergunta": "Na distinção ortográfica e semântica entre 'trás' e 'traz', como devem ser preenchidas as lacunas da frase: 'O novo funcionário nunca ___ o material de segurança e fica sempre para ___ nas missões'?",
      "alternativas": [
        "A) trás / trás",
        "B) trás / traz",
        "C) traz / trás",
        "D) traz / traz",
        "E) traz / traz-lhe"
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O vocábulo 'traz' (escrito com Z) corresponde à conjugação natural do verbo trazer, indicando a ação de transportar (ele traz)[cite: 61]. O termo 'trás' (escrito com S e acento agudo) assume a função de advérbio e expressa a direção de lugar ou posição retaguarda (fica para trás)[cite: 61].",
      "fundamentacaoErrada": "Trocar o verbo pelo advérbio inviabiliza a coerência frásica e constitui um erro muito frequente de paronímia, passível de penalização em contexto de prova[cite: 61]."
    }
  ],
  [
    {
      "pergunta": "Sobre a palavra 'comprava', podemos afirmar corretamente que:",
      "alternativas": [
        "A) apresenta dois dígrafos.",
        "B) é proparoxítona.",
        "C) tem o mesmo número de letras e fonemas.",
        "D) apresenta encontro consonantal e dígrafo vocálico.",
        "E) não possui encontros consonantais."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. Na palavra 'comprava' (Com-pra-va), existe o encontro consonantal 'PR' e o dígrafo vocálico 'OM'[cite: 12]. O dígrafo apresenta duas letras ('o' e 'm') que representam apenas um fonema (som nasal)[cite: 12].",
      "fundamentacaoErrada": "A palavra possui 8 letras, mas apenas 7 fonemas devido ao dígrafo 'OM'[cite: 12]. Sendo classificada como paroxítona, excluem-se as hipóteses de ter o mesmo número de letras e fonemas, ser proparoxítona ou não ter encontros consonantais[cite: 12]."
    },
    {
      "pergunta": "Assinale a palavra que apresenta um ditongo decrescente na sua sílaba tónica ou átona:",
      "alternativas": [
        "A) História.",
        "B) Série.",
        "C) Água.",
        "D) Saudade.",
        "E) Médio."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. Na palavra 'saudade', ocorre um ditongo decrescente, pois temos primeiro a vogal forte 'a' seguida da semivogal fraca 'u'[cite: 10].",
      "fundamentacaoErrada": "Nas restantes alternativas ('história', 'série', 'água', 'médio'), ocorrem ditongos crescentes, nos quais a semivogal fraca antecede a vogal forte (por exemplo, a terminação '-ia' ou '-io')[cite: 10]."
    },
    {
      "pergunta": "Em qual das palavras abaixo a terminação nasal representa um 'ditongo nasal' (dois sons) e não um 'dígrafo nasal' (um único som)?",
      "alternativas": [
        "A) Campo.",
        "B) Tempo.",
        "C) Falam.",
        "D) Limbo.",
        "E) Tumba."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O vocábulo 'falam' termina em 'am', o que representa dois sons vocálicos (ditongo nasal) pronunciados como 'AU' no final da palavra[cite: 13].",
      "fundamentacaoErrada": "Nas restantes palavras ('campo', 'tempo', 'limbo', 'tumba'), as letras 'am', 'em', 'im' e 'um' antecedem outra sílaba e formam um dígrafo nasal, representando apenas um som vocálico nasal[cite: 13]."
    },
    {
      "pergunta": "As palavras 'três' e 'até' são acentuadas graficamente por causa de regras diferentes. Assinale a justificativa correta:",
      "alternativas": [
        "A) Ambas são palavras oxítonas terminadas em 'E'.",
        "B) 'Três' é monossílabo tónico; 'até' é oxítona.",
        "C) Ambas são justificadas pela regra do hiato tónico.",
        "D) 'Três' é paroxítona terminada em 'S'; 'até' é oxítona.",
        "E) 'Três' recebe acento diferencial; 'até' é oxítona."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A palavra 'três' recebe acento gráfico por ser um monossílabo tónico terminado em 'E'[cite: 19]. Por outro lado, 'até' é acentuada por ser uma palavra oxítona terminada em 'E'[cite: 19].",
      "fundamentacaoErrada": "Palavras que não partilham a mesma classificação tónica não são acentuadas pela mesma regra, pelo que 'três' e 'até' têm justificações gramaticais completamente distintas e não integram a mesma norma[cite: 19, 77]."
    },
    {
      "pergunta": "Segundo o Acordo Ortográfico, as chamadas 'proparoxítonas aparentes' são palavras que terminam em sequências vocálicas átonas. Qual palavra abaixo se encaixa nesta definição?",
      "alternativas": [
        "A) Álibi.",
        "B) Glória.",
        "C) Lâmpada.",
        "D) Fácil.",
        "E) Vândalo."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. O Acordo Ortográfico prevê as chamadas 'proparoxítonas aparentes', que são palavras (como 'glória') que terminam em sequências vocálicas átonas (como '-ia') praticamente consideradas como ditongos crescentes[cite: 19].",
      "fundamentacaoErrada": "As palavras 'álibi', 'lâmpada' e 'vândalo' são exemplos de proparoxítonas clássicas ou puras[cite: 31]. A palavra 'fácil' classifica-se como uma paroxítona terminada em 'L'[cite: 16]."
    },
    {
      "pergunta": "Qual das palavras abaixo NÃO é acentuada por constituir uma exceção muito específica à regra geral do hiato?",
      "alternativas": [
        "A) Faísca.",
        "B) Saúde.",
        "C) Moinho.",
        "D) Saúva.",
        "E) Balaústre."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A regra excecional dita que o hiato seguido do dígrafo 'nh' na sílaba seguinte não deve ser acentuado (como em 'moinho', 'rainha' e 'bainha')[cite: 23].",
      "fundamentacaoErrada": "As palavras 'faísca', 'saúde', 'saúva' e 'balaústre' seguem a regra principal que manda acentuar o 'I' ou 'U' tónico quando este se encontra sozinho na sílaba ou seguido apenas da letra 'S', formando hiato com a sílaba anterior[cite: 22, 23]."
    },
    {
      "pergunta": "A palavra 'Piauí' mantém o acento agudo na letra 'i' após um ditongo, ao contrário da palavra 'feiura' (que perdeu o acento). Por que razão isto ocorre sob a ótica da nova ortografia?",
      "alternativas": [
        "A) A exceção que retira o acento após ditongo aplica-se apenas às paroxítonas; nas oxítonas o acento permanece.",
        "B) Porque 'Piauí' é uma palavra de origem indígena e não se sujeita ao Acordo Ortográfico.",
        "C) Porque a palavra 'Piauí' é classificada como uma proparoxítona aparente.",
        "D) O acento em 'Piauí' é facultativo, enquanto em 'feiura' a sua remoção foi mandatória.",
        "E) Porque o ditongo em 'Piauí' é classificado foneticamente como um ditongo nasal."
      ],
      "respostaCorreta": 0,
      "fundamentacaoCerta": "A alternativa A está correta. A exceção que retira o acento do 'u' ou 'i' tónico após ditongo aplica-se exclusivamente às palavras paroxítonas (como 'feiura' e 'baiuca')[cite: 23, 24]. Se a palavra for oxítona (sílaba tónica no final), como 'Piauí' e 'teiú', o acento mantém-se obrigatoriamente[cite: 23, 30].",
      "fundamentacaoErrada": "Não existem justificações relacionadas com a origem da palavra, opcionalidade do acento ou nasalidade do ditongo[cite: 23, 24]. A regra baseia-se unicamente na posição da sílaba tónica (paroxítona vs oxítona)[cite: 23]."
    },
    {
      "pergunta": "Algumas palavras na língua portuguesa admitem 'dupla prosódia', isto é, duas pronúncias e grafias corretas em simultâneo. Assinale a alternativa que NÃO apresenta um caso de dupla prosódia oficial:",
      "alternativas": [
        "A) Acróbata / acrobata.",
        "B) Zângão / zangão.",
        "C) Projétil / projetil.",
        "D) Rubrica / rúbrica.",
        "E) Hieróglifo / hieroglifo."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A palavra 'rubrica' é obrigatoriamente paroxítona (ru-bri-ca), não existindo a dupla prosódia 'rúbrica', que constitui um erro comum de acentuação e pronúncia[cite: 31, 32].",
      "fundamentacaoErrada": "O texto documenta claramente que as palavras 'acróbata/acrobata', 'zângão/zangão', 'projétil/projetil' e 'hieróglifo/hieroglifo' admitem dupla prosódia e mantêm a sua grafia correta em ambas as formas consoante a pronúncia adotada[cite: 31]."
    },
    {
      "pergunta": "Qual das palavras abaixo possui um acento diferencial considerado FACULTATIVO pela nova ortografia?",
      "alternativas": [
        "A) Pôde (pretérito perfeito).",
        "B) Pôr (verbo).",
        "C) Têm (plural).",
        "D) Fôrma (objeto).",
        "E) Vêm (plural)."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. Segundo a ortografia oficial, existe acento diferencial facultativo nas palavras forma/fôrma (objeto), permitindo ambas as formas na escrita corrente[cite: 26].",
      "fundamentacaoErrada": "Os acentos nos verbos 'pôde' (pretérito), 'pôr' (verbo) e nos plurais 'têm' e 'vêm' constituem regras restritas e obrigatórias que se mantiveram inalteradas após a implementação do Novo Acordo Ortográfico[cite: 25, 26]."
    },
    {
      "pergunta": "Com a utilização dos prefixos 'sub' e 'sob', o uso do hífen passa a ser obrigatório diante de palavras iniciadas exclusivamente por quais letras?",
      "alternativas": [
        "A) Vogais.",
        "B) H ou S.",
        "C) R ou B.",
        "D) L ou M.",
        "E) Consoantes iguais."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O Acordo Ortográfico estipula que, com os prefixos 'sub' e 'sob', deve utilizar-se hífen antes de palavras iniciadas pela letra 'R' ou 'B' (como em sub-região, sub-raça e sub-reitor)[cite: 40].",
      "fundamentacaoErrada": "As restantes letras propostas (vogais, L, M, S) não provocam a inserção obrigatória do hífen em prefixos terminados em 'sub' ou 'sob', exceto a letra 'H' que é regida por uma norma universal[cite: 37, 40]."
    },
    {
      "pergunta": "Assinale a palavra cuja grafia aglutinada com os prefixos 'vice' ou 'ex' está INCORRETA:",
      "alternativas": [
        "A) Vice-presidente.",
        "B) Ex-presidente.",
        "C) Vice-rei.",
        "D) Vicerrei.",
        "E) Ex-aluno."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A palavra 'Vicerrei' (unida) está escrita de forma incorreta[cite: 42]. A regra estabelece que, com os prefixos 'recém', 'além', 'aquém', 'sem', 'ex' e 'vice', há sempre o uso obrigatório de hífen[cite: 39].",
      "fundamentacaoErrada": "A forma correta da locução seria 'vice-rei', à semelhança de 'vice-presidente', 'ex-presidente' e 'ex-aluno', que estão redigidas com o hífen devidamente colocado e em conformidade com as exigências ortográficas[cite: 39, 42]."
    },
    {
      "pergunta": "Em relação ao uso normativo do hífen, por que razão palavras como 'bem-te-vi', 'erva-doce' e 'pimenta-do-reino' continuam a ser grafadas com separação após o Novo Acordo Ortográfico?",
      "alternativas": [
        "A) Porque são caracterizadas por compostos unidos por preposições.",
        "B) Porque se tratam de designações consagradas de espécies botânicas e zoológicas.",
        "C) Porque os falantes perderam completamente a noção de composição das palavras.",
        "D) Porque apresentam a repetição rítmica de radicais idênticos.",
        "E) Porque integram advérbios de intensidade na sua formação."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. O Novo Acordo Ortográfico manteve o uso do hífen de forma excecional nas palavras compostas que designam espécies botânicas e zoológicas, tais como 'bem-te-vi', 'erva-doce' e 'pimenta-do-reino'[cite: 36].",
      "fundamentacaoErrada": "Regra geral, não se usa hífen entre palavras ligadas por preposições (como 'mão de obra') nem naquelas que perderam a noção de composição (como 'girassol' ou 'mandachuva')[cite: 36, 40, 42]. As plantas e animais mantêm o hífen para preservar o seu significado particular[cite: 36]."
    },
    {
      "pergunta": "Os substantivos abstratos correspondentes a verbos derivados do verbo 'ter' (como manter, deter e reter) são grafados corretamente com que terminação?",
      "alternativas": [
        "A) -tenssão.",
        "B) -tenção.",
        "C) -tensão.",
        "D) -temção.",
        "E) -tenessão."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A regra ortográfica dita que se escrevem com a terminação '-tenção' os substantivos que correspondem a verbos derivados do verbo 'ter'[cite: 45].",
      "fundamentacaoErrada": "Como exemplos práticos da aplicação desta regra, temos: manter gera 'manutenção', reter gera 'retenção' e deter gera 'detenção'[cite: 45]. As restantes terminações (como -tenssão ou -tensão) não têm validade gramatical nestes derivados específicos[cite: 45]."
    },
    {
      "pergunta": "A palavra 'imersão' é escrita com a letra 'S'. Qual é a regra morfológica que justifica obrigatoriamente esta grafia?",
      "alternativas": [
        "A) Escrevem-se com 'S' as palavras derivadas de verbos terminados em -erter, -ertir e -ergir.",
        "B) Escrevem-se com 'S' os substantivos derivados de ações terminadas em -to, -tor e -tivo.",
        "C) Escrevem-se com 'S' as palavras derivadas de verbos terminados exclusivamente em -ceder.",
        "D) Escrevem-se com 'S' os vocábulos derivados de verbos terminados em -primir.",
        "E) Escrevem-se com 'S' as palavras resultantes de verbos de conjugação terminada em -pelir."
      ],
      "respostaCorreta": 0,
      "fundamentacaoCerta": "A alternativa A está correta. A regra gramatical prevê expressamente que se escrevem com a letra 'S' as palavras derivadas de verbos terminados em '-erter', '-ertir' e '-ergir'[cite: 46].",
      "fundamentacaoErrada": "É sob esta norma que verbos como 'imergir' e 'converter' originam substantivos grafados com a consoante 'S' (imersão e conversão, respetivamente)[cite: 46, 47]. Os verbos finalizados em '-ceder' originam palavras com '-cess' (excesso)[cite: 48], enquanto verbos com '-to', '-tor' formam palavras com '-ção'[cite: 45]."
    },
    {
      "pergunta": "As palavras finalizadas em -ágio, -égio, -ígio, -ógio, -úgio e -gem são, por regra, grafadas com a letra 'G'. Qual das opções abaixo constitui uma EXCEÇÃO e escreve-se com 'J'?",
      "alternativas": [
        "A) Ferrugem.",
        "B) Coragem.",
        "C) Refúgio.",
        "D) Pajem.",
        "E) Privilégio."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. As palavras 'pajem' e 'lambujem' são exceções clássicas à regra fonética em questão e grafam-se com a letra 'J'[cite: 50].",
      "fundamentacaoErrada": "A norma oficial estabelece que os termos que finalizam em -ágio, -égio, -ígio, -ógio, -úgio e -gem devem ser invariavelmente grafados com 'G', abrangendo palavras comuns como refúgio, privilégio, ferrugem e coragem[cite: 50]."
    },
    {
      "pergunta": "As palavras 'enxada' e 'enchente' iniciam com o prefixo 'en-', mas uma emprega a letra 'X' e a outra o dígrafo 'CH'. Porquê?",
      "alternativas": [
        "A) Porque 'enxada' é uma palavra de origem estrangeira e 'enchente' deriva do vernáculo.",
        "B) A regra dita o uso de X após 'en-', no entanto, 'enchente' deriva da palavra 'cheio' (que tem CH), mantendo a grafia primitiva.",
        "C) Porque 'enchente' é um substantivo abstrato que exige o uso de CH por convenção.",
        "D) A palavra 'enchente' constitui uma gralha ortográfica consagrada pelo uso que o Acordo tolerou.",
        "E) O uso é optativo e poderia grafar-se 'enxente' sem perda de correção."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A palavra 'enchente' é derivada do vocábulo primitivo 'cheio'[cite: 51]. Por conseguinte, a palavra derivada preserva as letras estruturais da palavra de origem, mantendo-se inalterado o uso do 'CH'[cite: 45, 51].",
      "fundamentacaoErrada": "Embora a regra geral dite imperativamente a utilização da letra 'X' em vocábulos iniciados pela sílaba 'enx-' (como 'enxada' e 'enxerto'), as palavras com raízes que já possuem 'CH' constituem exceções perfeitamente lógicas na evolução da língua[cite: 51]."
    },
    {
      "pergunta": "O uso de letras iniciais maiúsculas na expressão 'A Morte' (assumida como uma entidade, e não como um simples evento final) justifica-se gramaticalmente por se tratar de:",
      "alternativas": [
        "A) Um logradouro público ou área geográfica de grande escala.",
        "B) Um evento solene consagrado por comemorações ou rituais oficiais.",
        "C) Um nome comum quando é alvo de um processo de personificação ou individualização.",
        "D) O título autônomo de uma tese, filme, artigo ou peça teatral célebre.",
        "E) Um pronome de tratamento histórico adotado em épocas clássicas."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O uso da letra maiúscula justifica-se plenamente nos nomes comuns sempre que estes são personificados ou assumidos como um ser individualizado, facto aplicável à entidade 'A Morte'[cite: 54, 55].",
      "fundamentacaoErrada": "As palavras em análise não constituem logradouros, pronomes de tratamento ou títulos de obras, casos esses que também exigiriam a letra inicial maiúscula com base em pressupostos ortográficos totalmente distintos[cite: 54]."
    },
    {
      "pergunta": "Segundo as regras de siglação, algumas siglas apresentam letras maiúsculas e minúsculas 'misturadas' porque se consolidaram na língua como exceções. Assinale o grupo que ostenta corretamente estes exemplos:",
      "alternativas": [
        "A) ONU, USP, PUC.",
        "B) UnB, CNPq, EsSA.",
        "C) Uerj, Detran, Masp.",
        "D) BNDES, ICMS.",
        "E) Detran, PM, BB."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. Apesar de a regra geral indicar que as siglas com até três letras sejam totalmente grafadas em maiúsculas (ou que acrónimos compridos tenham apenas a inicial em maiúscula), existem exceções consagradas de forma definitiva na língua[cite: 56].",
      "fundamentacaoErrada": "Siglas mistas como 'UnB', 'CNPq', 'EsSA' e 'EEAr' apresentam intencionalmente uma combinação de letras maiúsculas e minúsculas[cite: 56]. As restantes opções apenas contêm siglas que obedecem à regra de padronização geral (totalmente maiúsculas ou, em caso de acrónimo longo, só a inicial maiúscula)[cite: 56]."
    },
    {
      "pergunta": "Assinale a frase que emprega de forma gramaticalmente irrefutável e correta a expressão 'a par' ou 'ao par':",
      "alternativas": [
        "A) Gostaria de ficar ao par de todos os acontecimentos políticos.",
        "B) Não estou a par desse novo edital lançado pela corporação da PCPE.",
        "C) Mantenha-me rigorosamente ao par das novidades ocorridas na família.",
        "D) O real está a par do valor do dólar nas principais casas de câmbio.",
        "E) Encontro-me totalmente ao par das fofocas que circulam no escritório."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A expressão 'a par' é utilizada para transmitir inequivocamente o sentido de o falante estar 'informado' sobre um assunto (ex: 'Não estou a par desse novo edital')[cite: 61].",
      "fundamentacaoErrada": "A locução prepositiva 'ao par' detém o significado estrito de 'equivalente em valor', sendo utilizada com maior frequência em contextos de natureza financeira e cambial (ex: 'O dólar estava ao par do real')[cite: 61]."
    },
    {
      "pergunta": "Preencha a lacuna com a expressão adequada: 'O diretor de segurança pública discursou __________ das novas perspetivas criminais da cidade.'",
      "alternativas": [
        "A) a cerca",
        "B) há cerca",
        "C) acerca",
        "D) à cerca",
        "E) as cerca"
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A palavra 'acerca' (grafada de forma totalmente unida) é utilizada frequentemente como sinónimo das preposições 'sobre' ou 'a respeito de um assunto' na frase (ex: 'Discutiremos acerca do aumento de seu salário')[cite: 61].",
      "fundamentacaoErrada": "A forma separada 'a cerca' refere-se ao artigo definido 'a' justaposto ao substantivo comum 'cerca' (ex: 'A cerca não resistiu ao vento')[cite: 61]. A expressão 'cerca de' ou 'há cerca de' é empregada para indicar uma perspetiva de medida ou tempo aproximado[cite: 61]."
    }
  ],
  [
    {
      "pergunta": "De acordo com as regras de uso do hífen, como devem ser grafadas as palavras formadas por prefixos terminados em vogal seguidos de palavras iniciadas por 'R' ou 'S'?",
      "alternativas": [
        "A) Mantém-se o hífen obrigatoriamente (ex: anti-social, contra-regra).",
        "B) Retira-se o hífen e a consoante permanece única (ex: antisocial, contraregra).",
        "C) Retira-se o hífen e duplica-se a consoante R ou S (ex: antissocial, contrarregra).",
        "D) O uso do hífen passa a ser facultativo nessas consoantes.",
        "E) Apenas o 'R' se duplica, mantendo o hífen antes do 'S'."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A regra geral do hífen determina que os diferentes se atraem, portanto, vogal não se separa de consoante por hífen[cite: 34]. Além disso, se a consoante após a vogal do prefixo for 'S' ou 'R', ela deve ser obrigatoriamente duplicada, gerando palavras como minissaia, contrarregra e ultrassom[cite: 34, 43, 85].",
      "fundamentacaoErrada": "Qualquer separação por hífen (anti-social) ou junção sem duplicação (antisocial) está incorreta segundo o Novo Acordo Ortográfico[cite: 34, 85]."
    },
    {
      "pergunta": "Assinale a alternativa que traz uma palavra grafada INCORRETAMENTE quanto ao uso do hífen com os prefixos 'bem' e 'mal':",
      "alternativas": [
        "A) Bem-estar.",
        "B) Bem-vindo.",
        "C) Mal-humorado.",
        "D) Malcriado.",
        "E) Mal-feito."
      ],
      "respostaCorreta": 4,
      "fundamentacaoCerta": "A alternativa E está incorreta (gabarito). A regra diz que o prefixo 'mal' aglutina-se sem hífen quando a palavra seguinte for iniciada por consoante, logo, o correto é 'malfeito' (junto e sem hífen)[cite: 40, 86].",
      "fundamentacaoErrada": "Com o prefixo 'bem', o hífen é exigido seja seguido de vogal ou consoante (bem-estar, bem-vindo), exceto com derivados de querer/fazer (benfeito)[cite: 40, 53]. Com 'mal', há hífen antes de vogal ou 'H' (mal-estar, mal-humorado), mas aglutina-se antes de consoante (malcriado)[cite: 40, 86]."
    },
    {
      "pergunta": "No que tange às exceções da regra do hiato, qual destas palavras paroxítonas PERDEU o acento gráfico com o Novo Acordo Ortográfico?",
      "alternativas": [
        "A) Saúde.",
        "B) Piauí.",
        "C) Feiura.",
        "D) Saída.",
        "E) Faísca."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A exceção à regra do hiato define que a letra 'U' ou 'I' tônica não recebe acento quando vier após um ditongo decrescente em uma palavra paroxítona (Ex: fei-u-ra, bai-u-ca)[cite: 24, 31].",
      "fundamentacaoErrada": "As palavras 'saúde', 'saída' e 'faísca' seguem a regra clássica do hiato e continuam acentuadas[cite: 23]. 'Piauí' continua acentuada porque o 'U' e 'I' tônicos após ditongo SÃO acentuados se a palavra for oxítona (última sílaba tônica)[cite: 24, 31]."
    },
    {
      "pergunta": "Sobre as palavras que admitem 'dupla prosódia' (duas pronúncias e grafias corretas registradas), assinale a alternativa VERDADEIRA:",
      "alternativas": [
        "A) Gratuito pode ser pronunciado como 'gratuíto'.",
        "B) Rubrica pode ser pronunciada e acentuada como 'rúbrica'.",
        "C) Réptil pode também ser grafada e pronunciada como 'reptil'.",
        "D) Cérebro admite a pronúncia 'cerebro'.",
        "E) Pudico deve ser acentuada obrigatoriamente como 'púdico'."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. Segundo as gramáticas, a palavra 'réptil' (paroxítona) admite a grafia e pronúncia alternativa 'reptil' (oxítona)[cite: 32]. Outros exemplos incluem acróbata/acrobata e zângão/zangão[cite: 32].",
      "fundamentacaoErrada": "Não existe 'gratuíto' (o correto é gratuito, ditongo)[cite: 10, 32]. Não existe 'rúbrica' (o correto é rubrica, paroxítona)[cite: 32]. Não existe 'púdico' (o correto é pudico, paroxítona)[cite: 32]."
    },
    {
      "pergunta": "Assinale a alternativa cuja formação do substantivo com a letra 'S' obedece corretamente à derivação dos verbos terminados em '-nder' e '-ndir':",
      "alternativas": [
        "A) Compreender - compreenção.",
        "B) Pretender - pretensão.",
        "C) Expandir - expanção.",
        "D) Defender - defenção.",
        "E) Ascender - ascenção."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A regra ortográfica estabelece que os verbos terminados em '-nder' (como pretender) formam substantivos derivados usando a letra 'S' (pretensão)[cite: 47].",
      "fundamentacaoErrada": "Todas as outras alternativas utilizaram indevidamente o 'ç'. As grafias corretas são: compreensão, expansão, defesa/defensivo e ascensão[cite: 47]."
    },
    {
      "pergunta": "A regra define que verbos terminados em '-ceder' geram derivados com '-cess-' (ex: exceder = excesso). Qual das palavras abaixo é uma notória EXCEÇÃO, pois não deriva dessa raiz e é grafada com 'ç'?",
      "alternativas": [
        "A) Sucesso.",
        "B) Processo.",
        "C) Concessão.",
        "D) Exceção.",
        "E) Antecessor."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A palavra 'exceção' é uma das mais cobradas em concursos. Ela não deriva de um verbo em '-ceder', mas sim do termo 'exceto', por isso é grafada com 'ç' e não com 'ss'[cite: 46, 49].",
      "fundamentacaoErrada": "As palavras concessão (conceder), sucesso (suceder), processo (proceder) e antecessor (anteceder) seguem perfeitamente a regra do '-cess-'[cite: 49]."
    },
    {
      "pergunta": "A regra geral indica que palavras iniciadas pelas sílabas 'mex-' ou 'enx-' são escritas com X. Assinale a alternativa que traz, respectivamente, uma exceção clássica para cada uma dessas duas sílabas iniciais:",
      "alternativas": [
        "A) Mexilhão e enxada.",
        "B) Mecha e enchente.",
        "C) Mexer e enxerto.",
        "D) Mexerica e enxergar.",
        "E) Ameixa e charco."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A palavra 'mecha' (de cabelo) é a principal exceção à regra do 'mex-'[cite: 52]. Já 'enchente' e 'encharcar' são exceções à regra do 'enx-' porque derivam de palavras raízes que já possuem 'ch' (cheio e charco, respectivamente)[cite: 52].",
      "fundamentacaoErrada": "As palavras mexilhão, enxada, mexer, enxerto, mexerica e enxergar seguem perfeitamente a regra geral do uso do X após 'mex-' e 'enx-'[cite: 52]."
    },
    {
      "pergunta": "Após a Reforma Ortográfica, a imensa maioria dos acentos diferenciais foi abolida. Qual das alternativas abaixo apresenta palavras que MANTIVERAM obrigatoriamente o acento diferencial?",
      "alternativas": [
        "A) Pelo (verbo) e pêlo (substantivo).",
        "B) Para (preposição) e pára (verbo).",
        "C) Pode (presente) e pôde (pretérito perfeito).",
        "D) Ideia (singular) e idéia (plural).",
        "E) Voo (substantivo) e vôo (verbo)."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O acento diferencial de timbre foi mantido no verbo PODER para diferenciar a 3ª pessoa do passado ('ele pôde') da 3ª pessoa do presente ('ele pode')[cite: 26, 27].",
      "fundamentacaoErrada": "Os acentos diferenciais foram abolidos em palavras homógrafas como pelo/pêlo e para/pára[cite: 27, 44]. Ditongos abertos em paroxítonas (ideia) e hiatos com vogais repetidas (voo, enjoo) também perderam o acento definitivamente[cite: 24, 29]."
    },
    {
      "pergunta": "O acento diferencial também é usado para marcar a concordância de número (singular x plural) nos verbos 'ter' e 'vir'. Assinale a frase CORRETA:",
      "alternativas": [
        "A) Os auditores do tribunal não intervém na decisão local.",
        "B) O governo federal mantêm um orçamento de emergência.",
        "C) As crianças têm medo do escuro.",
        "D) Aquele aluno vêm sofrendo com as notas.",
        "E) Nossos estoques não contem mercadorias vencidas."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O verbo 'ter' no plural deve receber o acento circunflexo diferencial (Eles têm) para concordar com o sujeito plural 'As crianças'[cite: 26, 27].",
      "fundamentacaoErrada": "A letra A está incorreta (deveria ser 'intervêm' no plural)[cite: 27]. A letra B está incorreta (deveria ser 'mantém' no singular)[cite: 26]. A letra D está incorreta (deveria ser 'vem' no singular)[cite: 26]. A letra E está incorreta (deveria ser 'contêm' no plural)[cite: 29]."
    },
    {
      "pergunta": "Assinale a alternativa que traz um ERRO quanto ao uso de letras iniciais maiúsculas ou minúsculas:",
      "alternativas": [
        "A) Moramos próximos à Avenida Paulista.",
        "B) Estudamos a disciplina de Português e Matemática.",
        "C) Viajaremos no feriado da Sexta-Feira Santa.",
        "D) Eles nasceram na região nordeste do país.",
        "E) A Morte foi a personagem principal daquele conto."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está incorreta. Quando os pontos cardeais indicam as grandes regiões do Brasil (como Nordeste e Sul), eles devem ser obrigatoriamente grafados com letra maiúscula inicial (Região Nordeste)[cite: 55].",
      "fundamentacaoErrada": "Logradouros públicos (Avenida Paulista) exigem maiúscula[cite: 55]. Ramos do conhecimento/disciplinas (Português) exigem maiúscula[cite: 55, 56]. Datas históricas/religiosas (Sexta-Feira Santa) exigem maiúscula[cite: 55]. Nomes comuns personificados (a Morte) exigem maiúscula[cite: 55]."
    },
    {
      "pergunta": "De acordo com o Manual de Redação, qual é a forma correta de grafar o plural das siglas?",
      "alternativas": [
        "A) Com um apóstrofo e 's' minúsculo (ex: CPF's).",
        "B) Repetindo-se a letra final (ex: CPFF).",
        "C) Apenas com um 's' minúsculo simples no final (ex: CPFs).",
        "D) Siglas não possuem forma no plural na língua portuguesa.",
        "E) Com a letra 'S' em maiúsculo (ex: CPFS)."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A regra oficial determina que o plural de siglas se faz simplesmente com o acréscimo de um 's' minúsculo ao final da sigla, sem nenhum outro sinal de pontuação (Ex: PDFs, PUCs, UPPs)[cite: 57].",
      "fundamentacaoErrada": "O uso de apóstrofo (CPF's) ou de 'S' maiúsculo (CPFS) configura erro gramatical nas normas da língua portuguesa oficial[cite: 57]."
    },
    {
      "pergunta": "Assinale a alternativa que preenche corretamente a lacuna: 'O local do crime fica ___ dois quilômetros da base. O fato ocorreu ___ cerca de cinco horas.'",
      "alternativas": [
        "A) há / a",
        "B) a / há",
        "C) a / a",
        "D) há / há",
        "E) à / há"
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A preposição 'a' é usada para expressar distância física (fica a dois quilômetros) ou tempo futuro[cite: 58]. O verbo 'há' (do verbo haver) é usado para indicar tempo passado/decorrido (ocorreu há cinco horas)[cite: 58, 62].",
      "fundamentacaoErrada": "Inverter a ordem (usar 'há' para distância e 'a' para passado) altera completamente a coerência e as regras do verbo haver impessoal[cite: 58]."
    },
    {
      "pergunta": "Na diferença semântica e ortográfica entre 'Trás' e 'Traz', assinale a frase com o uso gramatical INCORRETO:",
      "alternativas": [
        "A) Ele sempre traz muita alegria para a turma.",
        "B) Chegue um pouco mais para trás, por favor.",
        "C) Não olhe para traz quando estiver correndo.",
        "D) Essa atitude só traz dor de cabeça.",
        "E) Passamos pela parte de trás do prédio."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está incorreta. A palavra 'traz' (com Z) é conjugação do verbo trazer (ação de levar/portar)[cite: 62, 64]. O correto para indicar lugar ou direção oposta à frente é o advérbio 'trás' (com S e acento), logo o certo seria: não olhe para trás[cite: 62].",
      "fundamentacaoErrada": "As sentenças A e D estão corretas pois usam 'traz' como verbo (ele traz alegria/dor de cabeça)[cite: 62]. As sentenças B e E usam corretamente o advérbio de lugar 'trás' (para trás, parte de trás)[cite: 62]."
    },
    {
      "pergunta": "Qual é a diferença correta de aplicação para as palavras compostas 'não' e 'quase' em relação ao uso do hífen?",
      "alternativas": [
        "A) Devem ser sempre grafadas com hífen (não-fumante).",
        "B) Devem ser sempre aglutinadas (nãofumante).",
        "C) Devem ser grafadas com hífen apenas antes de vogais.",
        "D) Devem ser grafadas separadamente, sem hífen (não fumante).",
        "E) O hífen é facultativo e depende da origem da segunda palavra."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A regra prevê que não se deve usar hífen nas locuções compostas pelos elementos 'não' e 'quase'. Elas atuam como palavras independentes e separadas (Exemplos: não agressão, não fumante, quase delito)[cite: 37].",
      "fundamentacaoErrada": "A imposição de hifens (não-agressão) estava presente em convenções mais antigas, mas a regra consolidada determina o afastamento sem hífen de ligação[cite: 37]."
    },
    {
      "pergunta": "Por qual motivo locuções como 'dia a dia', 'corpo a corpo' e 'face a face' NÃO possuem hífen?",
      "alternativas": [
        "A) Porque a segunda palavra termina e começa por vogal.",
        "B) Porque as palavras perderam a noção de composição histórica.",
        "C) Porque são palavras idênticas separadas por um elemento de ligação (preposição).",
        "D) Porque referem-se a categorias do tempo cronológico.",
        "E) Porque a primeira palavra sofre inflexão de gênero."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A lógica do Acordo Ortográfico define que a preposição já atua como um 'elemento conector' natural das palavras. Portanto, não se usa hífen em palavras compostas com elemento de ligação (ex: dia a dia, cão de guarda, cara de pau)[cite: 37].",
      "fundamentacaoErrada": "Se locuções de palavras repetidas NÃO tiverem a preposição ligando-as, aí sim exige-se o hífen (como em corre-corre, pega-pega e bate-boca)[cite: 37]."
    },
    {
      "pergunta": "Segundo as tendências adotadas pelo Cebraspe e outras bancas principais, palavras como 'história', 'série' e 'médio' devem ser consideradas primariamente como:",
      "alternativas": [
        "A) Proparoxítonas aparentes, de forma exclusiva e definitiva.",
        "B) Oxítonas finalizadas em semivogal isolada.",
        "C) Monossílabos tônicos por contração silábica.",
        "D) Paroxítonas terminadas em ditongo crescente.",
        "E) Proparoxítonas reais finalizadas em hiato."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. Embora exista a teoria minoritária das 'proparoxítonas aparentes' (me-mó-ri-a), a imensa maioria das bancas de concurso continua cobrando e gabaritando essas palavras clássicas como PAROXÍTONAS TERMINADAS EM DITONGO CRESCENTE (me-mó-ria)[cite: 19, 20].",
      "fundamentacaoErrada": "O candidato só deve marcar opções relacionadas a 'proparoxítonas eventuais/aparentes' caso a questão direcione explicitamente para essa segunda teoria. Em abordagens gerais, a regra das paroxítonas finalizadas em ditongo predomina amplamente[cite: 20, 21]."
    },
    {
      "pergunta": "Sobre o uso do pronome 'que' interrogativo (por quê / o quê), qual é a principal regra que exige o seu acento circunflexo?",
      "alternativas": [
        "A) Estar posicionado logo no início do período oracional.",
        "B) Substituir obrigatoriamente um substantivo abstrato na frase.",
        "C) Ocorrer em final de período ou posicionado imediatamente antes de uma pausa/pontuação.",
        "D) Estar antecedido por qualquer tipo de pronome demonstrativo.",
        "E) Quando atuar estritamente como pronome relativo na oração subordinada."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O pronome 'que', atuando como interrogativo, é acentuado (quê) quando é tonificado por estar no final da frase ou imediatamente antes de uma pausa/sinal de pontuação (ex: 'Nunca fumou e morreu de câncer. Por quê?')[cite: 59, 72].",
      "fundamentacaoErrada": "Quando está no início ou meio da frase sem pontuação obstativa, ele permanece átono e sem acento (Por que você fez isso?)[cite: 58, 60]."
    },
    {
      "pergunta": "Na união de falsos prefixos como 'geo', 'hidro' e 'bio', qual letra na segunda palavra obriga OBRIGATORIAMENTE o uso do hífen, além das letras idênticas?",
      "alternativas": [
        "A) A letra R.",
        "B) A letra S.",
        "C) A letra M.",
        "D) A letra H.",
        "E) A letra P."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. Por regra transversal do Acordo Ortográfico, além da separação de letras iguais (bio-óleo), o hífen é terminantemente obrigatório sempre que a segunda palavra for iniciada pela letra 'H' (geo-história, bio-hidrogênio, hidro-halogenação)[cite: 38].",
      "fundamentacaoErrada": "Se a palavra iniciar por 'R' ou 'S', aplica-se a regra de dobrar a consoante (biorreator, biossatélite), não a de utilizar o hífen[cite: 38]."
    },
    {
      "pergunta": "Assinale a alternativa em que a palavra destacada NÃO perdeu o acento agudo com o Novo Acordo Ortográfico:",
      "alternativas": [
        "A) As velhas IDEIAS do partido não funcionam mais.",
        "B) O filme apresentou um ser ANDROIDE muito avançado.",
        "C) O CAPITEL de sua coluna sofreu erosão severa.",
        "D) Aquela atitude foi digna de um grande HERÓI.",
        "E) A COLMEIA produziu muito mel nesta estação."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A regra definiu que os ditongos abertos ('ei' e 'oi') perderam o acento APENAS na posição de palavras paroxítonas[cite: 17, 18]. Como a palavra 'he-rói' é uma palavra OXÍTONA (sílaba tônica no final), ela MANTÉM seu acento agudo[cite: 18].",
      "fundamentacaoErrada": "As palavras i-dei-a, an-droi-de e col-mei-a são paroxítonas e, por isso, perderam seus acentos[cite: 17, 18]."
    },
    {
      "pergunta": "No contexto da prefixação, o prefixo 'co-' possui um comportamento muito específico e amplamente cobrado em provas. Assinale a regra correta:",
      "alternativas": [
        "A) Aglutina-se sem hífen, mesmo que a palavra seguinte comece com a letra 'O'.",
        "B) Exige hífen sempre que a palavra seguinte iniciar com qualquer vogal.",
        "C) Perde a letra 'o' se a segunda palavra começar com a letra 'a'.",
        "D) Sempre exige hífen, independente da letra inicial da palavra posterior.",
        "E) Atua com hífen antes de 'R' ou 'S' sem dobrá-las."
      ],
      "respostaCorreta": 0,
      "fundamentacaoCerta": "A alternativa A está correta. O prefixo 'co-' é uma grande exceção à regra de separar vogais iguais. Ele se aglutina totalmente à próxima palavra, mesmo que ela comece com 'O', formando palavras unidas como coobrigado, coautor e cooperativa[cite: 35, 43, 84].",
      "fundamentacaoErrada": "Quando seguido de 'R' ou 'S', ele também não recebe hífen e dobra a consoante normalmente (corréu)[cite: 38]. O uso de 'co-autor' ou 'co-obrigado' está errado segundo o Acordo atual[cite: 38, 84]."
    }
  ],
  [
    {
      "pergunta": "(MPE-GO) Assinale a alternativa em que não há erro de grafia nas palavras apresentadas:",
      "alternativas": [
        "A) Espontâneo, simplismente, alarido, frugal.",
        "B) Exceção, privilégio, supérfluo, empecilho.",
        "C) Ascensão, excessão, impencilho, subsídio.",
        "D) Mexer, acensão, subcídio, espontâneo.",
        "E) Ardilozo, frugal, engodar, corrupção."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. Todas as palavras foram grafadas de acordo com a norma padrão (exceção, privilégio, supérfluo e empecilho)[cite: 47].",
      "fundamentacaoErrada": "As outras alternativas trazem erros clássicos de ortografia cobrados em concurso, como 'simplismente' (simplesmente), 'excessão' (exceção), 'impencilho' (empecilho) e 'ardilozo' (ardiloso)[cite: 47]."
    },
    {
      "pergunta": "Sobre o uso correto das expressões 'mal' e 'mau', assinale a frase correta:",
      "alternativas": [
        "A) Ele é considerado um mal aluno pelos professores.",
        "B) O mau da sociedade atual é a corrupção generalizada.",
        "C) Mal cheguei em casa, fui interrogado sobre o ocorrido.",
        "D) Fui muito mau na prova de raciocínio lógico ontem.",
        "E) Ela agiu de mau humor e com muita mal-vontade."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A palavra 'mal' atua aqui como uma conjunção temporal com sentido de 'logo que' (logo que cheguei)[cite: 58].",
      "fundamentacaoErrada": "'Mau' é um adjetivo e representa o oposto de 'bom' (ex: mau aluno)[cite: 58]. 'Mal' é um advérbio ou substantivo e representa o oposto de 'bem' (ex: o mal da sociedade, fui mal na prova)[cite: 58]."
    },
    {
      "pergunta": "(SEPLAG-RECIFE) Assinale a alternativa que apresenta erro gramatical no uso de 'onde' ou 'aonde':",
      "alternativas": [
        "A) Aonde você quer chegar com essa atitude desrespeitosa?",
        "B) Onde você mora atualmente desde que se mudou?",
        "C) Na antiguidade clássica, onde o intento da pintura prevalecia...",
        "D) Aonde quer que eu vá, levo você no meu olhar.",
        "E) O parque onde costumo correr aos domingos está fechado."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está incorreta (logo, é o gabarito da questão). O pronome 'onde' deve ser usado apenas para indicar um lugar físico[cite: 63, 90]. A expressão 'antiguidade clássica' refere-se a tempo, o que torna o uso de 'onde' inadequado[cite: 63, 90].",
      "fundamentacaoErrada": "'Onde' é usado com verbos que pedem preposição 'em' e indicam lugar fixo (morar, estar)[cite: 61]. 'Aonde' é usado com verbos que pedem preposição 'a', indicando ideia de movimento (chegar, ir)[cite: 61]."
    },
    {
      "pergunta": "Assinale a alternativa em que o uso das parônimas Cessão, Sessão ou Seção está CORRETO no contexto:",
      "alternativas": [
        "A) A sessão de roupas infantis fica no segundo andar da loja.",
        "B) O presidente assinou a seção do terreno para a construção da escola.",
        "C) A sessão legislativa vai atrasar novamente devido aos protestos.",
        "D) Fomos à cessão de cinema das 20h para ver o lançamento.",
        "E) A seção de direitos autorais foi concluída no cartório."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A palavra 'sessão' refere-se ao período de tempo que dura uma reunião ou atividade (ex: sessão legislativa, sessão de cinema, sessão de terapia)[cite: 63].",
      "fundamentacaoErrada": "'Cessão' com 'C' é o ato de ceder, doar ou transferir direitos (cessão de terreno)[cite: 63]. 'Seção' com 'ç' é o ponto, setor ou local onde algo foi dividido em um estabelecimento (seção de roupas infantis)[cite: 63]."
    },
    {
      "pergunta": "(TRE-PA) Analise a frase: 'É possível que os noivos viajem e façam a viagem de seus sonhos.' Sobre a ortografia das palavras destacadas, é correto afirmar que:",
      "alternativas": [
        "A) Ambas deveriam ser obrigatoriamente escritas com 'j'.",
        "B) Ambas deveriam ser obrigatoriamente escritas com 'g'.",
        "C) Estão corretas, pois 'viajem' é verbo e 'viagem' é substantivo.",
        "D) Estão incorretas, pois a regra determina o uso do 'g' para verbos e substantivos.",
        "E) O texto possui erro pois 'viajem' atua como substantivo na frase."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. 'Viajem' com 'J' é a conjugação no subjuntivo do verbo 'viajar' (que eles viajem)[cite: 51, 53]. Já 'viagem' com 'G' atua como substantivo (a viagem)[cite: 51, 53].",
      "fundamentacaoErrada": "A regra determina que palavras terminadas em '-gem' são grafadas com 'G' (a viagem, a coragem, a ferrugem)[cite: 51]. Porém, os verbos com raiz terminada em '-jar' mantêm o 'J' em toda a sua conjugação para manter o som (viajar -> viajem)[cite: 50, 51]."
    },
    {
      "pergunta": "Qual das palavras abaixo representa uma clássica EXCEÇÃO à regra ortográfica do uso do 'X' após ditongo?",
      "alternativas": [
        "A) Ameixa.",
        "B) Peixe.",
        "C) Queixa.",
        "D) Recauchutar.",
        "E) Feixe."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. As palavras 'recauchutar' e 'guache' são exceções notórias à regra de se usar 'x' após ditongos, sendo grafadas com o dígrafo 'ch'[cite: 52].",
      "fundamentacaoErrada": "A regra geral de ortografia dita que, imediatamente após um ditongo, deve-se escrever com a letra 'X'. Isso ocorre em ameixa, peixe, queixa, feixe, frouxo e baixo[cite: 52]."
    },
    {
      "pergunta": "Sobre as expressões 'ao invés de' e 'em vez de', assinale a frase com o uso gramatical INADEQUADO:",
      "alternativas": [
        "A) Ao invés de chorar copiosamente, ela sorriu para todos.",
        "B) Em vez de ir ao cinema hoje, fomos passear no teatro.",
        "C) Ao invés de comprar maçãs no mercado, ele comprou peras.",
        "D) Ao invés de subir para o quarto, ele desceu as escadas.",
        "E) Em vez de ficar em casa descansando, decidiu sair com os amigos."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está incorreta (gabarito). A expressão 'ao invés de' significa fazer exatamente o contrário (usada com ideias antagônicas)[cite: 65]. Maçãs e peras não são opostos, logo o correto seria 'em vez de' (uma coisa no lugar da outra)[cite: 65].",
      "fundamentacaoErrada": "'Ao invés de' deve ser restrito a ideias diametralmente opostas, como chorar/sorrir e subir/descer[cite: 65]. A expressão 'em vez de' serve para qualquer tipo de substituição, sendo a opção mais abrangente e segura nas redações discursivas[cite: 65]."
    },
    {
      "pergunta": "Preencha a lacuna corretamente: 'Minhas ideias inovadoras de gestão vão _________ seu raciocínio conservador, gerando debates acalorados nas reuniões.'",
      "alternativas": [
        "A) a encontro de",
        "B) ao encontro a",
        "C) de encontro de",
        "D) ao encontro de",
        "E) de encontro a"
      ],
      "respostaCorreta": 4,
      "fundamentacaoCerta": "A alternativa E está correta. A locução 'de encontro a' indica oposição, choque, colisão ou discordância (ideias inovadoras chocando-se com raciocínio conservador)[cite: 65].",
      "fundamentacaoErrada": "A locução 'ao encontro de' indica concordância, favorabilidade ou caminhar na mesma direção (ideia de apoio)[cite: 65]. Como o contexto da frase mostra um choque de ideias que gera debate acalorado, o uso adequado é 'de encontro a'[cite: 65]."
    },
    {
      "pergunta": "(UFPR) Assinale a alternativa em que a grafia da expressão sublinhada (uso de 'a fim' vs 'afim') foi empregada INCORRETAMENTE.",
      "alternativas": [
        "A) Ele não está tão afim de você ultimamente.",
        "B) O espanhol é uma língua afim com o idioma português.",
        "C) O pai se sacrifica diariamente a fim de dar uma vida melhor à filha.",
        "D) Os parentes e afins compareceram em peso à festa.",
        "E) Ana e eu não temos negócios afins ou qualquer sociedade."
      ],
      "respostaCorreta": 0,
      "fundamentacaoCerta": "A alternativa A está incorreta. A locução prepositiva que indica finalidade, propósito ou interesse em alguém é 'a fim de', que deve ser obrigatoriamente escrita de forma separada[cite: 61, 65].",
      "fundamentacaoErrada": "A palavra 'afim' (escrita junto) atua como um adjetivo e significa algo que é semelhante, correlato ou possui afinidade (ex: línguas afins, parentes afins, assuntos afins)[cite: 62, 65]."
    },
    {
      "pergunta": "De acordo com as regras oficiais de uso de letras maiúsculas e minúsculas, assinale a opção INCORRETA:",
      "alternativas": [
        "A) O Estado do Rio de Janeiro aprovou a nova legislação penal.",
        "B) Os estados do nordeste sofreram intensamente com a forte seca.",
        "C) O presidente brasileiro viajou em comitiva para o Leste Europeu.",
        "D) Os ventos sopram do Norte com muita força nesta época do ano.",
        "E) Ela atualmente cursa a disciplina de Matemática Avançada."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está incorreta. Segundo as regras de ortografia, quando os pontos cardeais indicam apenas direções adjetivas (ex: vento norte, zona leste, litoral sul), eles devem ser grafados obrigatoriamente com letras minúsculas[cite: 55].",
      "fundamentacaoErrada": "As letras maiúsculas são exigidas em pontos cardeais quando estes indicam grandes regiões (como Leste Europeu ou Nordeste)[cite: 55]. Disciplinas e ramos do conhecimento (Matemática, Direito, Medicina) também exigem inicial maiúscula[cite: 55, 56]. A palavra 'Estado' é grafada com maiúscula ao denotar uma entidade política[cite: 55]."
    },
    {
      "pergunta": "Os vocábulos 'África', 'Atlântico', 'médico' e 'lâmpada' são acentuados com base em qual regra de acentuação gráfica?",
      "alternativas": [
        "A) São paroxítonas terminadas em vogal tônica.",
        "B) São oxítonas terminadas nas vogais A, E, O.",
        "C) Todas são proparoxítonas e, por regra, recebem acento.",
        "D) Trata-se da aplicação direta da regra do hiato.",
        "E) São todas paroxítonas terminadas em ditongo oral."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A regra é impositiva e não possui exceções: todas as palavras classificadas como proparoxítonas (aquelas em que a sílaba tônica recai sobre a antepenúltima sílaba) recebem acento gráfico[cite: 19, 70].",
      "fundamentacaoErrada": "A regra geral das proparoxítonas prevalece sobre qualquer outra terminação ou regra de separação silábica da palavra. Portanto, não importa com qual letra a palavra termine, se a tônica for a antepenúltima, leva acento[cite: 19]."
    },
    {
      "pergunta": "(PREF. IRATI-SC) Marque a alternativa que apresenta todas as palavras escritas corretamente em relação ao uso de J e G.",
      "alternativas": [
        "A) giboia, jiló, jipe, hoje.",
        "B) jiboia, giló, jipe, hoje.",
        "C) jiboia, jiló, gipe, hoge.",
        "D) jiboia, jiló, jipe, hoje.",
        "E) giboia, jiló, jipe, hoge."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. Escrevem-se obrigatoriamente com a letra 'J' as palavras de origem tupi, indígena, africana ou popular, tais como 'jiboia', 'jiló', 'jeca' e 'pajé'[cite: 51, 52].",
      "fundamentacaoErrada": "As palavras 'jipe' (uma adequação para o português da palavra inglesa jeep) e 'hoje' (uma evolução histórica da palavra latina hoc die) também são grafadas com 'J', contrariando as demais alternativas que utilizam 'G'[cite: 52]."
    },
    {
      "pergunta": "Conforme as regras de emprego do 'ç' e do 's', escrevem-se com '-ção' as palavras derivadas de vocábulos terminados em:",
      "alternativas": [
        "A) -nder e -ndir.",
        "B) -erter, -ertir e -ergir.",
        "C) -to, -tor e -tivo.",
        "D) -pelir e -correr.",
        "E) -primir e -meter."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A regra ortográfica estabelece que palavras derivadas de termos finalizados em to, tor e tivo recebem o sufixo '-ção' (Exemplos práticos: erudito gera erudição; redator gera redação; intuitivo gera intuição)[cite: 46].",
      "fundamentacaoErrada": "Palavras derivadas de '-nder' e '-ndir' geram o sufixo '-são' com S (compreender -> compreensão)[cite: 47]. Já os verbos terminados em '-primir' geram substantivos com o dígrafo '-pressão' com SS (imprimir -> impressão)[cite: 49, 50]."
    },
    {
      "pergunta": "Assinale a alternativa que preenche adequadamente a lacuna: 'A piada contada pelo humorista não foi inteligente, __________ engraçada.'",
      "alternativas": [
        "A) tão pouco",
        "B) tampouco",
        "C) tão-pouco",
        "D) tam pouco",
        "E) tão pouca"
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. O vocábulo 'tampouco' (escrito em uma única palavra) atua gramaticalmente como um advérbio equivalente a expressões como 'também não' ou 'nem'[cite: 62].",
      "fundamentacaoErrada": "A locução 'tão pouco' (escrita separadamente) atua como advérbio mais pronome, indicando intensidade atrelada a quantidade (Ex: Como tão pouco ultimamente, não sei por que engordo)[cite: 62]. Na frase, a clara intenção é dizer 'nem engraçada'[cite: 62]."
    },
    {
      "pergunta": "De acordo com as regras de acentuação, por que palavras como 'Raul', 'juiz' e 'ruim' NÃO são acentuadas, enquanto 'saúde' e 'países' SÃO acentuadas?",
      "alternativas": [
        "A) Porque as palavras 'Raul' e 'juiz' recebem classificação de oxítonas puras.",
        "B) Porque nelas o 'I' ou 'U' tônico do hiato não está sozinho na sílaba nem seguido da letra 'S'.",
        "C) Porque são consideradas gramaticalmente palavras de origem estrangeira.",
        "D) Porque a regra específica do hiato só se aplica a palavras paroxítonas.",
        "E) Porque as vogais ocorrem imediatamente após a formação de um ditongo decrescente."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. A regra do hiato manda acentuar as letras I ou U tônicas somente quando estas formam sílabas isoladas sozinhas (como em sa-ú-de) ou são acompanhadas exclusivamente pela letra S (como em pa-í-ses)[cite: 23].",
      "fundamentacaoErrada": "Nas palavras Ra-ul, ju-iz e ru-im, percebe-se na separação silábica que as vogais I e U formam sílabas acompanhadas das letras L, Z e M, respectivamente. Portanto, a regra de acentuação do hiato não se aplica a elas[cite: 23, 24]."
    },
    {
      "pergunta": "Sobre o uso do hífen na união de prefixos antes de palavras iniciadas pela letra 'H', assinale a afirmação correta baseada no Acordo Ortográfico:",
      "alternativas": [
        "A) O uso do hífen tornou-se opcional antes da letra 'H'.",
        "B) A letra 'H' deve ser suprimida para que a palavra seja aglutinada.",
        "C) A regra estabelece que nunca se deve usar hífen antes da letra 'H'.",
        "D) A regra determina que sempre se usa hífen antes de palavra iniciada por 'H'.",
        "E) Apenas se usa hífen com 'H' quando acompanhado dos prefixos 'bem' e 'mal'."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta. A regra da língua portuguesa é taxativa: quando se usa um prefixo antes de uma palavra que inicia com 'H', obrigatoriamente há a presença do hífen (exemplos: anti-higiênico, pré-história, super-homem, sobre-humano)[cite: 38].",
      "fundamentacaoErrada": "A única exceção a essa regra diz respeito a algumas formações com os prefixos 'des-' e 'in-' nas quais, por questões de evolução da língua, a segunda palavra perdeu historicamente a letra H inicial, como em desumano (des + humano) e inábil[cite: 38]."
    },
    {
      "pergunta": "Assinale a alternativa que traz APENAS palavras formadas por derivação sufixal que se escrevem corretamente com o dígrafo '-press-':",
      "alternativas": [
        "A) imprimir, comprimir, deprimir.",
        "B) anteceder, exceder, conceder.",
        "C) agredir, progredir, transgredir.",
        "D) comprometer, intrometer, remeter.",
        "E) reter, deter, manter."
      ],
      "respostaCorreta": 0,
      "fundamentacaoCerta": "A alternativa A está correta. A regra determina que todos os vocábulos derivados de verbos terminados em '-primir' são obrigatoriamente grafados com a terminação '-press-' (exemplos práticos: impressão, compressa, depressão e depressivo)[cite: 49, 50].",
      "fundamentacaoErrada": "Verbos terminados na estrutura '-ceder' geram palavras com '-cess-' (como em sucesso e excesso)[cite: 49]. Verbos terminados em '-gredir' geram termos com '-gress-' (como agressão)[cite: 50]. E verbos em '-meter' formam '-miss-' ou '-mess-' (como em promessa e demissão)[cite: 50]."
    },
    {
      "pergunta": "Segundo o Manual de Redação, qual é a regra geral para a correta grafia de siglas que possuem mais de três letras e podem ser pronunciadas como palavras inteiras (ex: Detran)?",
      "alternativas": [
        "A) Elas devem ser obrigatoriamente grafadas com todas as letras em minúsculo.",
        "B) Por terem mais de três letras, apenas a primeira letra da sigla será maiúscula.",
        "C) Todas as letras devem ser sempre maiúsculas, independente da pronúncia ou tamanho.",
        "D) A sigla deve sempre possuir pontos gramaticais separando cada uma de suas letras.",
        "E) O uso da letra maiúscula é de natureza puramente estética e opcional."
      ],
      "respostaCorreta": 1,
      "fundamentacaoCerta": "A alternativa B está correta. Siglas que possuem mais de três letras e são pronunciadas como uma palavra inteira (fenômeno conhecido como acrônimo) recebem, por regra, apenas a primeira letra grafada em maiúscula (Exemplos: Detran, Uerj, Suframa)[cite: 57].",
      "fundamentacaoErrada": "Siglas curtas de até três letras devem ser grafadas de forma totalmente maiúscula (ONU, PM, USP)[cite: 57]. Se a sigla longa (mais de 3 letras) não forma uma palavra e precisa ser pronunciada soletrando letra por letra (BNDES, CPMF), ela também é escrita totalmente em maiúscula[cite: 57]."
    },
    {
      "pergunta": "(ITAIPU BINACIONAL) Assinale a alternativa em que as formas verbais estão grafadas corretamente em conformidade com a regra do acento diferencial de plural:",
      "alternativas": [
        "A) Nem todos os pesados armários contém livros.",
        "B) Diversas iniciativas empresariais compõe um cenário novo.",
        "C) Muitos estudantes atuais não retém as informações ouvidas.",
        "D) O aparelho tecnológico mantem o usuário altamente conectado.",
        "E) Os especialistas veem com bons olhos a iniciativa de jogos."
      ],
      "respostaCorreta": 4,
      "fundamentacaoCerta": "A alternativa E está correta. Com o advento do Novo Acordo Ortográfico, palavras que apresentam hiatos com letras repetidas (como leem, deem, veem e voo) perderam definitivamente o uso do acento circunflexo[cite: 29].",
      "fundamentacaoErrada": "Os verbos 'ter', 'vir' e todos os seus derivados (manter, conter, reter) devem receber acento agudo quando usados no singular (ele mantém / contém) e acento circunflexo quando flexionados para o plural (eles mantêm / contêm)[cite: 26, 29]. As outras opções apresentam erros por falta do acento circunflexo pluralizador."
    },
    {
      "pergunta": "Qual é a fundamentação oficial para que palavras como 'girassol', 'mandachuva' e 'paraquedas' NÃO recebam hífen na sua formação?",
      "alternativas": [
        "A) Porque o prefixo termina em vogal enquanto a segunda palavra inicia com consoante.",
        "B) Porque as regras tratam essas palavras especificamente como espécies botânicas raras.",
        "C) Porque os falantes perderam, em certa medida, a noção de composição da palavra original.",
        "D) Porque tratam-se de locuções cristalizadas que possuem uma preposição oculta no meio.",
        "E) Porque o mais recente acordo ortográfico decidiu extinguir completamente todos os hifens."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. A regra oficial estabelece textualmente que certos compostos, nos quais o falante perdeu a noção de composição original (ou seja, não pensamos mais nelas como duas palavras separadas, mas como uma única entidade), devem ser obrigatoriamente grafados de forma aglutinada sem hífen[cite: 41, 42].",
      "fundamentacaoErrada": "Espécies botânicas e zoológicas (como os termos bem-te-vi e couve-flor) ainda continuam recebendo hífen normalmente[cite: 37]. Termos como 'mandachuva' e 'paraquedas' não são prefixos isolados unidos a palavras comuns, mas sim justaposições verbais que se fundiram organicamente ao longo do tempo[cite: 42]."
    }
  ],
  [
    {
      "pergunta": "(Prefeitura de Joinville-SC) São acentuadas graficamente de acordo com a mesma regra de acentuação gráfica as palavras:",
      "alternativas": [
        "A) gênero, infância e lê.",
        "B) é, só e será.",
        "C) próprios, indivíduo e sequência.",
        "D) décadas, acadêmicas e permitirá.",
        "E) experiências, literários e também."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. As palavras 'próprios', 'indivíduo' e 'sequência' são acentuadas pelo mesmo motivo: todas são paroxítonas terminadas em ditongo[cite: 70].",
      "fundamentacaoErrada": "Nas outras opções as regras se misturam: 'gênero', 'acadêmicas' e 'décadas' são proparoxítonas; 'é', 'lê' e 'só' são monossílabos tônicos; e 'será', 'permitirá' e 'também' são oxítonas terminadas em A, E e EM[cite: 70]."
    },
    {
      "pergunta": "(TRE-PA) Quanto às regras de ortografia e hífen, assinale a alternativa em que há uma palavra grafada incorretamente.",
      "alternativas": [
        "A) super-homem, sobrenatural, cosseno.",
        "B) cooperador, coexistente, agroindustrial.",
        "C) anti-inflacionário, pan-americano, autoescola.",
        "D) girassol, hiper-ativo, recém-casado.",
        "E) micro-ondas, super-resistente, contrarregra."
      ],
      "respostaCorreta": 3,
      "fundamentacaoCerta": "A alternativa D está correta, pois aponta o erro em 'hiper-ativo'. Pela regra geral, só usamos hífen para separar letras iguais. O prefixo 'hiper' termina em 'r' e 'ativo' começa com 'a' (letras diferentes), logo, a grafia correta é 'hiperativo'[cite: 43].",
      "fundamentacaoErrada": "As outras alternativas estão 100% corretas. Lembre-se que palavras com H sempre pedem hífen (super-homem)[cite: 43]. O prefixo 'co' aglutina-se sempre sem hífen (cooperador)[cite: 43]. E quando a letra após a vogal do prefixo for R ou S, ela se duplica (cosseno, contrarregra)[cite: 43]."
    },
    {
      "pergunta": "(IBGE) No texto há um erro de grafia ou acentuação, segundo as novas regras, que é:",
      "alternativas": [
        "A) microorganismos.",
        "B) super-resistentes.",
        "C) bactérias.",
        "D) antibióticos.",
        "E) indústrias."
      ],
      "respostaCorreta": 0,
      "fundamentacaoCerta": "A alternativa A está correta porque a palavra 'microorganismos' possui erro de grafia. Pela regra do Novo Acordo Ortográfico, o hífen deve ser usado para separar vogais iguais. O correto é 'micro-organismos'[cite: 35, 36].",
      "fundamentacaoErrada": "'Super-resistentes' usa hífen corretamente para separar consoantes iguais (R e R)[cite: 36]. 'Bactérias' e 'indústrias' são acentuadas por serem paroxítonas terminadas em ditongo[cite: 36]. 'Antibióticos' recebe acento por ser proparoxítona[cite: 36]."
    },
    {
      "pergunta": "(UFPR) Com relação ao uso dos porquês, assinale a alternativa que preenche corretamente a sequência clássica de perguntas e respostas: '___ É SEPARADO? / NÃO É JUNTO! / MAS ___? / O ___ EU NÃO SEI!'",
      "alternativas": [
        "A) POR QUÊ - PORQUE - POR QUE - PORQUÊ.",
        "B) POR QUE - POR QUE - PORQUÊ - PORQUE.",
        "C) PORQUÊ - POR QUE - PORQUÊ - POR QUÊ.",
        "D) PORQUÊ - PORQUE - POR QUE - POR QUÊ.",
        "E) POR QUE - PORQUE - POR QUÊ - PORQUÊ."
      ],
      "respostaCorreta": 4,
      "fundamentacaoCerta": "A alternativa E está correta. 1º 'Por que': interrogativa direta no início[cite: 60]. 2º 'Porque': conjunção explicativa na resposta[cite: 61]. 3º 'Por quê': pergunta direta antes do ponto de interrogação (final de frase atrai o acento)[cite: 61]. 4º 'Porquê': substantivo precedido do artigo 'o'[cite: 61].",
      "fundamentacaoErrada": "Qualquer outra sequência quebra as regras básicas de uso. O 'porquê' junto e com acento só é usado quando equivale a um substantivo ('o motivo', 'a razão') e vem acompanhado de determinante (artigo)[cite: 60, 61]."
    },
    {
      "pergunta": "(UFPR) Em que frase estão corretos o uso e a grafia da expressão sublinhada ('senão' x 'se não')?",
      "alternativas": [
        "A) Não existiria luz senão houvesse a escuridão.",
        "B) Pelo menos três pessoas ficaram preocupadas, senão todas.",
        "C) Dedicar-me-ei muito, senão serei reprovado.",
        "D) Não encontrei nenhum se não em sua tese.",
        "E) Não era ouro nem prata, se não bijuteria."
      ],
      "respostaCorreta": 2,
      "fundamentacaoCerta": "A alternativa C está correta. O 'senão' (junto) possui valor alternativo equivalente a 'caso contrário' ('Dedicar-me-ei muito, caso contrário serei reprovado')[cite: 67].",
      "fundamentacaoErrada": "O 'se não' separado é usado quando equivale a 'se' (condição) + 'não' (negação), como na letra A, onde o correto seria 'se não houvesse'[cite: 67]. Na letra D, o correto seria o substantivo 'nenhum senão' (nenhum defeito)[cite: 67]. Na letra E, o sentido é de 'mas sim', logo a grafia correta seria 'senão bijuteria'[cite: 66, 67]."
    }
  ]
]
"""

batches = json.loads(raw_json_data)

def clean_text(text):
    text = re.sub(r'\[cite:\s*[\d,\s]+\]', '', text)
    return text.strip()

letter_map = {0: "A", 1: "B", 2: "C", 3: "D", 4: "E"}

phases_info = [
    {
        "phaseNumber": 1,
        "title": "Fase 01: Fonética, Acentuação e Ortografia Básica",
        "subtitle": "20 Questões • Padrão PC-PE",
        "focusDescription": "Oxítonas, Monossílabos, Regras de Hiato, Dígrafos e Ortografia Geral",
        "unlocked": True
    },
    {
        "phaseNumber": 2,
        "title": "Fase 02: Hífen, Prosódia e Regras Especiais da Nova Ortografia",
        "subtitle": "20 Questões • Padrão PC-PE",
        "focusDescription": "Prefixação, Hífen com H/R/S, Dupla Prosódia, Proparoxítonas e Sufixos",
        "unlocked": False
    },
    {
        "phaseNumber": 3,
        "title": "Fase 03: Semântica, Parônimos, Acentos Diferenciais e Siglas",
        "subtitle": "20 Questões • Padrão PC-PE",
        "focusDescription": "Trás vs Traz, Porquês, Hífen Avançado, Acentos Diferenciais e Siglação",
        "unlocked": False
    },
    {
        "phaseNumber": 4,
        "title": "Fase 04: Bateria de Provas Policiais (Cebraspe / IBGE / TRE)",
        "subtitle": "5 Questões de Elite • PC-PE",
        "focusDescription": "Questões de bancas examinadoras policiais sobre Ortografia e Hífen",
        "unlocked": False
    }
]

kotlin_code = []
kotlin_code.append("package com.example.data.seed")
kotlin_code.append("")
kotlin_code.append("import com.example.data.db.entity.PhaseEntity")
kotlin_code.append("import com.example.data.db.entity.Questao")
kotlin_code.append("import com.example.model.Alternative")
kotlin_code.append("")
kotlin_code.append("object PortugueseQuestionsSeed {")
kotlin_code.append("")
kotlin_code.append("    fun getPhases(): List<PhaseEntity> = listOf(")

for idx, p in enumerate(phases_info):
    comma = "," if idx < len(phases_info) - 1 else ""
    kotlin_code.append(f"""        PhaseEntity(
            id = "portugues_fase_{p['phaseNumber']}",
            disciplineId = "lingua_portuguesa",
            phaseNumber = {p['phaseNumber']},
            title = {json.dumps(p['title'], ensure_ascii=False)},
            subtitle = {json.dumps(p['subtitle'], ensure_ascii=False)},
            focusDescription = {json.dumps(p['focusDescription'], ensure_ascii=False)},
            requiredScorePercent = 70,
            isUnlocked = {"true" if p['unlocked'] else "false"}
        ){comma}""")

kotlin_code.append("    )")
kotlin_code.append("")
kotlin_code.append("    fun getQuestions(): List<Questao> = listOf(")

all_q_items = []
q_counter = 1

for batch_idx, batch in enumerate(batches):
    phase_id = f"portugues_fase_{batch_idx + 1}"
    for q_idx, q in enumerate(batch):
        qid = f"port_q{q_counter}"
        q_counter += 1
        
        pergunta = clean_text(q["pergunta"])
        corr_idx = q["respostaCorreta"]
        corr_letter = letter_map.get(corr_idx, "A")
        
        alts = []
        for alt_str in q["alternativas"]:
            alt_clean = clean_text(alt_str)
            # Match "A) text" or "A. text"
            m = re.match(r"^([A-Ea-e])\)\s*(.*)$", alt_clean)
            if m:
                letter = m.group(1).upper()
                text = m.group(2).strip()
            else:
                letter = "A"
                text = alt_clean
            alts.append((letter, text))
            
        fcerta = clean_text(q["fundamentacaoCerta"])
        ferrada = clean_text(q["fundamentacaoErrada"])
        
        alts_code = "listOf(\n" + ",\n".join([f"                Alternative({json.dumps(l, ensure_ascii=False)}, {json.dumps(t, ensure_ascii=False)})" for l, t in alts]) + "\n            )"
        
        wrong_letters = [l for l, _ in alts if l != corr_letter]
        reasons_entries = []
        reasons_entries.append(f'                "Demais opções" to {json.dumps(ferrada, ensure_ascii=False)}')
        for wl in wrong_letters:
            reasons_entries.append(f'                "{wl}" to "Alternativa incorreta frente ao padrão da norma ortográfica/gramatical."')
        reasons_code = "mapOf(\n" + ",\n".join(reasons_entries) + "\n            )"
        
        item_code = f"""        Questao(
            questionId = {json.dumps(qid)},
            phaseId = {json.dumps(phase_id)},
            disciplineId = "lingua_portuguesa",
            statement = {json.dumps(pergunta, ensure_ascii=False)},
            alternatives = {alts_code},
            correctLetter = {json.dumps(corr_letter)},
            legalBasis = {json.dumps(fcerta, ensure_ascii=False)},
            legalArticleOrPrecedent = "Norma Ortográfica e Gramática Normativa (Edital PC-PE)",
            wrongAlternativesReasons = {reasons_code}
        )"""
        all_q_items.append(item_code)

kotlin_code.append(",\n".join(all_q_items))
kotlin_code.append("    )")
kotlin_code.append("}")
kotlin_code.append("")

output_file = "/app/src/main/java/com/example/data/seed/PortugueseQuestionsSeed.kt"
with open(output_file, "w", encoding="utf-8") as f:
    f.write("\n".join(kotlin_code))

print(f"Generated {len(all_q_items)} Portuguese questions across {len(phases_info)} phases in {output_file}")
