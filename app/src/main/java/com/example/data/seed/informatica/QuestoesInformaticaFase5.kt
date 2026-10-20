package com.example.data.seed.informatica

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesInformaticaFase5 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "info_q81",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Em uma planilha do Microsoft Excel (versões recentes) ou LibreOffice Calc, a função moderna introduzida para substituir as limitações tradicionais do PROCV (permitindo buscar valores em qualquer direção, seja para a esquerda ou para a direita, e retornando correspondências exatas por padrão) denomina-se:",
            alternatives = listOf(
                Alternative("A", "PROCH"),
                Alternative("B", "PROCX (XLOOKUP)"),
                Alternative("C", "PROCV_AVANCADO"),
                Alternative("D", "BUSCARV"),
                Alternative("E", "PROCURAR_DIREITA")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A função PROCX (XLOOKUP) veio para substituir o clássico PROCV e o PROCH. Ela traz como grandes vantagens a capacidade de buscar valores em qualquer direção (à esquerda ou à direita da coluna de referência), busca exata por padrão e suporte a correspondências aproximadas e curingas de forma muito mais simples e robusta.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 81)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O PROCH realiza buscas na horizontal (em linhas), e não substitui o PROCV para buscas verticais em colunas arbitrárias.",
                "C" to "Incorreta. 'PROCV_AVANCADO' não é uma função nativa existente no Excel.",
                "D" to "Incorreta. 'BUSCARV' é a tradução literal usada em algumas versões antigas ou em português de Portugal para o PROCV tradicional.",
                "E" to "Incorreta. 'PROCURAR_DIREITA' não existe; o PROCV original é que possui a limitação clássica de buscar apenas da esquerda para a direita."
            )
        ),
        Questao(
            questionId = "info_q82",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "No sistema operacional Windows 10 e 11, o recurso de 'Restauração do Sistema' cria pontos de recuperação automáticos antes de grandes alterações (como instalações de drivers ou atualizações). Caso o computador apresente instabilidade após uma alteração, a execução da Restauração do Sistema:",
            alternatives = listOf(
                Alternative("A", "Apaga permanentemente todos os arquivos pessoais, fotos e vídeos salvos na pasta Documentos e Área de Trabalho do usuário."),
                Alternative("B", "Reverte arquivos de sistema, registros do Windows, aplicativos instalados e configurações para o estado em que se encontravam na data do ponto de restauração escolhido, sem afetar dados pessoais de arquivos salvos."),
                Alternative("C", "Formata fisicamente o disco rígido e reinstala o sistema operacional do zero."),
                Alternative("D", "Remove apenas os vírus e malwares detectados pelo antivírus."),
                Alternative("E", "Modifica a senha de administrador da rede corporativa.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A Restauração do Sistema do Windows atua alterando arquivos do sistema operacional, chaves do Registro, aplicativos e drivers instalados, revertendo-os para um ponto anterior no tempo. Ela é expressamente projetada para não afetar arquivos pessoais do usuário (como textos, planilhas, fotos e músicas salvos nas pastas do perfil).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 82)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A ferramenta não apaga dados pessoais de arquivos de usuário; essa é uma característica de opções de recuperação como 'Restaurar o PC' (removendo tudo).",
                "C" to "Incorreta. A restauração não formata discos nem reinstala o SO do zero.",
                "D" to "Incorreta. A restauração não é um antivírus e não remove malwares especificamente.",
                "E" to "Incorreta. Senhas de rede ou de contas de usuário não são redefinidas pela Restauração do Sistema."
            )
        ),
        Questao(
            questionId = "info_q83",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Um tipo sofisticado de ataque cibernético ocorre quando criminosos comprometem sites legítimos que são frequentemente visitados pelos funcionários de um órgão público-alvo (como portais de notícias jurídicas ou sindicatos) e inserem neles códigos maliciosos para infectar automaticamente os visitantes que navegam por essas páginas. Esse método de ataque de engenharia social voltado para o ambiente web é conhecido como:",
            alternatives = listOf(
                Alternative("A", "Ataque de Poço de Rega (Watering Hole Attack)."),
                Alternative("B", "Phishing por SMS (Smishing)."),
                Alternative("C", "Ataque de Força Bruta de Senha."),
                Alternative("D", "Spoofing de Endereço IP."),
                Alternative("E", "Ataque de negação de serviço (DoS).")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. O Watering Hole (Ataque do Poço de Rega) baseia-se na estratégia predatória da natureza: os criminosos estudam os hábitos do grupo visado para descobrir quais sites eles costumam acessar (o 'poço de água') e comprometem esses locais para infectar os alvos quando estes aparecem para navegar.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 83)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Smishing é o phishing executado por meio de mensagens SMS em celulares.",
                "C" to "Incorreta. Força bruta é a tentativa sistemática e exaustiva de adivinhar senhas por tentativas mecânicas.",
                "D" to "Incorreta. IP Spoofing é a falsificação de endereços de rede na camada IP.",
                "E" to "Incorreta. DoS visa esgotar a disponibilidade de servidores por sobrecarga de tráfego."
            )
        ),
        Questao(
            questionId = "info_q84",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "No modelo de referência OSI, a camada que se comunica diretamente com o meio físico de transmissão (cabos de par trançado, fibra óptica ou ondas de rádio), transformando os quadros lógicos em sinais elétricos, ópticos ou eletromagnéticos para circulação na rede, é a camada de:",
            alternatives = listOf(
                Alternative("A", "Enlace de Dados (Data Link)."),
                Alternative("B", "Rede (Network)."),
                Alternative("C", "Física (Physical)."),
                Alternative("D", "Transporte."),
                Alternative("E", "Sessão.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A Camada Física (Layer 1) é a camada mais baixa do modelo OSI. Ela lida com a transmissão de bits brutos através de um meio físico, especificando voltagens, pinagens de cabos, taxas de transferência e conversão dos dados binários em sinais físicos reais.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 84)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A camada de Enlace (Camada 2) cuida do endereçamento físico (MAC) e enquadramento, logo acima da física.",
                "B" to "Incorreta. A camada de Rede (Camada 3) gerencia o endereçamento lógico IP e o roteamento.",
                "D" to "Incorreta. A camada de Transporte (Camada 4) cuida da entrega fim-a-fim, portas e confiabilidade (TCP/UDP).",
                "E" to "Incorreta. A camada de Sessão gerencia o estabelecimento e encerramento de conexões lógicas entre aplicações."
            )
        ),
        Questao(
            questionId = "info_q85",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "No sistema operacional Linux, um administrador aplica o comando 'chmod 750 relatorio.sh'. Analisando a notação octal de permissões, quais são os privilégios concedidos, respectivamente, ao Dono (User), ao Grupo (Group) e aos Outros (Others)?",
            alternatives = listOf(
                Alternative("A", "Dono: Leitura, Escrita e Execução; Grupo: Apenas Leitura e Execução; Outros: Nenhum acesso."),
                Alternative("B", "Dono: Apenas Leitura; Grupo: Apenas Escrita; Outros: Execução total."),
                Alternative("C", "Dono: Nenhum acesso; Grupo: Leitura e Escrita; Outros: Leitura, Escrita e Execução."),
                Alternative("D", "Dono: Leitura e Escrita; Grupo: Apenas Execução; Outros: Apenas Leitura."),
                Alternative("E", "Dono: Apenas Execução; Grupo: Apenas Leitura; Outros: Apenas Escrita.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. Na notação octal, cada dígito representa a soma dos bits de permissão (Leitura=4, Escrita=2, Execução=1). O primeiro dígito (7 = 4+2+1) concede permissão total ao Dono; o segundo dígito (5 = 4+1) concede Leitura e Execução ao Grupo; e o terceiro dígito (0) nega qualquer acesso aos Outros.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 85)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Os valores decimais não correspondem à soma matemática dos bits 7, 5 e 0.",
                "C" to "Incorreta. Inverteu completamente a ordem de avaliação das permissões.",
                "D" to "Incorreta. O valor 7 não representa apenas Leitura e Escrita, e sim a soma de todas as três permissões.",
                "E" to "Incorreta. Atribuições incorretas para a matriz de conversão octal padrão do chmod."
            )
        ),
        Questao(
            questionId = "info_q86",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Na evolução do hardware de computadores, a tecnologia de armazenamento secundário conhecida como SSD NVMe (Non-Volatile Memory Express), conectada diretamente através de slots PCI Express (como o formato M.2), apresenta uma vantagem de desempenho colossal em comparação aos antigos SSDs baseados no protocolo SATA. Essa superioridade técnica decorre principalmente do fato de que os SSDs NVMe:",
            alternatives = listOf(
                Alternative("A", "Utilizam fitas magnéticas rotativas que dispensam eletricidade para manter os dados salvos."),
                Alternative("B", "Operam diretamente no barramento PCIe de alta velocidade com paralelismo avançado, eliminando os gargalos do antigo protocolo AHCI/SATA voltado para discos mecânicos."),
                Alternative("C", "São memórias voláteis do tipo SRAM idênticas à memória Cache da CPU."),
                Alternative("D", "Funcionam exclusivamente conectados à porta USB 1.1 da placa-mãe."),
                Alternative("E", "Exigem conexões de cabos paralelos de 80 vias idênticos aos antigos discos IDE.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O protocolo NVMe foi desenhado do zero para aproveitar a altíssima velocidade e largura de banda dos barramentos PCI Express e suporte a dezenas de milhares de filas de comandos paralelas, superando as limitações físicas e de protocolo legadas do SATA/AHCI.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 86)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. SSDs não utilizam fitas magnéticas rotativas (que são mídias sequenciais antigas).",
                "C" to "Incorreta. SSDs são memórias de armazenamento não volátil baseadas em semicondutores flash NAND, e não SRAM volátil.",
                "D" to "Incorreta. Conectam-se em slots M.2 PCIe na placa-mãe, e não em portas USB lentas.",
                "E" to "Incorreta. Cabos paralelos IDE/PATA foram abandonados há muitos anos."
            )
        ),
        Questao(
            questionId = "info_q87",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "No projeto de Bancos de Dados Relacionais, o processo de normalização visa organizar as tabelas para reduzir redundâncias e inconsistências. Qual é o requisito fundamental para que uma tabela seja considerada na **Primeira Forma Normal (1FN)**?",
            alternatives = listOf(
                Alternative("A", "Todos os atributos não-chave devem depender funcionalmente de toda a chave primária."),
                Alternative("B", "Todos os atributos devem conter apenas valores atômicos (indivisíveis), eliminando grupos repetitivos ou colunas multivaloradas."),
                Alternative("C", "A tabela não deve possuir nenhuma dependência transitiva."),
                Alternative("D", "A tabela deve obrigatoriamente possuir mais de 10 chaves estrangeiras ativas."),
                Alternative("E", "Todos os dados devem ser criptografados com o algoritmo AES-256.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A Primeira Forma Normal (1FN) exige que o domínio de cada atributo contenha apenas valores atômicos e que cada célula da tabela contenha um único valor, eliminando listas ou coleções de valores (grupos repetitivos) em uma única linha-coluna.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 87)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A dependência funcional completa em relação à chave primária é o requisito da Segunda Forma Normal (2FN).",
                "C" to "Incorreta. A eliminação de dependências transitivas é o requisito da Terceira Forma Normal (3FN).",
                "D" to "Incorreta. A quantidade de chaves estrangeiras não define regras de normalização de formato.",
                "E" to "Incorreta. Criptografia é um requisito de segurança da informação, não de normalização de banco de dados relacional."
            )
        ),
        Questao(
            questionId = "info_q88",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Na Computação em Nuvem, existe um modelo de computação sem servidor (*Serverless* ou Function-as-a-Service - FaaS) em que o desenvolvedor escreve apenas o código de funções isoladas (como um script de tratamento de dados que roda sob demanda), sem precisar gerenciar servidores, instâncias de máquinas virtuais ou dimensionar capacidade de infraestrutura. Esse modelo reside essencialmente sob a camada de serviço de nuvem denominada:",
            alternatives = listOf(
                Alternative("A", "IaaS (Infrastructure as a Service)."),
                Alternative("B", "PaaS (Platform as a Service)."),
                Alternative("C", "SaaS (Software as a Service)."),
                Alternative("D", "NaaaS (Network as a Service)."),
                Alternative("E", "DaaS (Desktop as a Service).")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O modelo FaaS (Function-as-a-Service) e a computação serverless são considerados uma evolução ou um subconjunto do modelo PaaS (Plataforma como Serviço), pois o fornecedor gerencia todo o ambiente de execução, runtime, hardware e escalabilidade automática, restando ao cliente apenas enviar o código da aplicação.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 88)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. IaaS fornece máquinas virtuais nuas e infraestrutura física onde o cliente gerencia o SO.",
                "C" to "Incorreta. SaaS entrega aplicações finais prontas para o usuário final.",
                "D" to "Incorreta. NaaaS foca em serviços de rede virtualizados.",
                "E" to "Incorreta. DaaS refere-se a áreas de trabalho virtuais (Virtual Desktops) entregues como serviço."
            )
        ),
        Questao(
            questionId = "info_q89",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Para verificar se um certificado digital emitido por uma Autoridade Certificadora (AC) da ICP-Brasil foi revogado antes da data de validade prevista (devido a roubo de chave privada ou desligamento do titular), o sistema de validação pode consultar uma lista oficial atualizada periodicamente ou realizar uma consulta em tempo real. Como se denominam, respectivamente, a lista estática de certificados revogados e o protocolo de consulta online em tempo real?",
            alternatives = listOf(
                Alternative("A", "VPN e SSH"),
                Alternative("B", "LCR (Lista de Certificados Revogados / CRL) e Protocolo OCSP (Online Certificate Status Protocol)"),
                Alternative("C", "DNS e DHCP"),
                Alternative("D", "SPF e DKIM"),
                Alternative("E", "MD5 e SHA-256")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A LCR (ou CRL - Certificate Revocation List) é a lista publicada periodicamente pelas ACs contendo o número de série de todos os certificados invalidados antes do prazo. Já o protocolo OCSP (Online Certificate Status Protocol) permite consultar o status de revogação de um certificado específico em tempo real junto ao servidor da AC.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 89)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. VPN e SSH são protocolos de tunelamento e acesso remoto seguro.",
                "C" to "Incorreta. DNS e DHCP tratam de resolução de nomes e distribuição dinâmica de endereços IP.",
                "D" to "Incorreta. SPF e DKIM são mecanismos de autenticação de e-mails contra spam e spoofing.",
                "E" to "Incorreta. MD5 e SHA-256 são algoritmos de resumo criptográfico (Hash)."
            )
        ),
        Questao(
            questionId = "info_q90",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Ao navegar na internet, os servidores web comunicam-se com os navegadores utilizando códigos de status numéricos de três dígitos no protocolo HTTP. Assinale a alternativa que associa corretamente o código HTTP ao seu significado funcional padrão:",
            alternatives = listOf(
                Alternative("A", "200 OK - Solicitação bem-sucedida / arquivo encontrado e retornado com sucesso."),
                Alternative("B", "404 Not Found - Erro interno crítico no código do servidor web."),
                Alternative("C", "500 Internal Server Error - A página solicitada foi encontrada e carregada perfeitamente."),
                Alternative("D", "403 Forbidden - O servidor foi desligado por falta de energia."),
                Alternative("E", "301 Moved Permanently - O arquivo foi apagado permanentemente da lixeira do servidor.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. O código HTTP 200 (OK) é o padrão de sucesso indicando que a requisição do cliente foi recebida, compreendida e processada com êxito pelo servidor, retornando o recurso solicitado.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 90)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. 404 significa que o recurso/página solicitada não foi encontrado no servidor, e não erro interno de código.",
                "C" to "Incorreta. 500 indica erro interno no servidor, e não que a página foi carregada com sucesso.",
                "D" to "Incorreta. 403 significa acesso proibido (falta de permissão), não tendo relação com desligamento por falta de energia.",
                "E" to "Incorreta. 301 indica redirecionamento permanente de URL, e não esvaziamento de lixeira."
            )
        ),
        Questao(
            questionId = "info_q91",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Em uma infraestrutura de rede corporativa, para monitorar o status de dispositivos como roteadores, switches, impressoras e servidores (coletando métricas de tráfego, consumo de CPU e alarmes de falha), utiliza-se amplamente um protocolo padrão da camada de aplicação do modelo TCP/IP denominado:",
            alternatives = listOf(
                Alternative("A", "SNMP (Simple Network Management Protocol)."),
                Alternative("B", "FTP (File Transfer Protocol)."),
                Alternative("C", "SMTP (Simple Mail Transfer Protocol)."),
                Alternative("D", "HTTP (HyperText Transfer Protocol)."),
                Alternative("E", "ARP (Address Resolution Protocol).")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. O SNMP (Simple Network Management Protocol) é o protocolo padrão da indústria para gerenciamento e monitoramento de dispositivos em redes IP. Ele permite que gerentes de rede coletem estatísticas e configurem parâmetros remotos em equipamentos ativos.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 91)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. FTP é utilizado para transferência de arquivos entre sistemas.",
                "C" to "Incorreta. SMTP é o protocolo padrão para envio de correio eletrônico.",
                "D" to "Incorreta. HTTP é voltado para transferência de páginas web.",
                "E" to "Incorreta. ARP atua na camada de enlace mapeando endereços IP para endereços MAC na rede local."
            )
        ),
        Questao(
            questionId = "info_q92",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "No planejamento de continuidade de negócios e rotinas de salvaguarda de dados, existe uma modalidade de backup que reduz drasticamente o espaço de armazenamento e o tempo de cópia ao gerar arquivos consolidados a partir da união de um backup completo anterior com os blocos de alteração subsequentes, sem exigir a execução repetitiva de múltiplos diferenciais complexos. Esse tipo de backup é conhecido como:",
            alternatives = listOf(
                Alternative("A", "Backup Sintético (Synthetic Backup)."),
                Alternative("B", "Backup Manual por disquete de 3.5 polegadas."),
                Alternative("C", "Backup em fita magnética linear sem compactação."),
                Alternative("D", "Backup por formatação de baixo nível."),
                Alternative("E", "Backup de exclusão absoluta.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. O Backup Sintético é gerado por um processo de software que combina um backup completo anterior com arquivos de backup incremental subsequentes, criando um novo arquivo de backup completo equivalente 'sinteticamente' no servidor de armazenamento, economizando largura de banda de rede.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 92)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Disquetes são mídias obsoletas de baixíssima capacidade (1.44 MB).",
                "C" to "Incorreta. Fitas sem compactação não descrevem o conceito avançado de consolidação sintética.",
                "D" to "Incorreta. Formatação apaga dados, não sendo uma rotina de salvaguarda.",
                "E" to "Incorreta. Termo inventado sem fundamento técnico em rotinas de backup."
            )
        ),
        Questao(
            questionId = "info_q93",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Dentre as diversas pragas virtuais, existe uma categoria de software malicioso projetada especificamente para monitorar e registrar furtivamente todas as teclas digitadas pelo usuário no teclado físico (ou cliques do mouse), com o objetivo principal de capturar senhas bancárias, números de cartões de crédito e mensagens confidenciais. Esse malware é denominado:",
            alternatives = listOf(
                Alternative("A", "Keylogger."),
                Alternative("B", "Adware."),
                Alternative("C", "Worm de rede."),
                Alternative("D", "Firewall de borda."),
                Alternative("E", "Cookie de sessão.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. O Keylogger (registrador de teclas) é um spyware focado em interceptar e armazenar o registro de tudo o que é digitado no teclado pelo usuário, enviando posteriormente os dados coletados de forma oculta para os criminosos.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 93)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Adware exibe propagandas e anúncios comerciais indesejados.",
                "C" to "Incorreta. Worm propaga-se autonomamente consumindo banda de rede, sem focar no registro de teclas.",
                "D" to "Incorreta. Firewall é um dispositivo/software de segurança de rede legítimo.",
                "E" to "Incorreta. Cookie é um pequeno arquivo de texto salvo pelo navegador para lembrar preferências de sites."
            )
        ),
        Questao(
            questionId = "info_q94",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Em uma planilha do Excel, o usuário precisa dividir o valor da célula A1 (que pode conter ocasionalmente o valor zero, gerando erro de divisão) pelo valor da célula B1. Para que a célula exiba a mensagem 'Dado Inválido' caso ocorra qualquer erro matemático ou de referência na fórmula, em vez de exibir o código feio '#DIV/0!', a função ideal a ser aplicada é:",
            alternatives = listOf(
                Alternative("A", "=SE.ERRO(A1/B1; \"Dado Inválido\")"),
                Alternative("B", "=SOMA(A1; B1; \"Dado Inválido\")"),
                Alternative("C", "=SE(A1=0; ERRO; A1/B1)"),
                Alternative("D", "=MÉDIA(A1:B1)"),
                Alternative("E", "=CONT.VALORES(A1:B1)")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. A função SE.ERRO(valor; valor_se_erro) avalia a expressão do primeiro argumento; se ela resultar em qualquer erro padrão do Excel (como #DIV/0!, #VALOR!, #REF!, etc.), a função retorna o valor alternativo especificado no segundo argumento (\"Dado Inválido\").",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 94)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. A função SOMA não trata erros matemáticos e acumula argumentos textuais incorretamente.",
                "C" to "Incorreta. A sintaxe exata para tratamento de erros genéricos no Excel utiliza a função dedicada SE.ERRO.",
                "D" to "Incorreta. A função MÉDIA calcula a média aritmética entre as células.",
                "E" to "Incorreta. CONT.VALORES apenas conta células preenchidas em um intervalo."
            )
        ),
        Questao(
            questionId = "info_q95",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "No Microsoft Word, ao estruturar um relatório oficial longo, um usuário insere uma Quebra de Seção para mudar a orientação da página seguinte para 'Paisagem'. No entanto, ao criar o cabeçalho dessa nova seção, ele percebe que o texto digitado repete-se automaticamente no cabeçalho das páginas anteriores. Para que o cabeçalho da nova seção seja independente e não fique vinculado ao anterior, o usuário deve desativar na guia de cabeçalho a opção:",
            alternatives = listOf(
                Alternative("A", "Vincular à Anterior (Link to Previous)."),
                Alternative("B", "Verificação Ortográfica Automática."),
                Alternative("C", "Alinhamento Justificado."),
                Alternative("D", "Margens Espelhadas."),
                Alternative("E", "Mala Direta Avançada.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. Por padrão, ao criar uma nova seção no Word, o cabeçalho e o rodapé vêm com a opção 'Vincular à Anterior' ativada. Desmarcar esse botão na guia de ferramentas de cabeçalho e rodapé rompe o vínculo com a seção anterior, permitindo personalizar títulos e numerações de forma independente.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 95)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Verificação ortográfica trata de erros de grafia no texto.",
                "C" to "Incorreta. Alinhamento justificado é formatação de parágrafo.",
                "D" to "Incorreta. Margens espelhadas ajustam páginas para encadernação de livros frente e verso.",
                "E" to "Incorreta. Mala Direta serve para gerar documentos em lote."
            )
        ),
        Questao(
            questionId = "info_q96",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Na configuração de redes IPv4, uma máscara de sub-rede representada na notação CIDR como `/24` equivale, em formato decimal pontuado de 4 octetos, a:",
            alternatives = listOf(
                Alternative("A", "255.0.0.0"),
                Alternative("B", "255.255.0.0"),
                Alternative("C", "255.255.255.0"),
                Alternative("D", "255.255.255.255"),
                Alternative("E", "0.0.0.0")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A notação `/24` indica que os primeiros 24 bits do endereço IP são reservados para a rede (equivalente a 8+8+8 bits setados em 1, ou seja, três octetos preenchidos com 255). Em decimal pontuado, isso resulta em `255.255.255.0`.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 96)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 255.0.0.0 corresponde a uma máscara `/8`.",
                "B" to "Incorreta. 255.255.0.0 corresponde a uma máscara `/16`.",
                "D" to "Incorreta. 255.255.255.255 corresponde a uma máscara `/32` (host isolado).",
                "E" to "Incorreta. 0.0.0.0 representa a rota padrão ou ausência de máscara de rede válida."
            )
        ),
        Questao(
            questionId = "info_q97",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Os firewalls tradicionais analisavam o tráfego de rede apenas com base em endereços IP e portas lógicas (Camadas 3 e 4). Com a evolução das ameaças, surgiram os firewalls de nova geração (**NGFW - Next-Generation Firewall**), que incorporam inspeção profunda de pacotes (DPI) e capacidade de identificar aplicações independentemente da porta utilizada, operando até a Camada 7 do modelo OSI. Qual recurso é característico e exclusivo de um NGFW em comparação a um firewall de pacotes legado?",
            alternatives = listOf(
                Alternative("A", "Bloquear tráfego com base na identidade do usuário (integração com Active Directory) e controle de aplicações específicas (ex: bloquear o YouTube mas permitir navegação web genérica no mesmo IP/porta)."),
                Alternative("B", "Substituir inteiramente a necessidade de um antivírus local em todas as estações de trabalho."),
                Alternative("C", "Gerar cópias de segurança incrementais automáticas dos arquivos do servidor."),
                Alternative("D", "Atuar formatando pen drives infectados por vírus de macro."),
                Alternative("E", "Distribuir endereços IP dinâmicos via DHCP para os notebooks da rede.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. Os NGFWs combinam filtragem tradicional de firewall com inspeção profunda de pacotes (DPI), antivírus de borda, prevenção de intrusão (IPS) e controle de aplicativos e identidade de usuários, permitindo aplicar políticas granulares (ex: bloquear protocolos de redes sociais ou streaming por usuário, mesmo trafegando na porta 443 padrão).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 97)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Firewalls de borda não substituem a proteção de endpoints (antivírus local).",
                "C" to "Incorreta. Realizar backups de arquivos é função de softwares de salvaguarda, não de firewall.",
                "D" to "Incorreta. Formatação de mídia física não é competência de firewall de rede.",
                "E" to "Incorreta. Distribuição de IPs é função do protocolo e servidor DHCP."
            )
        ),
        Questao(
            questionId = "info_q98",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "No gerenciamento de processos pelo kernel do sistema operacional Linux, um processo que encerrou sua execução, mas cuja entrada ainda permanece na tabela de processos porque o processo pai ainda não leu o seu código de saída (*status*), é tecnicamente classificado como um processo:",
            alternatives = listOf(
                Alternative("A", "Processo Zumbi (Zombie Process)."),
                Alternative("B", "Processo em Kernel Panic."),
                Alternative("C", "Processo Daemon desativado."),
                Alternative("D", "Processo em Swap de memória."),
                Alternative("E", "Processo de inicialização SysVinit.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. No Linux, um processo Zombie (ou defunct) é aquele que já completou sua execução, mas mantém uma entrada na tabela de processos para que seu processo pai possa ler seu código de retorno. Se o pai nunca fizer a leitura (system call wait), o processo zumbi permanece consumindo um slot na tabela de processos do kernel.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 98)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Kernel Panic é um erro crítico fatal do núcleo do sistema operacional, similar à tela azul do Windows.",
                "C" to "Incorreta. Daemon é um serviço executado em segundo plano de forma legítima.",
                "D" to "Incorreta. Swap é o espaço de paginação em disco.",
                "E" to "Incorreta. SysVinit é um gerenciador clássico de inicialização de serviços do sistema."
            )
        ),
        Questao(
            questionId = "info_q99",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "Para atender a sistemas modernos de inteligência policial que lidam com milhões de dados não estruturados de redes sociais e logs geoespaciais em tempo real, os bancos de dados relacionais tradicionais podem enfrentar gargalos de escalabilidade horizontal. Nesses cenários, recorre-se aos bancos de dados não relacionais (**NoSQL**). Qual categoria de banco NoSQL armazena os dados no formato de documentos flexíveis baseados em árvores hierárquicas (como JSON ou BSON), facilitando consultas complexas em campos aninhados?",
            alternatives = listOf(
                Alternative("A", "Banco de Dados Orientado a Documentos (ex: MongoDB, CouchDB)."),
                Alternative("B", "Banco de Dados Relacional Puro baseado em tabelas estritas e rigorosas com chaves estrangeiras rígidas."),
                Alternative("C", "Banco de Dados baseado estritamente em planilhas do Excel."),
                Alternative("D", "Banco de Dados em Fita Magnética Sequencial."),
                Alternative("E", "Banco de Dados baseado em arquivos de texto simples sem índices.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. Os bancos de dados orientados a documentos (como MongoDB) armazenam dados em estruturas JSON/BSON semiestruturadas. Cada documento encapsula os dados e seus metadados, dispensando esquemas rígidos de tabelas tabulares e permitindo altíssima escalabilidade horizontal.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 99)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Bancos relacionais estruturados em tabelas e chaves estrangeiras rígidas não pertencem à categoria NoSQL de documentos.",
                "C" to "Incorreta. Planilhas do Excel não são sistemas de banco de dados NoSQL corporativos.",
                "D" to "Incorreta. Fitas magnéticas são mídias de backup e armazenamento de longo prazo.",
                "E" to "Incorreta. Arquivos de texto simples sem índices não formam um SGBD NoSQL estruturado."
            )
        ),
        Questao(
            questionId = "info_q100",
            phaseId = "info_fase_5",
            disciplineId = "informatica",
            statement = "No contexto da Computação Forense e da persecução penal no Brasil após a Lei nº 13.964/2019 (Pacote Anticrime), o conjunto de procedimentos formais para documentar a história cronológica e garantir a rastreabilidade e a inviolabilidade de vestígios digitais coletados em uma cena de crime cibernético, desde a apreensão em disco até a análise em laboratório, denomina-se:",
            alternatives = listOf(
                Alternative("A", "Cadeia de Custódia."),
                Alternative("B", "Engenharia Reversa Automatizada."),
                Alternative("C", "Protocolo de Roteamento Estático."),
                Alternative("D", "Formatação de Baixo Nível Forense."),
                Alternative("E", "Certificado Digital ICP-Brasil Tipo A1.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. A Cadeia de Custódia (regulamentada nos artigos 158-A a 158-F do Código de Processo Penal introduzidos pelo Pacote Anticrime) é o conjunto de procedimentos voltados a garantir o rastreamento, a integridade e a autenticidade dos vestígios (físicos ou digitais) coletados, documentando cada passo de seu manuseio para evitar adulterações e garantir validade jurídica em juízo.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 100)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Engenharia reversa é a análise do código de um programa para entender seu funcionamento.",
                "C" to "Incorreta. Roteamento estático refere-se ao encaminhamento de pacotes em roteadores de rede.",
                "D" to "Incorreta. Formatação apaga mídias de forma destrutiva, destruindo vestígios em vez de custodiá-los.",
                "E" to "Incorreta. Certificado digital ICP-Brasil A1 é um arquivo eletrônico de autenticação e assinatura de documentos."
            )
        )
    )
}
