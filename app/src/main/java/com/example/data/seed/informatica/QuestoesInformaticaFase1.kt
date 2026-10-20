package com.example.data.seed.informatica

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesInformaticaFase1 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "info_q1",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "No contexto de rotinas de cópia de segurança, qual é a principal diferença técnica entre o backup incremental e o backup diferencial em relação ao atributo de arquivamento (Bit Archive)?",
            alternatives = listOf(
                Alternative("A", "O backup diferencial desmarca o atributo de arquivamento, o incremental não."),
                Alternative("B", "Ambos não realizam nenhuma alteração no atributo de arquivamento após a cópia."),
                Alternative("C", "O backup incremental desmarca o atributo (Bit Archive = 0) após a cópia, enquanto o diferencial não o remove (Bit Archive = 1)."),
                Alternative("D", "O backup diferencial utiliza a exclusão de arquivos originais, enquanto o incremental utiliza o bit de paridade."),
                Alternative("E", "O backup incremental marca o bit como 1, e o diferencial altera o bit para leitura-apenas.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O backup incremental copia apenas os arquivos criados ou alterados desde o último backup (normal ou incremental) e, em seguida, desmarca o atributo de arquivamento para registrar que aquele arquivo já foi salvo. O diferencial também copia os arquivos alterados, mas não desmarca o atributo, fazendo com que ele copie tudo de novo no próximo ciclo diferencial.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 1)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O conceito está invertido. Quem desmarca é o incremental.",
                "B" to "Incorreta. O incremental realiza alteração (limpa o atributo).",
                "D" to "Incorreta. Backup não exclui arquivos originais em rotinas normais, e bit de paridade é um conceito de armazenamento em RAID, não de backup de arquivo.",
                "E" to "Incorreta. O incremental zera (limpa) o bit, não marca como 1, e nenhum deles altera o arquivo para leitura-apenas."
            )
        ),
        Questao(
            questionId = "info_q2",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Uma organização estabelece a política de realizar a cópia de absolutamente todos os arquivos de um servidor toda sexta-feira, independentemente de terem sofrido alterações recentes ou de possuírem o atributo de arquivamento marcado. Esse tipo de backup, que exige maior tempo de execução e mais espaço de armazenamento, é o:",
            alternatives = listOf(
                Alternative("A", "Diferencial."),
                Alternative("B", "Incremental."),
                Alternative("C", "Diário."),
                Alternative("D", "Cópia."),
                Alternative("E", "Completo (Full/Normal).")
            ),
            correctLetter = "E",
            legalBasis = "A alternativa correta é a 'E'. O backup Completo (ou Normal) copia todos os arquivos selecionados, ignorando o estado do atributo de arquivamento. Por copiar todos os dados integralmente, é o que consome mais tempo e mais espaço em disco.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 2)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O diferencial copia apenas arquivos alterados desde o último backup normal/incremental.",
                "B" to "Incorreta. O incremental copia apenas arquivos alterados e desmarca o atributo.",
                "C" to "Incorreta. O backup diário copia apenas os arquivos modificados no dia da execução.",
                "D" to "Incorreta. Embora o backup de 'Cópia' também copie tudo sem limpar o atributo, a descrição de rotina periódica que dita a fundação da política de segurança é classicamente a do Completo/Normal."
            )
        ),
        Questao(
            questionId = "info_q3",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "A principal distinção conceitual entre um Worm e um Vírus de computador reside no fato de que o Worm:",
            alternatives = listOf(
                Alternative("A", "necessita obrigatoriamente de um arquivo hospedeiro (executável ou documento) para se propagar."),
                Alternative("B", "não se replica automaticamente através de redes."),
                Alternative("C", "ataca exclusivamente o setor de inicialização (Boot) do disco rígido."),
                Alternative("D", "é um programa autônomo e completo, que não precisa de um arquivo hospedeiro ou de execução explícita pelo usuário para se propagar pela rede."),
                Alternative("E", "é incapaz de degradar o desempenho e consumir banda de redes de computadores.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa correta é a 'D'. A principal característica do Worm (Verme) é a sua autonomia. Ao contrário do vírus, ele não precisa ser anexado a um arquivo existente e não exige que o usuário o execute para se espalhar; ele explora vulnerabilidades em redes para se replicar sozinho.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 3)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Esta é a definição clássica de um Vírus, não de um Worm.",
                "B" to "Incorreta. A replicação automática pelas redes é exatamente a função principal do Worm.",
                "C" to "Incorreta. O malware que ataca o setor de boot é o Vírus de Boot.",
                "E" to "Incorreta. Worms frequentemente causam enormes degradações de desempenho e gargalos na banda de rede devido à sua reprodução desenfreada."
            )
        ),
        Questao(
            questionId = "info_q4",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Um órgão público teve seus servidores invadidos por um malware que criptografou diversos processos eletrônicos, tornando-os inacessíveis. Em seguida, os invasores exigiram o pagamento em criptomoedas para fornecer a chave de liberação dos arquivos. Esse tipo de código malicioso é denominado:",
            alternatives = listOf(
                Alternative("A", "Rootkit."),
                Alternative("B", "Ransomware."),
                Alternative("C", "Trojan Banker."),
                Alternative("D", "Adware."),
                Alternative("E", "Spyware.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O Ransomware é o tipo de malware que 'sequestra' os dados do usuário, normalmente aplicando forte criptografia, e exige o pagamento de um resgate (ransom) para fornecer a chave de descriptografia.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 4)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Rootkit serve para ocultar a presença de um invasor no sistema.",
                "C" to "Incorreta. Trojan Banker é voltado para roubo de dados financeiros e bancários silenciosamente.",
                "D" to "Incorreta. Adware é voltado para exibir anúncios indesejados.",
                "E" to "Incorreta. Spyware monitora furtivamente as atividades do usuário para roubar informações, mas não bloqueia os arquivos exigindo resgate."
            )
        ),
        Questao(
            questionId = "info_q5",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Trata-se de um conjunto de programas e técnicas muito sofisticado que permite esconder e assegurar a presença de um invasor ou de um código malicioso em um computador, operando muitas vezes no nível do núcleo (Kernel) do sistema operacional, alterando o que é reportado para os antivírus. A descrição refere-se ao:",
            alternatives = listOf(
                Alternative("A", "Keylogger."),
                Alternative("B", "Backdoor."),
                Alternative("C", "Botnet."),
                Alternative("D", "Rootkit."),
                Alternative("E", "Hoax.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa correta é a 'D'. O termo Rootkit ('kit de raiz' ou de superusuário) designa ferramentas usadas para ocultar malwares e atividades maliciosas no sistema operacional, manipulando o núcleo (kernel) para que antivírus não detectem a invasão.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 5)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Keylogger apenas registra o que é digitado no teclado.",
                "B" to "Incorreta. Backdoor cria uma 'porta dos fundos' para facilitar o retorno do invasor, mas não é um kit de ocultação profunda por si só.",
                "C" to "Incorreta. Botnet é uma rede de computadores zumbis controlada por um atacante.",
                "E" to "Incorreta. Hoax é um boato ou história falsa espalhada na internet."
            )
        ),
        Questao(
            questionId = "info_q6",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Um ataque que corrompe o servidor DNS (envenenamento de cache) para redirecionar de forma transparente a navegação do usuário de um site legítimo (ex: site de um banco) para uma página falsa controlada pelo golpista é conhecido como:",
            alternatives = listOf(
                Alternative("A", "Phishing Scam."),
                Alternative("B", "Defacement."),
                Alternative("C", "Sniffing."),
                Alternative("D", "Man in the Middle."),
                Alternative("E", "Pharming.")
            ),
            correctLetter = "E",
            legalBasis = "A alternativa correta é a 'E'. O Pharming é uma evolução do Phishing que age alterando o sistema de resolução de nomes (DNS). Ao digitar o endereço correto do site, o usuário é redirecionado silenciosamente para um IP malicioso por conta do envenenamento do cache DNS.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 6)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O Phishing tradicional utiliza mensagens falsas (e-mails, SMS) que induzem o usuário a clicar em um link malicioso, não ataca a infraestrutura de DNS.",
                "B" to "Incorreta. Defacement é a desconfiguração visual ('pichação') de uma página web.",
                "C" to "Incorreta. Sniffing é a interceptação (escuta) passiva de pacotes em uma rede.",
                "D" to "Incorreta. Man in the Middle envolve o atacante se posicionar no meio da comunicação, mas a técnica específica de redirecionamento via DNS falso é o Pharming."
            )
        ),
        Questao(
            questionId = "info_q7",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Um servidor público precisa enviar uma circular para 50 destinatários diferentes, mas, por questões de segurança e netiqueta, não deseja que eles vejam os endereços de e-mail uns dos outros. Para garantir isso, os endereços dos destinatários devem ser inseridos no campo:",
            alternatives = listOf(
                Alternative("A", "Para (To)."),
                Alternative("B", "Cc (Com Cópia)."),
                Alternative("C", "Cco (Com Cópia Oculta)."),
                Alternative("D", "Assunto."),
                Alternative("E", "Reply-to.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O campo Cco (Com Cópia Oculta, ou Bcc em inglês) envia a mensagem para os destinatários listados ali de forma que nenhum outro destinatário (seja do 'Para', 'Cc' ou 'Cco') consiga ver o endereço deles.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 7)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Endereços no 'Para' ficam visíveis para todos os destinatários.",
                "B" to "Incorreta. Endereços no 'Cc' também ficam totalmente visíveis para todos.",
                "D" to "Incorreta. O campo Assunto destina-se ao título da mensagem, não a e-mails.",
                "E" to "Incorreta. O campo Reply-to serve para especificar para qual endereço as respostas àquela mensagem devem ser enviadas."
            )
        ),
        Questao(
            questionId = "info_q8",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Ao configurar um cliente de correio eletrônico local (como o Mozilla Thunderbird), um usuário deseja utilizar um protocolo de recebimento que mantenha as mensagens sincronizadas no servidor, permitindo o acesso a partir de múltiplos dispositivos (smartphone, tablet, desktop) simultaneamente e o espelhamento da leitura e organização de pastas. O protocolo ideal para o recebimento, neste caso, é o:",
            alternatives = listOf(
                Alternative("A", "SMTP."),
                Alternative("B", "HTTP."),
                Alternative("C", "POP3."),
                Alternative("D", "IMAP."),
                Alternative("E", "FTP.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa correta é a 'D'. O protocolo IMAP é desenhado para manter as mensagens sincronizadas com o servidor. Ações como ler um e-mail ou criar pastas no cliente refletem diretamente no servidor, sendo ideal para múltiplos dispositivos.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 8)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. SMTP é o protocolo padrão para ENVIO de e-mails, não recebimento.",
                "B" to "Incorreta. HTTP é o protocolo de transferência de hipertexto, base da Web, usado para acessar Webmail, mas não para a configuração de sincronia de um cliente local tradicional.",
                "C" to "Incorreta. POP3 é um protocolo de recebimento que, por padrão, baixa as mensagens e as apaga do servidor, não permitindo sincronização robusta com múltiplos dispositivos.",
                "E" to "Incorreta. FTP é protocolo de transferência de arquivos."
            )
        ),
        Questao(
            questionId = "info_q9",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Ao receber um e-mail com um anexo importante, o usuário deseja repassar essa mensagem a um colega de outro departamento que não estava na lista original de destinatários. Para que o anexo seja incluído automaticamente no novo envio, o usuário deve selecionar a opção:",
            alternatives = listOf(
                Alternative("A", "Responder."),
                Alternative("B", "Responder a todos."),
                Alternative("C", "Encaminhar."),
                Alternative("D", "Arquivar."),
                Alternative("E", "Exportar.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A opção 'Encaminhar' (Forward) permite pegar uma mensagem recebida e enviá-la para novos destinatários, preservando por padrão os arquivos anexos originais na nova mensagem.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 9)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 'Responder' retorna a mensagem apenas ao remetente original e não inclui os anexos recebidos.",
                "B" to "Incorreta. 'Responder a todos' responde ao remetente e aos demais em 'Para' e 'Cc', mas também não anexa os arquivos automaticamente na resposta.",
                "D" to "Incorreta. 'Arquivar' apenas tira a mensagem da Caixa de Entrada para organização.",
                "E" to "Incorreta. 'Exportar' é usado para salvar o e-mail no disco local do computador."
            )
        ),
        Questao(
            questionId = "info_q10",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Quando parceiros comerciais, fornecedores ou clientes acessam partes restritas da rede privada de uma organização por meio da Internet, utilizando autenticação e conexões seguras, eles estão interagindo com a:",
            alternatives = listOf(
                Alternative("A", "Intranet."),
                Alternative("B", "Extranet."),
                Alternative("C", "LAN (Local Area Network)."),
                Alternative("D", "WLAN."),
                Alternative("E", "World Wide Web pública.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A Extranet é justamente a extensão da rede corporativa privada (Intranet) disponibilizada com segurança na Internet para usuários autorizados externos (clientes, fornecedores, parceiros).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 10)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A Intranet é voltada estritamente para o público interno da corporação (funcionários).",
                "C" to "Incorreta. LAN refere-se à arquitetura física de uma rede de curta distância.",
                "D" to "Incorreta. WLAN é uma rede local sem fio (Wireless LAN).",
                "E" to "Incorreta. A WWW pública não exige restrição de acesso e autenticação para fins privados de uma organização."
            )
        ),
        Questao(
            questionId = "info_q11",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Na arquitetura TCP/IP, e de acordo com o modelo de referência OSI, a camada que é responsável por realizar o roteamento e o endereçamento lógico (garantindo que um pacote viaje da rede de origem até a rede de destino) é a camada de:",
            alternatives = listOf(
                Alternative("A", "Enlace de Dados."),
                Alternative("B", "Transporte."),
                Alternative("C", "Rede (ou Internet)."),
                Alternative("D", "Sessão."),
                Alternative("E", "Aplicação.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A camada de Rede (equivalente à camada de Internet no modelo TCP/IP) é responsável pelo endereçamento lógico dos dispositivos (endereço IP) e pelo roteamento, encontrando o melhor caminho entre redes.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 11)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A camada de Enlace trata o endereçamento físico (endereço MAC) e a entrega na rede local.",
                "B" to "Incorreta. A camada de Transporte foca na entrega confiável e sequenciada fim-a-fim (portas).",
                "D" to "Incorreta. Sessão cuida de estabelecer e encerrar diálogos lógicos entre aplicações.",
                "E" to "Incorreta. Aplicação fornece os serviços de rede ao usuário e programas (HTTP, SMTP)."
            )
        ),
        Questao(
            questionId = "info_q12",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Dentre os protocolos da camada de transporte, qual deles é orientado à conexão, confiável e realiza o controle de fluxo, garantindo que os dados cheguem ao destino na sequência correta e retransmitindo pacotes perdidos?",
            alternatives = listOf(
                Alternative("A", "UDP."),
                Alternative("B", "IP."),
                Alternative("C", "TCP."),
                Alternative("D", "ICMP."),
                Alternative("E", "ARP.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O TCP (Transmission Control Protocol) é o protocolo da camada de transporte que garante a entrega dos dados, verificando perdas, ordenando os pacotes e controlando o fluxo da comunicação (confiável e orientado a conexão).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 12)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O UDP também atua na camada de transporte, mas não é orientado à conexão e não garante a entrega (não retransmite pacotes perdidos).",
                "B" to "Incorreta. IP é o protocolo base da camada de Rede.",
                "D" to "Incorreta. ICMP é protocolo da camada de Rede, usado para diagnósticos e erros (ex: Ping).",
                "E" to "Incorreta. ARP atua mapeando endereços IP para MAC."
            )
        ),
        Questao(
            questionId = "info_q13",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Para realizar uma busca no Google restringindo os resultados estritamente a arquivos no formato PDF que contenham a frase exata \"segurança da informação\", um pesquisador deve digitar na barra de pesquisa a seguinte instrução:",
            alternatives = listOf(
                Alternative("A", "segurança da informação type:pdf"),
                Alternative("B", "\"segurança da informação\" filetype:pdf"),
                Alternative("C", "segurança da informação ext:pdf"),
                Alternative("D", "\"segurança da informação\" inurl:pdf"),
                Alternative("E", "[segurança da informação] format:pdf")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O uso de aspas garante a busca pela frase exata. O operador 'filetype:' é o comando específico aceito pelo Google para filtrar os resultados pelo formato ou extensão de arquivo (neste caso, pdf).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 13)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Falta aspas para a frase exata e o operador correto é 'filetype', não 'type'.",
                "C" to "Incorreta. Faltam aspas e o operador formal é 'filetype' (embora o Google às vezes aceite 'ext', a ausência de aspas invalida o 'frase exata').",
                "D" to "Incorreta. 'inurl:' procura a palavra na URL do site, o que não garante ser o formato do documento em si.",
                "E" to "Incorreta. Colchetes não forçam frase exata em sites de busca convencionais e 'format' não é um operador do Google."
            )
        ),
        Questao(
            questionId = "info_q14",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Em relação às tecnologias de navegação na Web, qual é a função principal dos Cookies gerados durante o acesso a sites?",
            alternatives = listOf(
                Alternative("A", "Armazenar cópias visuais de páginas web no disco rígido para acelerar o carregamento futuro (Web Cache)."),
                Alternative("B", "Proteger o computador contra a invasão de vírus polimórficos."),
                Alternative("C", "Armazenar, em pequenos arquivos de texto, informações sobre o visitante, como preferências de idioma, itens de carrinho de compras e estado de autenticação."),
                Alternative("D", "Ocultar o endereço IP do usuário, garantindo navegação totalmente anônima."),
                Alternative("E", "Identificar e bloquear automaticamente janelas do tipo Pop-up.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. Cookies são pequenos arquivos de texto gerados pelos sites e armazenados pelo navegador. Eles servem para lembrar do usuário ('estado'), mantendo a sessão logada, carrinhos de compra salvos e preferências de navegação ativas.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 14)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Este é o conceito de Web Cache (ou histórico de cache do navegador).",
                "B" to "Incorreta. Cookies não são mecanismos de segurança e não detectam vírus; antivírus fazem isso.",
                "D" to "Incorreta. Cookies não oferecem anonimato, na verdade, muitas vezes servem para rastrear o usuário. Quem oculta IP é Proxy, VPN ou redes como Tor.",
                "E" to "Incorreta. O bloqueador de Pop-ups do navegador não possui relação tecnológica com o conceito de Cookies."
            )
        ),
        Questao(
            questionId = "info_q15",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Em navegadores modernos como o Google Chrome, qual é o atalho de teclado padrão em sistemas Windows utilizado para reabrir rapidamente a última aba (guia) que foi fechada de forma acidental?",
            alternatives = listOf(
                Alternative("A", "Ctrl + Shift + T"),
                Alternative("B", "Ctrl + T"),
                Alternative("C", "Ctrl + Shift + N"),
                Alternative("D", "Ctrl + J"),
                Alternative("E", "Ctrl + H")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. O atalho Ctrl + Shift + T restaura as abas que foram recentemente fechadas, na ordem cronológica inversa (da última para as mais antigas).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 15)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Ctrl + T abre uma nova aba em branco.",
                "C" to "Incorreta. Ctrl + Shift + N abre uma nova janela de navegação anônima.",
                "D" to "Incorreta. Ctrl + J abre a guia de downloads do navegador.",
                "E" to "Incorreta. Ctrl + H abre a aba de histórico de navegação."
            )
        ),
        Questao(
            questionId = "info_q16",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Uma empresa de tecnologia decide transferir suas atividades de desenvolvimento para a nuvem. Ela contrata um serviço que fornece não apenas a infraestrutura de hardware (servidores e rede), mas também os sistemas operacionais, banco de dados e ambientes de programação pré-configurados, permitindo que os programadores foquem apenas em criar e testar os aplicativos. Esse modelo de serviço é o:",
            alternatives = listOf(
                Alternative("A", "SaaS (Software as a Service)."),
                Alternative("B", "CaaS (Communication as a Service)."),
                Alternative("C", "DaaS (Data as a Service)."),
                Alternative("D", "IaaS (Infrastructure as a Service)."),
                Alternative("E", "PaaS (Platform as a Service).")
            ),
            correctLetter = "E",
            legalBasis = "A alternativa correta é a 'E'. O PaaS (Plataforma como Serviço) fornece um ambiente completo (hardware + SO + frameworks + banco de dados) focado no ciclo de vida de desenvolvimento, isentando o desenvolvedor da necessidade de configurar os servidores ou SO.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 16)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. SaaS entrega o software final pronto para o usuário (como Gmail, Netflix).",
                "B" to "Incorreta. CaaS é um nicho para infraestrutura de telecomunicações corporativas.",
                "C" to "Incorreta. DaaS foca em disponibilizar bancos de dados ou informações puras.",
                "D" to "Incorreta. IaaS entrega a infraestrutura 'nua' (máquinas virtuais, armazenamento bruto). O cliente precisaria instalar e gerir o SO e o ambiente de programação."
            )
        ),
        Questao(
            questionId = "info_q17",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Uma característica essencial da computação em nuvem permite que o ambiente computacional alocado a um cliente aumente ou diminua seus recursos (processamento, memória, etc.) de forma quase instantânea, transparente e automática, adaptando-se a variações súbitas na carga de trabalho (ex: pico de acessos na Black Friday). Essa característica é a:",
            alternatives = listOf(
                Alternative("A", "Resource Pooling (Agrupamento de Recursos)."),
                Alternative("B", "Measured Service (Serviços Mensurados)."),
                Alternative("C", "Rapid Elasticity (Elasticidade Rápida)."),
                Alternative("D", "Broad Network Access (Amplo Acesso à Rede)."),
                Alternative("E", "On-demand self-service (Autosserviço sob demanda).")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A Elasticidade Rápida é a característica do NIST para Cloud Computing que determina a capacidade do sistema em alocar e desalocar recursos computacionais (escalar para cima ou para baixo) automaticamente de acordo com o nível da demanda de momento.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 17)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Agrupamento de Recursos foca em prover recursos de um pool centralizado com multi-inquilinato.",
                "B" to "Incorreta. Serviços mensurados refere-se ao modelo de tarifação ('pague pelo que usar').",
                "D" to "Incorreta. Amplo acesso significa acessibilidade de vários lugares e dispositivos via internet.",
                "E" to "Incorreta. Autosserviço é a facilidade do próprio cliente solicitar os recursos através de um painel sem precisar ligar para um humano no provedor."
            )
        ),
        Questao(
            questionId = "info_q18",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Na criptografia assimétrica, caso um remetente queira garantir exclusivamente a confidencialidade de um documento que será enviado a um destinatário através da Internet, ele deverá criptografar a mensagem utilizando:",
            alternatives = listOf(
                Alternative("A", "a sua própria chave privada."),
                Alternative("B", "a sua própria chave pública."),
                Alternative("C", "a chave pública do destinatário."),
                Alternative("D", "a chave privada do destinatário."),
                Alternative("E", "o algoritmo de hash MD5.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. Na criptografia assimétrica, o que é criptografado com uma chave só pode ser aberto com a sua par correspondente. Para garantir sigilo para o destinatário, cifra-se com a Chave Pública do destinatário, garantindo que somente a Chave Privada dele conseguirá desembaralhar a mensagem.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 18)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Criptografar com a chave privada do remetente atesta autoria (assinatura), mas qualquer um com a chave pública do remetente pode abrir, ferindo a confidencialidade.",
                "B" to "Incorreta. Criptografar com a pública do remetente faria com que apenas o próprio remetente (com sua privada) conseguisse abrir a mensagem.",
                "D" to "Incorreta. A chave privada não pode ser compartilhada ou estar sob posse de terceiros; o remetente não tem acesso à privada do destinatário.",
                "E" to "Incorreta. Funções de Hash (MD5) não garantem confidencialidade via criptografia reversível, apenas atestam integridade."
            )
        ),
        Questao(
            questionId = "info_q19",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "O recurso da Assinatura Digital envolve a geração de um hash criptográfico do documento original, o qual é posteriormente criptografado com a chave privada do remetente. Essa técnica visa garantir aos documentos eletrônicos, de forma cumulativa, os princípios de:",
            alternatives = listOf(
                Alternative("A", "Confidencialidade e Disponibilidade."),
                Alternative("B", "Autenticidade, Integridade e Não-Repúdio (Irretratabilidade)."),
                Alternative("C", "Confiabilidade, Sigilo e Disponibilidade."),
                Alternative("D", "Privacidade, Controle de Acesso e Escalabilidade."),
                Alternative("E", "Anonimato e Compartilhamento Simétrico.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A assinatura digital fornece: Autenticidade (quem assinou foi dono da chave), Integridade (o uso do hash garante que não houve alterações após a assinatura) e Não-Repúdio (o assinante não pode negar que assinou).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 19)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A assinatura não fornece Confidencialidade (o documento em si não precisa ser cifrado, apenas o hash).",
                "C" to "Incorreta. O documento assinado pode ser público (sem sigilo). Disponibilidade trata da garantia de que o sistema e seus dados fiquem acessíveis a qualquer momento, e a assinatura não é responsável por prover e manter a infraestrutura online.",
                "D" to "Incorreta. Privacidade não é coberta. Controle de acesso é gestão de identidade, e escalabilidade trata do poder de hardware e infraestrutura.",
                "E" to "Incorreta. A assinatura faz exatamente o oposto: identifica categoricamente o autor da mensagem, inviabilizando o anonimato."
            )
        ),
        Questao(
            questionId = "info_q20",
            phaseId = "info_fase_1",
            disciplineId = "informatica",
            statement = "Um criminoso telefona para uma delegacia passando-se por um técnico da equipe de suporte do Governo do Estado. Alegando uma manutenção urgente no servidor, ele persuade um escrivão a fornecer sua senha de acesso ao sistema interno. O método de ataque no qual a confiança ou a ingenuidade do usuário é explorada para a obtenção de dados confidenciais é denominado:",
            alternatives = listOf(
                Alternative("A", "Força Bruta (Brute Force)."),
                Alternative("B", "Phreaking."),
                Alternative("C", "Engenharia Social."),
                Alternative("D", "IP Spoofing."),
                Alternative("E", "Defacement.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A Engenharia Social engloba todas as práticas (manipulação psicológica, lábia, mentiras, urgências forjadas) usadas para fazer com que os próprios usuários entreguem informações ou burlem a segurança do sistema por ingenuidade ou excesso de confiança.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 20)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Força bruta é um ataque tecnológico que testa tentativas de senhas sistematicamente de forma exaustiva.",
                "B" to "Incorreta. Phreaking é a técnica usada especificamente contra centrais ou redes telefônicas para fins de fraude no serviço de telefonia.",
                "D" to "Incorreta. IP Spoofing é o forjamento tecnológico do endereço de IP remetente na camada de rede para enganar sistemas e mascarar rastros.",
                "E" to "Incorreta. Defacement é a desfiguração ou modificação não autorizada na interface gráfica de uma página ou serviço web."
            )
        )
    )
}
