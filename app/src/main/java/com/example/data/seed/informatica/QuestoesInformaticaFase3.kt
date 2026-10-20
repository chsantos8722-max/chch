package com.example.data.seed.informatica

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesInformaticaFase3 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "info_q41",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Em uma planilha do Microsoft Excel (ou LibreOffice Calc), as células do intervalo A1 até A5 contêm, respectivamente, os números: 5, 12, 8, 15 e 10. Caso o usuário insira na célula B1 a função '=CONT.SE(A1:A5; \">=10\")', qual será o resultado retornado?",
            alternatives = listOf(
                Alternative("A", "2"),
                Alternative("B", "3"),
                Alternative("C", "27"),
                Alternative("D", "37"),
                Alternative("E", "50")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A função CONT.SE conta a quantidade de células dentro de um intervalo que atendem a um determinado critério. No intervalo A1:A5 (5, 12, 8, 15, 10), o critério '\">=10\"' busca números maiores ou iguais a 10. Os valores que atendem à condição são 12, 15 e 10, totalizando 3 células.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 41)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O resultado seria 2 apenas se o critério fosse estritamente maior que dez (\">10\"), excluindo o próprio número 10.",
                "C" to "Incorreta. 27 seria a soma de 12 + 15 (usando SOMASE com critério \">10\"). A função CONT.SE apenas conta ocorrências, não soma os valores.",
                "D" to "Incorreta. 37 seria a soma de 12 + 15 + 10, resultado que seria obtido pela função SOMASE, e não pela CONT.SE.",
                "E" to "Incorreta. 50 é a soma total de todos os elementos do intervalo (função SOMA)."
            )
        ),
        Questao(
            questionId = "info_q42",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Durante a edição de uma planilha no Microsoft Excel, o usuário se depara com uma célula preenchida exclusivamente pela sequência de símbolos '#####'. Na maioria dos casos, essa indicação visual ocorre porque:",
            alternatives = listOf(
                Alternative("A", "A fórmula digitada tenta realizar uma divisão matemática por zero."),
                Alternative("B", "O nome de uma função foi digitado com erro ortográfico (ex: =SOOMA em vez de =SOMA)."),
                Alternative("C", "A coluna é estreita demais para exibir o valor numérico ou de data completo contido na célula."),
                Alternative("D", "Uma célula referenciada na fórmula foi excluída da planilha."),
                Alternative("E", "O usuário tentou somar uma célula contendo texto com uma célula contendo número usando o operador '+'.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A exibição de '#####' não é propriamente um erro de lógica na fórmula, mas um aviso visual de que a largura atual da coluna é insuficiente para mostrar todo o conteúdo formatado (ou que há uma data/hora negativa). Basta alargar a coluna para que o número volte a aparecer.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 42)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A divisão por zero gera o código de erro '#DIV/0!'.",
                "B" to "Incorreta. Erros na grafia do nome de funções ou intervalos inexistentes geram o erro '#NOME?'.",
                "D" to "Incorreta. Quando uma referência de célula é deletada, o Excel exibe o erro '#REF!'.",
                "E" to "Incorreta. Operações matemáticas diretas envolvendo tipos de dados incompatíveis (como texto com número via sinal de +) geram o erro '#VALOR!'."
            )
        ),
        Questao(
            questionId = "info_q43",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "No Microsoft Word, um usuário formatou um título com fonte Arial, tamanho 14, negrito, cor azul e sublinhado. Para copiar apenas essa formatação estética e aplicá-la rapidamente a outros cinco títulos espalhados pelo texto (sem precisar clicar no ícone da ferramenta a cada novo título), o procedimento correto é:",
            alternatives = listOf(
                Alternative("A", "Selecionar o título formatado, clicar uma única vez no ícone 'Pincel de Formatação' e pressionar Enter sobre os demais títulos."),
                Alternative("B", "Selecionar o título formatado, clicar duas vezes (duplo clique) no ícone 'Pincel de Formatação' e selecionar sucessivamente os outros títulos."),
                Alternative("C", "Pressionar o atalho Ctrl + C no título formatado e usar Ctrl + V nos demais títulos."),
                Alternative("D", "Utilizar a ferramenta 'Substituir' através do atalho Ctrl + U."),
                Alternative("E", "Clicar no ícone 'Limpar Toda a Formatação' na guia Página Inicial.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O Pincel de Formatação copia os atributos visuais de um trecho para outro. Enquanto um clique simples no ícone desativa a ferramenta logo após a primeira aplicação, o duplo clique trava o Pincel ativo, permitindo aplicar a formatação em múltiplos trechos distintos até que o usuário pressione a tecla ESC ou clique no ícone novamente (também pode ser feito via atalhos Ctrl + Shift + C e Ctrl + Shift + V).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 43)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Um único clique no Pincel de Formatação permite aplicá-lo apenas uma vez, desativando-se em seguida.",
                "C" to "Incorreta. Ctrl + C e Ctrl + V copiam e colam o texto em si (o conteúdo literal), substituindo as palavras dos outros títulos.",
                "D" to "Incorreta. O comando 'Substituir' serve para localizar e trocar palavras ou expressões no documento.",
                "E" to "Incorreta. 'Limpar Toda a Formatação' faz o oposto: remove os efeitos visuais aplicados, retornando o texto ao padrão Normal."
            )
        ),
        Questao(
            questionId = "info_q44",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Ao formatar um disco rígido ou pen drive no sistema operacional Windows, o usuário pode escolher entre diferentes sistemas de arquivos, como FAT32 e NTFS. Assinale a alternativa que apresenta uma vantagem exclusiva do sistema NTFS (padrão atual dos discos locais do Windows) em comparação ao antigo sistema FAT32:",
            alternatives = listOf(
                Alternative("A", "O NTFS limita o tamanho máximo de um arquivo individual a 4 Gigabytes, evitando sobrecarga do disco."),
                Alternative("B", "O NTFS não permite a criação de pastas dentro de outras pastas (subdiretórios)."),
                Alternative("C", "O NTFS oferece suporte nativo a recursos avançados de segurança, como controle de permissões de acesso por usuário, auditoria, compactação nativa e criptografia de arquivos (EFS)."),
                Alternative("D", "O FAT32 é o único sistema capaz de instalar o Windows 10 e o Windows 11."),
                Alternative("E", "O NTFS funciona exclusivamente em unidades de disquete e cartões de memória de baixa capacidade.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O NTFS (New Technology File System) é o sistema de arquivos padrão das versões modernas do Windows porque suporta arquivos grandes, tolerância a falhas (journaling), cotas de disco, controle rigoroso de permissões de leitura/escrita por conta de usuário e criptografia nativa.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 44)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A limitação de 4 GB para o tamanho máximo de um arquivo individual é uma restrição clássica do sistema FAT32, e não do NTFS.",
                "B" to "Incorreta. Ambos os sistemas utilizam estrutura hierárquica de diretórios e subdiretórios.",
                "D" to "Incorreta. As versões atuais do Windows exigem obrigatoriamente uma partição formatada em NTFS para que o sistema operacional seja instalado.",
                "E" to "Incorreta. O NTFS foi projetado para discos rígidos, SSDs e volumes de grande capacidade e alto desempenho."
            )
        ),
        Questao(
            questionId = "info_q45",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Quando um programa trava e deixa de responder no Windows 10 ou 11, o usuário pode recorrer ao 'Gerenciador de Tarefas' para finalizar o processo forçadamente ou monitorar o consumo de CPU e memória RAM. Qual é o atalho de teclado que abre o Gerenciador de Tarefas diretamente, sem passar por nenhuma tela intermediária?",
            alternatives = listOf(
                Alternative("A", "Ctrl + Alt + Delete"),
                Alternative("B", "Ctrl + Shift + Esc"),
                Alternative("C", "Alt + F4"),
                Alternative("D", "Tecla Windows + R"),
                Alternative("E", "Tecla Windows + E")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O atalho 'Ctrl + Shift + Esc' invoca e abre diretamente a janela do Gerenciador de Tarefas do Windows em primeiro plano.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 45)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Nas versões modernas do Windows, 'Ctrl + Alt + Delete' abre uma tela intermediária de opções de segurança (Bloquear, Trocar usuário, Sair, Gerenciador de Tarefas), não abrindo o utilitário diretamente.",
                "C" to "Incorreta. 'Alt + F4' fecha a janela ou o programa que está atualmente ativo em foco.",
                "D" to "Incorreta. 'Tecla Windows + R' abre a caixa de diálogo 'Executar'.",
                "E" to "Incorreta. 'Tecla Windows + E' abre o Explorador de Arquivos (File Explorer)."
            )
        ),
        Questao(
            questionId = "info_q46",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Durante uma perícia em um servidor rodando o sistema operacional Linux (sem interface gráfica), o perito deseja saber exatamente em qual diretório da árvore do sistema ele está posicionado naquele momento e, em seguida, listar todos os arquivos daquela pasta, incluindo os arquivos ocultos. Quais comandos ele deve digitar sequencialmente?",
            alternatives = listOf(
                Alternative("A", "cd e mkdir"),
                Alternative("B", "pwd e ls -a"),
                Alternative("C", "whoami e rm -rf"),
                Alternative("D", "cat e cp"),
                Alternative("E", "find e touch")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O comando 'pwd' (print working directory) exibe na tela o caminho completo do diretório atual onde o usuário se encontra. Já o comando 'ls' lista o conteúdo da pasta, e o parâmetro '-a' (all) força a exibição dos arquivos ocultos (aqueles cujo nome inicia com um ponto '.').",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 46)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 'cd' serve para mudar de diretório e 'mkdir' cria uma nova pasta.",
                "C" to "Incorreta. 'whoami' exibe o nome do usuário logado e 'rm -rf' exclui arquivos e diretórios recursivamente de forma forçada.",
                "D" to "Incorreta. 'cat' exibe o conteúdo interno de um arquivo de texto e 'cp' copia arquivos.",
                "E" to "Incorreta. 'find' busca arquivos pelo sistema e 'touch' cria um arquivo vazio ou atualiza seus registros de data/hora."
            )
        ),
        Questao(
            questionId = "info_q47",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Nas redes locais de computadores (LANs) modernas, o padrão mais adotado conecta cada estação de trabalho individualmente a um equipamento concentrador/comutador central (como um Switch) por meio de cabos independentes. Se o cabo de um computador se romper, apenas aquela máquina perde a conexão, mantendo o restante da rede operante. Essa disposição física recebe o nome de topologia em:",
            alternatives = listOf(
                Alternative("A", "Barramento (Bus)."),
                Alternative("B", "Anel (Ring)."),
                Alternative("C", "Estrela (Star)."),
                Alternative("D", "Malha Total (Full Mesh)."),
                Alternative("E", "Híbrida Linear.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. Na topologia em Estrela, todos os nós da rede convergem para um ponto central (Switch ou Hub). Sua grande vantagem sobre o barramento e o anel é o isolamento de falhas nos cabos: a queda ou rompimento do cabo de um host não interrompe a comunicação dos demais dispositivos.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 47)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Na topologia em Barramento, todos os computadores compartilham um único cabo coaxial central (backbone); se esse cabo principal romper, toda a rede para de funcionar.",
                "B" to "Incorreta. Na topologia em Anel, os equipamentos são conectados em circuito fechado passando o sinal de um para o outro; a falha de um único nó ou cabo pode interromper todo o anel.",
                "D" to "Incorreta. Na topologia em Malha, todos os dispositivos se conectam diretamente a todos os outros, sem depender de um único nó concentrador central.",
                "E" to "Incorreta. 'Híbrida Linear' não descreve a arquitetura padrão com nó concentrador central."
            )
        ),
        Questao(
            questionId = "info_q48",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Diante do esgotamento dos endereços do protocolo IPv4 na Internet, foi desenvolvido e implementado o protocolo IPv6. Comparando tecnicamente essas duas versões do protocolo IP, é correto afirmar que:",
            alternatives = listOf(
                Alternative("A", "O endereço IPv4 possui 64 bits de comprimento, enquanto o IPv6 possui 128 bits."),
                Alternative("B", "O IPv4 é representado em base hexadecimal separada por dois-pontos, e o IPv6 é escrito em números decimais separados por pontos."),
                Alternative("C", "O IPv4 utiliza endereços de 32 bits (divididos em 4 octetos decimais), enquanto o IPv6 utiliza endereços de 128 bits (representados em 8 blocos hexadecimais)."),
                Alternative("D", "O protocolo IPv6 eliminou a capacidade de realizar roteamento de pacotes entre redes distintas."),
                Alternative("E", "Tanto o IPv4 quanto o IPv6 possuem exatamente a mesma quantidade de endereços disponíveis, mudando apenas a velocidade de transmissão.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O IPv4 trabalha com endereços de 32 bits (gerando cerca de 4,3 bilhões de endereços, ex: 192.168.0.1). Para ampliar drasticamente essa capacidade, o IPv6 passou a adotar endereços de 128 bits, escritos em notação hexadecimal separada por dois-pontos (ex: 2001:0db8:85a3:0000:0000:8a2e:0370:7334).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 48)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O IPv4 possui 32 bits, e não 64 bits.",
                "B" to "Incorreta. As formas de representação foram invertidas na alternativa: quem usa decimal separado por pontos é o IPv4; quem usa hexadecimal separado por dois-pontos é o IPv6.",
                "D" to "Incorreta. O roteamento entre redes continua sendo a função primordial do protocolo IP em qualquer versão.",
                "E" to "Incorreta. O espaço de endereçamento do IPv6 (\$2^{128}\$) é exponencialmente maior que o do IPv4 (\$2^{32}\$)."
            )
        ),
        Questao(
            questionId = "info_q49",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Na pilha de protocolos TCP/IP, os serviços de rede operam escutando requisições em portas lógicas padronizadas. Assinale a alternativa que associa corretamente o protocolo da camada de aplicação à sua respectiva função e porta padrão:",
            alternatives = listOf(
                Alternative("A", "HTTP - Navegação web criptografada - Porta 443."),
                Alternative("B", "DNS - Transferência de arquivos - Porta 21."),
                Alternative("C", "SSH - Acesso remoto seguro via linha de comando criptografada - Porta 22."),
                Alternative("D", "SMTP - Recebimento e sincronização de e-mails - Porta 110."),
                Alternative("E", "FTP - Resolução de nomes de domínio - Porta 53.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O protocolo SSH (Secure Shell) permite que administradores acessem e controlem servidores remotamente por meio de um canal totalmente criptografado, operando por padrão na porta TCP 22.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 49)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O HTTP opera na porta 80 e não possui criptografia; quem opera na porta 443 com criptografia é o HTTPS.",
                "B" to "Incorreta. O DNS resolve nomes de domínio na porta 53; quem transfere arquivos na porta 21 é o FTP.",
                "D" to "Incorreta. O SMTP é usado apenas para envio de e-mails (portas 25 ou 587); a porta 110 pertence ao protocolo de recebimento POP3.",
                "E" to "Incorreta. O FTP serve para transferência de arquivos (portas 20 e 21); a resolução de nomes na porta 53 é função do DNS."
            )
        ),
        Questao(
            questionId = "info_q50",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Um usuário baixa da internet um programa que promete ser um gerador gratuito de cartões de visita. Ao executá-lo, o programa de fato exibe modelos de cartões na tela, mas, de forma oculta e sem o conhecimento da vítima, instala códigos espiões e abre portas de comunicação para invasores no sistema. Esse tipo de malware, que chega disfarçado de um software legítimo e útil, mas não possui a capacidade de se autorreplicar, é classificado como:",
            alternatives = listOf(
                Alternative("A", "Worm."),
                Alternative("B", "Cavalo de Troia (Trojan)."),
                Alternative("C", "Vírus de Macro."),
                Alternative("D", "Botnet."),
                Alternative("E", "Exploit.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. Segundo a Cartilha de Segurança para Internet do CERT.br, o Cavalo de Troia (Trojan) é um programa que, além de executar as funções para as quais foi aparentemente projetado (como um jogo, protetor de tela ou utilitário), também executa outras funções maliciosas sem o conhecimento do usuário. Ele exige execução explícita da vítima e não se replica sozinho.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 50)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O Worm não se disfarça de programa legítimo útil e sua característica central é a autorreplicação automática pela rede.",
                "C" to "Incorreta. Vírus de Macro infecta especificamente arquivos de pacotes de escritório (como documentos do Word e planilhas do Excel) e possui capacidade de se propagar para outros arquivos.",
                "D" to "Incorreta. Botnet é uma rede formada por centenas ou milhares de computadores zumbis controlados remotamente.",
                "E" to "Incorreta. Exploit é um fragmento de código ou sequência de comandos que tira proveito de uma falha (vulnerabilidade) de software, não um programa disfarçado de aplicativo útil."
            )
        ),
        Questao(
            questionId = "info_q51",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Após conseguir invadir o servidor de uma empresa explorando uma falha de segurança, o atacante instala um recurso malicioso específico que lhe permitirá retornar ao sistema futuramente de forma rápida e furtiva, sem precisar passar novamente pelos processos normais de autenticação (login e senha) do sistema operacional. Esse recurso é denominado:",
            alternatives = listOf(
                Alternative("A", "Backdoor."),
                Alternative("B", "Adware."),
                Alternative("C", "Hoax."),
                Alternative("D", "Ransomware."),
                Alternative("E", "Spam.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. O Backdoor ('porta dos fundos') é um programa ou modificação no sistema que permite a um invasor retornar ao computador comprometido sem precisar explorar novamente as falhas iniciais e contornando os mecanismos de autenticação habituais.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 51)",
            wrongAlternativesReasons = mapOf(
                "A" to "Correta.",
                "B" to "Incorreta. Adware serve apenas para exibir propagandas nos navegadores ou na tela do usuário.",
                "C" to "Incorreta. Hoax é uma mensagem de boato ou alarme falso disseminada por e-mail ou redes sociais.",
                "D" to "Incorreta. Ransomware bloqueia o acesso aos arquivos mediante criptografia e exige pagamento de resgate.",
                "E" to "Incorreta. Spam é o envio em massa de mensagens eletrônicas não solicitadas."
            )
        ),
        Questao(
            questionId = "info_q52",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "A respeito do funcionamento e das capacidades de um Firewall (seja de hardware ou de software) na proteção de computadores e redes corporativas, assinale a alternativa CORRETA:",
            alternatives = listOf(
                Alternative("A", "O Firewall tem como função principal varrer o disco rígido em busca de arquivos infectados por vírus e removê-los da quarentena."),
                Alternative("B", "O Firewall atua como uma barreira que monitora, filtra e controla o tráfego de dados de entrada e saída com base em um conjunto predefinido de regras de segurança (portas, IPs e protocolos)."),
                Alternative("C", "A ativação do Firewall do Windows dispensa completamente a necessidade de atualização do sistema operacional e o uso de senhas fortes."),
                Alternative("D", "Um Firewall impede que um usuário interno apague acidentalmente uma planilha salva na sua própria Área de Trabalho."),
                Alternative("E", "O Firewall criptografa automaticamente todos os e-mails enviados pelo usuário para garantir o não-repúdio.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O Firewall é um dispositivo ou software de controle de fronteira de rede: ele analisa os pacotes que entram e saem e decide se permite ou bloqueia a passagem do tráfego com base nas regras configuradas (endereços IP de origem/destino, portas lógicas e protocolos).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 52)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Varrer o disco rígido local para desinfetar arquivos contaminados e gerir quarentena é papel do Antivírus (Antimalware), não do Firewall.",
                "C" to "Incorreta. Segurança da informação opera em camadas (defesa em profundidade); o firewall não substitui patches de correção nem políticas de autenticação.",
                "D" to "Incorreta. O firewall controla tráfego de rede, não tendo ingerência sobre a manipulação local de arquivos pelo próprio dono da conta.",
                "E" to "Incorreta. Quem garante autenticidade e não-repúdio em e-mails é a Assinatura Digital via certificado, e não o firewall."
            )
        ),
        Questao(
            questionId = "info_q53",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "No Brasil, a Infraestrutura de Chaves Públicas Brasileira (ICP-Brasil) regulamenta a emissão de Certificados Digitais para garantir validade jurídica aos atos eletrônicos. Na hierarquia da ICP-Brasil, qual é o órgão público que desempenha o papel de Autoridade Certificadora Raiz (AC-Raiz), sendo responsável por credenciar e fiscalizar as demais autoridades, mas que NÃO emite certificados diretamente para o cidadão final?",
            alternatives = listOf(
                Alternative("A", "Banco Central do Brasil (BACEN)."),
                Alternative("B", "Agência Nacional de Telecomunicações (ANATEL)."),
                Alternative("C", "Instituto Nacional de Tecnologia da Informação (ITI)."),
                Alternative("D", "Polícia Federal (PF)."),
                Alternative("E", "Comitê Gestor da Internet no Brasil (CGI.br).")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. Nos termos da Medida Provisória nº 2.200-2/2001, o Instituto Nacional de Tecnologia da Informação (ITI), uma autarquia federal, é a Autoridade Certificadora Raiz (AC-Raiz) da ICP-Brasil. A AC-Raiz assina os certificados das ACs de nível imediatamente subsequente, sendo vedado a ela emitir certificados diretamente para os usuários finais.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 53)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O BACEN regula o sistema financeiro, não sendo a AC-Raiz da estrutura criptográfica nacional.",
                "B" to "Incorreta. A ANATEL regula o setor de telecomunicações e radiofrequência.",
                "D" to "Incorreta. A Polícia Federal exerce funções de polícia judiciária e administrativa da União, podendo atuar como autoridade de registro ou possuir certificação própria, mas não é a AC-Raiz.",
                "E" to "Incorreta. O CGI.br coordena a atribuição de endereços IP e o registro de domínios '.br' no país."
            )
        ),
        Questao(
            questionId = "info_q54",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Ao utilizar um computador compartilhado em uma delegacia, um agente finaliza suas consultas nos navegadores Google Chrome e Microsoft Edge e deseja apagar rapidamente os dados de navegação recentes (histórico, cookies e imagens em cache). Qual atalho de teclado universal abre diretamente a janela 'Remover dados de navegação' (Limpar dados de navegação) nesses navegadores?",
            alternatives = listOf(
                Alternative("A", "Ctrl + D"),
                Alternative("B", "Ctrl + Shift + Delete"),
                Alternative("C", "Ctrl + P"),
                Alternative("D", "Ctrl + F"),
                Alternative("E", "Alt + Home")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O atalho 'Ctrl + Shift + Delete' (ou Ctrl + Shift + Del) é o padrão adotado pelos principais navegadores (Chrome, Edge, Firefox, Opera) para abrir diretamente o menu de limpeza de histórico, cache, senhas e cookies.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 54)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 'Ctrl + D' serve para adicionar a página atual à lista de Favoritos (Bookmarks).",
                "C" to "Incorreta. 'Ctrl + P' abre a janela de impressão da página atual.",
                "D" to "Incorreta. 'Ctrl + F' abre a barra de localização para buscar uma palavra dentro da página aberta.",
                "E" to "Incorreta. 'Alt + Home' redireciona a guia atual para a Página Inicial configurada no navegador."
            )
        ),
        Questao(
            questionId = "info_q55",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Um investigador deseja pesquisar no Google menções ao termo 'inquérito' que estejam publicadas exclusivamente dentro do portal oficial do Tribunal de Justiça de Pernambuco (tjpe.jus.br), mas deseja excluir dos resultados qualquer página que mencione a palavra 'arquivado'. Qual sintaxe de busca avançada atende exatamente a esses dois filtros?",
            alternatives = listOf(
                Alternative("A", "inquérito site:tjpe.jus.br -arquivado"),
                Alternative("B", "inquérito inurl:tjpe.jus.br +arquivado"),
                Alternative("C", "inquérito domain:tjpe.jus.br !arquivado"),
                Alternative("D", "inquérito link:tjpe.jus.br NOT(arquivado)"),
                Alternative("E", "inquérito @tjpe.jus.br /arquivado")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. No Google, o operador 'site:' restringe os resultados apenas ao domínio ou endereço especificado (sem espaço após os dois-pontos), e o sinal de menos '-' colado imediatamente antes de uma palavra (sem espaço entre o traço e a palavra) instrui o buscador a omitir qualquer página que contenha aquele termo.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 55)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. O sinal de '+' não exclui palavras (antigamente forçava a inclusão), e 'inurl:' busca apenas caracteres na URL, não restringindo formalmente ao domínio como o 'site:'.",
                "C" to "Incorreta. O operador 'domain:' não faz parte da sintaxe padrão do Google Search.",
                "D" to "Incorreta. 'link:' era usado para buscar páginas que apontavam para outra URL (hoje depreciado) e 'NOT()' não é a sintaxe padrão de exclusão do Google.",
                "E" to "Incorreta. O símbolo '@' é usado para buscar em redes sociais, e a barra '/' não é operador de exclusão."
            )
        ),
        Questao(
            questionId = "info_q56",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Na classificação dos periféricos de um computador, existem dispositivos exclusivamente de entrada (enviam dados do meio externo para a CPU), exclusivamente de saída (exibem dados processados pela CPU para o usuário) e dispositivos mistos (Entrada e Saída). Assinale a alternativa que contém APENAS periféricos mistos (Entrada/Saída):",
            alternatives = listOf(
                Alternative("A", "Teclado, Mouse óptico e Scanner."),
                Alternative("B", "Monitor de vídeo convencional, Impressora jato de tinta e Caixa de som."),
                Alternative("C", "Monitor Touchscreen (tela sensível ao toque), Impressora Multifuncional e Placa de Rede."),
                Alternative("D", "Microfone, Webcam e Leitor de código de barras."),
                Alternative("E", "Plotter, Projetor multimídia (Datashow) e Fone de ouvido simples.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O Monitor Touchscreen exibe imagens (saída) e recebe o toque do dedo como comando (entrada); a Impressora Multifuncional imprime documentos no papel (saída) e digitaliza documentos pelo scanner integrado (entrada); e a Placa de Rede envia e recebe pacotes de dados continuamente (entrada/saída).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 56)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Teclado, mouse e scanner são periféricos exclusivamente de entrada.",
                "B" to "Incorreta. Monitor convencional, impressora comum e caixa de som são periféricos exclusivamente de saída.",
                "D" to "Incorreta. Microfone, webcam e leitor de código de barras apenas capturam informações externas e as enviam ao PC, sendo exclusivamente de entrada.",
                "E" to "Incorreta. Plotter (impressora de grandes formatos), projetor e fone simples sem microfone são periféricos exclusivamente de saída."
            )
        ),
        Questao(
            questionId = "info_q57",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Nos Bancos de Dados Relacionais (como PostgreSQL, MySQL e Oracle), os dados são organizados em tabelas compostas por linhas (tuplas/registros) e colunas (atributos). Quando uma coluna (ou conjunto de colunas) de uma tabela 'A' faz referência direta à Chave Primária (Primary Key) de uma tabela 'B', estabelecendo um vínculo lógico entre elas, essa coluna na tabela 'A' é denominada:",
            alternatives = listOf(
                Alternative("A", "Chave Candidata (Candidate Key)."),
                Alternative("B", "Chave Estrangeira (Foreign Key)."),
                Alternative("C", "Índice Único (Unique Index)."),
                Alternative("D", "Gatilho (Trigger)."),
                Alternative("E", "Visão Materializada (View).")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. Enquanto a Chave Primária (PK) identifica de forma única cada registro dentro de sua própria tabela, a Chave Estrangeira (FK - Foreign Key) é o atributo que armazena o valor da chave primária de outra tabela, garantindo a integridade referencial e o relacionamento entre as tabelas do banco de dados.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 57)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Chave Candidata é qualquer atributo que possui potencial para ser escolhido como Chave Primária da própria tabela por não ter valores repetidos.",
                "C" to "Incorreta. Índice Único é uma estrutura para acelerar buscas e impedir valores duplicados em uma coluna, mas não define o relacionamento entre tabelas distintas.",
                "D" to "Incorreta. Trigger (Gatilho) é um bloco de código programado para ser executado automaticamente quando ocorre um evento (INSERT, UPDATE ou DELETE).",
                "E" to "Incorreta. View é uma tabela virtual resultante de uma consulta pré-salva no banco de dados."
            )
        ),
        Questao(
            questionId = "info_q58",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "O conceito de Big Data é amplamente cobrado em provas de tecnologia e refere-se ao tratamento e análise de conjuntos de dados extremamente complexos que os softwares tradicionais de processamento não conseguem gerir. A literatura clássica define o Big Data por meio dos '5 Vs'. Qual dos 'Vs' abaixo refere-se especificamente à necessidade de lidar com dados de múltiplas naturezas e formatos simultaneamente (dados estruturados em tabelas, semiestruturados em JSON/XML e não estruturados como vídeos, áudios, fotos e postagens em redes sociais)?",
            alternatives = listOf(
                Alternative("A", "Volume."),
                Alternative("B", "Velocidade."),
                Alternative("C", "Variedade."),
                Alternative("D", "Veracidade."),
                Alternative("E", "Valor.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A 'Variedade' (Variety) diz respeito à heterogeneidade das fontes e formatos de dados no Big Data: o sistema precisa processar desde tabelas relacionais rígidas (estruturados) até logs, textos livres, vídeos de câmeras de segurança e áudios (não estruturados).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 58)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 'Volume' refere-se à quantidade colossal de dados gerados (na casa dos Terabytes, Petabytes ou Exabytes).",
                "B" to "Incorreta. 'Velocidade' refere-se à rapidez com que os dados são gerados e precisam ser processados (muitas vezes em tempo real / streaming).",
                "D" to "Incorreta. 'Veracidade' refere-se ao grau de confiabilidade, precisão e autenticidade dos dados coletados (filtrando ruídos e dados falsos).",
                "E" to "Incorreta. 'Valor' refere-se à utilidade prática e estratégica que a análise daqueles dados traz para a tomada de decisão da organização."
            )
        ),
        Questao(
            questionId = "info_q59",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "As suítes de escritório Microsoft Office e LibreOffice utilizam diferentes padrões de extensão de arquivo por padrão ao salvar documentos. Assinale a alternativa que apresenta, respectivamente, a extensão padrão de um documento de texto do LibreOffice Writer e a extensão padrão de uma planilha eletrônica do Microsoft Excel (nas versões atuais):",
            alternatives = listOf(
                Alternative("A", ".docx e .ods"),
                Alternative("B", ".odt e .xlsx"),
                Alternative("C", ".rtf e .csv"),
                Alternative("D", ".odp e .xls"),
                Alternative("E", ".txt e .pptx")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O LibreOffice utiliza o padrão aberto ODF (OpenDocument Format), onde o editor de textos Writer salva por padrão como '.odt' (OpenDocument Text). Já o Microsoft Office utiliza o padrão OOXML, onde a planilha do Excel salva por padrão como '.xlsx'.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 59)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. As extensões estão invertidas: '.docx' é do MS Word e '.ods' é da planilha LibreOffice Calc.",
                "C" to "Incorreta. '.rtf' é o formato Rich Text Format e '.csv' é um arquivo de texto separado por vírgulas, não sendo os padrões nativos completos dessas ferramentas.",
                "D" to "Incorreta. '.odp' é o formato de apresentações de slides do LibreOffice Impress, e '.xls' era o padrão antigo do Excel (até a versão 2003).",
                "E" to "Incorreta. '.txt' é texto puro sem formatação (Bloco de Notas) e '.pptx' é apresentação do MS PowerPoint."
            )
        ),
        Questao(
            questionId = "info_q60",
            phaseId = "info_fase_3",
            disciplineId = "informatica",
            statement = "Em investigações de crimes cibernéticos, é comum descobrir que computadores de cidadãos comuns foram infectados silenciosamente por um malware que permite que um criminoso (chamado de 'pastor' ou botmaster) controle essas máquinas à distância por meio de um servidor de Comando e Controle (C&C). Individualmente, cada computador infectado que obedece às ordens remotas do atacante sem que seu dono perceba é chamado de:",
            alternatives = listOf(
                Alternative("A", "Honeypot."),
                Alternative("B", "Firewall Stateful."),
                Alternative("C", "Bot (ou Computador Zumbi)."),
                Alternative("D", "Servidor Proxy."),
                Alternative("E", "Keylogger.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O Bot (diminutivo de robot) é um programa que dispõe de mecanismos de comunicação com o invasor que permitem que ele seja controlado remotamente. O computador infectado por um bot costuma ser chamado de 'Zumbi' (Zombie), pois realiza tarefas maliciosas (como envio de spam e ataques DDoS) sob o comando de um mestre remoto sem a consciência do proprietário. O conjunto de vários zumbis forma uma Botnet.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 60)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Honeypot ('pote de mel') é uma ferramenta legítima de segurança que simula um sistema vulnerável propositalmente para atrair invasores e estudar suas técnicas de ataque.",
                "B" to "Incorreta. Firewall Stateful é um mecanismo de defesa que filtra pacotes monitorando o estado das conexões ativas.",
                "D" to "Incorreta. Servidor Proxy é um equipamento intermediário de rede utilizado para controle de acesso, filtro de conteúdo e armazenamento em cache.",
                "E" to "Incorreta. Keylogger é um tipo de spyware focado especificamente em registrar as teclas digitadas pelo usuário, não em transformar o PC em um escravo de ataque remoto."
            )
        )
    )
}
