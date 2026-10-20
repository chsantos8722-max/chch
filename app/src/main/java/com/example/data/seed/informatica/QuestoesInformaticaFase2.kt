package com.example.data.seed.informatica

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesInformaticaFase2 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "info_q21",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Durante uma investigação cibernética, identificou-se que os servidores de um tribunal ficaram totalmente inacessíveis aos cidadãos após receberem milhões de requisições simultâneas originadas de milhares de computadores infectados ao redor do mundo (zumbis). Esse ataque, que visa esgotar os recursos do sistema e afetar diretamente o princípio da Disponibilidade, é denominado:",
            alternatives = listOf(
                Alternative("A", "SQL Injection."),
                Alternative("B", "DDoS (Distributed Denial of Service)."),
                Alternative("C", "Zero-Day Exploit."),
                Alternative("D", "Cross-Site Scripting (XSS)."),
                Alternative("E", "ARP Spoofing.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O ataque DDoS (Negação de Serviço Distribuída) utiliza uma rede de máquinas infectadas (Botnet/zumbis) para enviar um volume massivo de requisições simultâneas a um alvo, sobrecarregando sua largura de banda ou processamento até que o serviço saia do ar (indisponibilidade).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 21)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. SQL Injection insere comandos maliciosos em consultas de banco de dados para roubar ou manipular informações, não sendo um ataque focado em sobrecarga distribuída de tráfego.",
                "C" to "Incorreta. Zero-Day refere-se à exploração de uma vulnerabilidade recém-descoberta para a qual o fabricante ainda não lançou correção (patch).",
                "D" to "Incorreta. XSS consiste na injeção de scripts maliciosos (geralmente JavaScript) em páginas web visualizadas por outros usuários.",
                "E" to "Incorreta. ARP Spoofing é uma técnica de falsificação de endereço MAC na rede local para interceptar tráfego (Man-in-the-Middle)."
            )
        ),
        Questao(
            questionId = "info_q22",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "No âmbito da Segurança da Informação, os conceitos fundamentais de proteção são regidos pela tríade CID (Confidencialidade, Integridade e Disponibilidade). Assinale a alternativa que descreve corretamente uma violação direta ao princípio da Integridade:",
            alternatives = listOf(
                Alternative("A", "Um funcionário não autorizado consegue ler um relatório sigiloso de inteligência policial sem alterar seu conteúdo."),
                Alternative("B", "O rompimento de um cabo de fibra óptica deixa o sistema de registro de boletins de ocorrência fora do ar por quatro horas."),
                Alternative("C", "Um invasor intercepta uma transferência bancária em trânsito e altera o valor de R\$ 1.000,00 para R\$ 10.000,00 antes que o pacote chegue ao servidor de destino."),
                Alternative("D", "Um usuário esquece sua senha de acesso e tem sua conta temporariamente bloqueada após três tentativas falhas."),
                Alternative("E", "Um ataque de força bruta descobre a chave de acesso à rede sem fio da corporação.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A Integridade garante que a informação seja mantida em seu estado original, livre de modificações, adições ou exclusões não autorizadas. Alterar o valor de uma transação em trânsito fere diretamente a exatidão e a completude (integridade) do dado.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 22)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A leitura não autorizada de dados sigilosos sem modificação fere exclusivamente o princípio da Confidencialidade.",
                "B" to "Incorreta. A queda de um sistema por falha física ou lógica fere o princípio da Disponibilidade.",
                "D" to "Incorreta. O bloqueio preventivo de conta após erros de senha é um mecanismo legítimo de controle de acesso e proteção (autenticação), não uma violação de integridade.",
                "E" to "Incorreta. A descoberta de senha expõe o sistema ao acesso indevido, ameaçando primariamente a Confidencialidade e o Controle de Acesso."
            )
        ),
        Questao(
            questionId = "info_q23",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Para permitir que um agente em trabalho externo acesse a rede interna (Intranet) de sua instituição utilizando a estrutura pública da Internet, de forma que todo o tráfego seja criptografado e trafegue por um 'túnel' virtual seguro, deve-se utilizar a tecnologia de:",
            alternatives = listOf(
                Alternative("A", "VLAN (Virtual Local Area Network)."),
                Alternative("B", "NAT (Network Address Translation)."),
                Alternative("C", "VPN (Virtual Private Network)."),
                Alternative("D", "Proxy Transparente."),
                Alternative("E", "DMZ (Demilitarized Zone).")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A VPN (Rede Privada Virtual) estabelece uma conexão segura e criptografada (tunelamento, frequentemente via protocolo IPSec ou SSL/TLS) sobre uma rede pública não confiável (como a Internet), conectando o dispositivo remoto à rede privada da organização.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 23)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. VLAN serve para segmentar logicamente uma rede local física (em switches), não para criar túneis criptografados pela Internet.",
                "B" to "Incorreta. NAT é o mecanismo que traduz endereços IP privados de uma rede interna para um endereço IP público para acesso à Internet.",
                "D" to "Incorreta. Um Proxy atua como intermediário de requisições e cache, mas não estabelece, por definição, um túnel criptografado fim-a-fim de rede privada.",
                "E" to "Incorreta. DMZ (Zona Desmilitarizada) é uma sub-rede física ou lógica que separa servidores de acesso externo (como Web e E-mail) da rede interna local."
            )
        ),
        Questao(
            questionId = "info_q24",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Na comparação entre os equipamentos de defesa de perímetro de rede, qual é a principal diferença operacional entre um IDS (Intrusion Detection System) e um IPS (Intrusion Prevention System)?",
            alternatives = listOf(
                Alternative("A", "O IDS bloqueia pacotes maliciosos em tempo real, enquanto o IPS apenas gera relatórios semanais."),
                Alternative("B", "O IDS atua de forma passiva monitorando e gerando alertas sobre atividades suspeitas, enquanto o IPS atua de forma ativa, sendo capaz de bloquear e interromper o tráfego malicioso automaticamente."),
                Alternative("C", "O IDS substitui o uso de antivírus nas estações de trabalho, enquanto o IPS substitui o uso de senhas."),
                Alternative("D", "O IPS funciona exclusivamente contra malwares em pen drives, e o IDS funciona apenas em redes Wi-Fi."),
                Alternative("E", "Ambos realizam exatamente a mesma função, mudando apenas a nomenclatura comercial conforme o fabricante.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O IDS (Sistema de Detecção de Intrusão) analisa o tráfego em busca de assinaturas de ataques ou anomalias e dispara alertas ao administrador (atuação passiva/monitoramento). Já o IPS (Sistema de Prevenção de Intrusão) fica em linha (in-line) com o tráfego e toma ações proativas, descartando pacotes maliciosos e derrubando conexões suspeitas em tempo real.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 24)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Os conceitos foram invertidos; quem bloqueia ativamente em tempo real é o IPS.",
                "C" to "Incorreta. Nem IDS nem IPS substituem antivírus locais (Endpoint Protection) ou políticas de autenticação por senha.",
                "D" to "Incorreta. Ambos são ferramentas de segurança de rede/host e independem de o meio ser cabeado ou Wi-Fi, não sendo restritos a mídias removíveis.",
                "E" to "Incorreta. Existe uma distinção arquitetural e operacional clara entre apenas detectar (IDS) e prevenir/bloquear ativamente (IPS)."
            )
        ),
        Questao(
            questionId = "info_q25",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Um usuário utilizando o modo de 'Navegação Anônima' (ou Janela Privativa) nos navegadores Google Chrome ou Mozilla Firefox está protegido contra o registro local de determinadas informações. Ao fechar todas as janelas anônimas, qual dos itens abaixo NÃO é apagado automaticamente, permanecendo salvo no computador?",
            alternatives = listOf(
                Alternative("A", "O histórico das páginas visitadas durante a sessão anônima."),
                Alternative("B", "Os cookies gerados pelos sites acessados durante a sessão."),
                Alternative("C", "Os arquivos que foram baixados (downloads) e os sites adicionados aos Favoritos durante a sessão."),
                Alternative("D", "Os dados temporários inseridos em formulários de pesquisa na web."),
                Alternative("E", "As credenciais de sessão (login ativo) dos portais visitados.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A navegação anônima descarta histórico de navegação, cookies, dados de formulários e arquivos temporários ao encerrar a janela. Contudo, os arquivos efetivamente baixados (downloads) para as pastas do computador e os marcadores (Favoritos) criados pelo usuário são mantidos permanentemente no dispositivo.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 25)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O histórico de navegação não é salvo localmente ao usar a guia anônima.",
                "B" to "Incorreta. Os cookies são mantidos apenas enquanto a janela anônima está aberta e são destruídos assim que ela é fechada.",
                "D" to "Incorreta. Dados de formulários e buscas não ficam gravados no autocompletar após o fechamento da sessão privativa.",
                "E" to "Incorreta. Como os cookies de sessão são apagados ao fechar a janela, os logins realizados são encerrados localmente."
            )
        ),
        Questao(
            questionId = "info_q26",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Quando um notebook se conecta a uma rede local corporativa, ele precisa receber automaticamente um endereço IP válido, máscara de sub-rede, gateway padrão e endereço de servidor DNS para conseguir navegar. O protocolo da arquitetura TCP/IP responsável por distribuir e atribuir essas configurações de forma dinâmica aos clientes na rede é o:",
            alternatives = listOf(
                Alternative("A", "DNS."),
                Alternative("B", "DHCP."),
                Alternative("C", "SNMP."),
                Alternative("D", "SSH."),
                Alternative("E", "Telnet.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O protocolo DHCP (Dynamic Host Configuration Protocol) tem a função de conceder e gerenciar, de forma automática e dinâmica, endereços IP e demais parâmetros de configuração de rede (máscara, gateway, DNS) para os dispositivos que se conectam à rede.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 26)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O DNS (Domain Name System) traduz nomes de domínio (ex: www.gov.br) em endereços IP numéricos, mas não distribui configurações de rede para as máquinas.",
                "C" to "Incorreta. O SNMP (Simple Network Management Protocol) é utilizado para monitoramento e gerenciamento de dispositivos de rede (roteadores, switches, impressoras).",
                "D" to "Incorreta. O SSH (Secure Shell) é um protocolo para acesso e administração remota segura via linha de comando criptografada.",
                "E" to "Incorreta. O Telnet também permite acesso remoto via linha de comando, porém sem criptografia (em texto claro)."
            )
        ),
        Questao(
            questionId = "info_q27",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "No sistema operacional Windows 10 e 11 (configuração padrão), ao selecionar um arquivo armazenado no disco rígido local (C:) e pressionar a combinação de teclas 'Shift + Delete', o que acontece com o arquivo após a confirmação do usuário?",
            alternatives = listOf(
                Alternative("A", "O arquivo é movido para a Lixeira e compactado para economizar espaço."),
                Alternative("B", "O arquivo é enviado para a pasta 'Arquivos Temporários' por 30 dias."),
                Alternative("C", "O arquivo é excluído permanentemente do sistema de arquivos, sem passar pela Lixeira."),
                Alternative("D", "O arquivo é ocultado da visualização do Explorador de Arquivos, mas permanece intacto na mesma pasta."),
                Alternative("E", "O arquivo é movido para a Área de Transferência para ser colado em outro diretório.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. Enquanto a tecla 'Delete' isolada envia arquivos do disco local para a Lixeira (permitindo restauração simples), o atalho 'Shift + Delete' aciona a exclusão direta e permanente, ignorando a Lixeira.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 27)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 'Shift + Delete' justamente evita que o arquivo vá para a Lixeira.",
                "B" to "Incorreta. Não existe envio automático para pasta de arquivos temporários ao deletar itens.",
                "D" to "Incorreta. Para ocultar um arquivo, deve-se alterar suas propriedades (atributo Oculto), o que não tem relação com o atalho de exclusão.",
                "E" to "Incorreta. O atalho para mover (recortar) para a Área de Transferência é o 'Ctrl + X'."
            )
        ),
        Questao(
            questionId = "info_q28",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "O Windows 10 e o Windows 11 contam com um recurso nativo de 'Histórico da Área de Transferência', que permite visualizar e colar múltiplos itens que foram copiados anteriormente (e não apenas o último item copiado com Ctrl + C). Qual é o atalho de teclado utilizado para abrir esse painel de histórico?",
            alternatives = listOf(
                Alternative("A", "Ctrl + Shift + V"),
                Alternative("B", "Tecla Windows + V"),
                Alternative("C", "Alt + Tab"),
                Alternative("D", "Tecla Windows + D"),
                Alternative("E", "Ctrl + Alt + V")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O atalho 'Tecla Windows (Win) + V' abre a janela flutuante do Histórico da Área de Transferência, permitindo selecionar recortes anteriores e fixar textos ou imagens usados com frequência.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 28)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 'Ctrl + Shift + V' é utilizado em diversos programas e navegadores para colar texto sem formatação.",
                "C" to "Incorreta. 'Alt + Tab' serve para alternar entre as janelas e aplicativos abertos.",
                "D" to "Incorreta. 'Tecla Windows + D' minimiza ou restaura todas as janelas para exibir a Área de Trabalho (Desktop).",
                "E" to "Incorreta. 'Ctrl + Alt + V' é tradicionalmente usado no pacote MS Office para abrir a caixa de diálogo 'Colar Especial'."
            )
        ),
        Questao(
            questionId = "info_q29",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "No sistema operacional Linux, um administrador precisa alterar as permissões de acesso (leitura, escrita e execução) de um arquivo de script chamado 'backup.sh' para que o proprietário tenha controle total e outros usuários possam apenas lê-lo e executá-lo. Qual comando nativo é utilizado para modificar essas permissões de arquivo?",
            alternatives = listOf(
                Alternative("A", "chown"),
                Alternative("B", "chmod"),
                Alternative("C", "grep"),
                Alternative("D", "mkdir"),
                Alternative("E", "ps")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O comando 'chmod' (change mode) é utilizado no Linux/Unix para alterar as permissões de leitura (r), escrita (w) e execução (x) de arquivos e diretórios para o dono, grupo e outros usuários (ex: chmod 755 backup.sh).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 29)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O comando 'chown' (change owner) altera o proprietário (dono) e o grupo de um arquivo, mas não os seus bits de permissão.",
                "C" to "Incorreta. O comando 'grep' é utilizado para buscar e filtrar padrões de texto dentro de arquivos ou saídas de comandos.",
                "D" to "Incorreta. O comando 'mkdir' (make directory) serve exclusivamente para criar novos diretórios (pastas).",
                "E" to "Incorreta. O comando 'ps' (process status) exibe informações sobre os processos que estão em execução no sistema."
            )
        ),
        Questao(
            questionId = "info_q30",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Seguindo a estrutura padrão da árvore de diretórios do sistema operacional Linux (FHS - Filesystem Hierarchy Standard), em qual diretório ficam armazenados os arquivos de configuração globais do sistema e dos programas instalados?",
            alternatives = listOf(
                Alternative("A", "/bin"),
                Alternative("B", "/home"),
                Alternative("C", "/etc"),
                Alternative("D", "/dev"),
                Alternative("E", "/tmp")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O diretório '/etc' armazena os arquivos de configuração do sistema operacional, scripts de inicialização e configurações globais dos serviços instalados (como configurações de rede, usuários em /etc/passwd, etc.).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 30)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O diretório '/bin' armazena comandos e binários executáveis essenciais para o funcionamento básico do sistema.",
                "B" to "Incorreta. O diretório '/home' contém as pastas pessoais dos usuários comuns do sistema.",
                "D" to "Incorreta. O diretório '/dev' contém arquivos especiais que representam dispositivos de hardware (discos, terminais, portas USB).",
                "E" to "Incorreta. O diretório '/tmp' é destinado a arquivos temporários gerados pelo sistema ou aplicativos."
            )
        ),
        Questao(
            questionId = "info_q31",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "No Microsoft Excel (ou LibreOffice Calc), considere que as células de A1 até A4 possuem os valores 10, 20, 30 e 40, respectivamente. Se um usuário inserir na célula B1 a fórmula '=SOMA(A1:A4; A3)' e pressionar Enter, qual será o resultado numérico exibido?",
            alternatives = listOf(
                Alternative("A", "40"),
                Alternative("B", "70"),
                Alternative("C", "100"),
                Alternative("D", "130"),
                Alternative("E", "140")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa correta é a 'D'. Na sintaxe do Excel/Calc, os dois-pontos (:) indicam um intervalo contínuo ('até') e o ponto e vírgula (;) indica uma adição de argumento ('e'). Portanto, a fórmula soma primeiro o intervalo A1:A4 (10 + 20 + 30 + 40 = 100) e depois soma novamente o valor isolado da célula A3 (30), totalizando 100 + 30 = 130.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 31)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 40 seria apenas a soma de A1 e A3 (10 + 30), o que ocorreria se a fórmula usasse apenas ponto e vírgula '=SOMA(A1;A3)'.",
                "B" to "Incorreta. 70 seria a soma de A1 + A2 + A4 (ignorando A3) ou A3 + A4.",
                "C" to "Incorreta. 100 é apenas a soma do intervalo A1:A4, esquecendo de somar o segundo argumento '; A3' ao final da fórmula.",
                "E" to "Incorreta. 140 somaria A4 (40) no segundo argumento em vez de A3 (30)."
            )
        ),
        Questao(
            questionId = "info_q32",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Ao construir uma planilha no Excel para calcular descontos salariais, um analista escreve na célula C2 a fórmula '=B2*\$D\$1' e, em seguida, utiliza a alça de preenchimento para arrastar a fórmula uma linha para baixo (para a célula C3). Qual será a fórmula resultante gravada na célula C3?",
            alternatives = listOf(
                Alternative("A", "=B3*\$D\$2"),
                Alternative("B", "=B2*\$D\$1"),
                Alternative("C", "=B3*\$D\$1"),
                Alternative("D", "=C3*\$D\$1"),
                Alternative("E", "=B3*D2")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A referência 'B2' é relativa (sem cifrão), portanto, ao ser arrastada uma linha para baixo, a linha se atualiza para 'B3'. Já a referência '\$D\$1' é absoluta (com cifrão antes da coluna e da linha), permanecendo travada e inalterada como '\$D\$1' independentemente de para onde a fórmula seja copiada.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 32)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O cifrão antes do número 1 em '\$D\$1' impede que a linha mude para 2.",
                "B" to "Incorreta. Como 'B2' não possui cifrão, sua linha obrigatoriamente sofre incremento ao ser arrastada para baixo.",
                "D" to "Incorreta. Arrastar verticalmente para baixo altera apenas o número da linha nas referências relativas, não a letra da coluna (B não vira C).",
                "E" to "Incorreta. Os símbolos de cifrão nunca desaparecem sozinhos ao arrastar a alça de preenchimento."
            )
        ),
        Questao(
            questionId = "info_q33",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "No Microsoft Word, um servidor precisa elaborar um documento oficial no qual as três primeiras páginas estejam orientadas no formato 'Retrato' e apenas a quarta página (que contém uma tabela extensa) esteja no formato 'Paisagem', voltando para 'Retrato' na quinta página. Para aplicar configurações de layout independentes dentro do mesmo arquivo, é indispensável utilizar o recurso de:",
            alternatives = listOf(
                Alternative("A", "Quebra de Página simples (Ctrl + Enter)."),
                Alternative("B", "Quebra de Seção."),
                Alternative("C", "Mala Direta."),
                Alternative("D", "Marcadores e Numeração."),
                Alternative("E", "Referência Cruzada.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A Quebra de Seção divide o documento em partes logicamente independentes, permitindo que cada seção tenha suas próprias configurações de página, como orientação (Retrato/Paisagem), margens, tamanho do papel e cabeçalhos/rodapés distintos.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 33)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A Quebra de Página simples apenas empurra o cursor para a página seguinte, mantendo exatamente a mesma formatação de orientação em todo o documento.",
                "C" to "Incorreta. Mala Direta serve para gerar documentos em lote (cartas, etiquetas, e-mails) combinando um documento base com uma lista de destinatários.",
                "D" to "Incorreta. Marcadores e Numeração servem apenas para organizar listas de tópicos no texto.",
                "E" to "Incorreta. Referência Cruzada cria links internos que apontam para outros elementos do mesmo documento (como tabelas, figuras ou títulos)."
            )
        ),
        Questao(
            questionId = "info_q34",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Na arquitetura de hardware de um computador moderno, existem diferentes tipos de memória organizados em uma hierarquia de velocidade e capacidade. Qual é a memória volátil de altíssima velocidade, fabricada com tecnologia SRAM, que fica fisicamente integrada dentro do próprio processador (CPU) para armazenar os dados e instruções mais frequentemente requisitados?",
            alternatives = listOf(
                Alternative("A", "Memória ROM (BIOS)."),
                Alternative("B", "Memória Cache (L1, L2, L3)."),
                Alternative("C", "Memória Virtual (Arquivo de Paginação)."),
                Alternative("D", "Unidade de Estado Sólido (SSD NVMe)."),
                Alternative("E", "Memória RAM principal (DDR4/DDR5).")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A memória Cache (dividida em níveis L1, L2 e L3) é uma memória volátil estática (SRAM) extremamente rápida localizada no interior do chip do processador. Sua função é atuar como intermediária entre a CPU e a memória RAM, reduzindo o tempo de espera do processador.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 34)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A memória ROM não é volátil (mantém os dados sem energia) e serve para guardar o firmware de inicialização da placa-mãe.",
                "C" to "Incorreta. Memória Virtual é um espaço reservado no disco de armazenamento (HD/SSD) para simular memória RAM quando esta se esgota, sendo muito mais lenta.",
                "D" to "Incorreta. O SSD é uma memória secundária de armazenamento em massa (não volátil), usada para guardar o sistema operacional e arquivos permanentes.",
                "E" to "Incorreta. A RAM principal (DRAM) fica nos pentes conectados aos slots da placa-mãe, sendo mais lenta e de maior capacidade que a memória Cache interna da CPU."
            )
        ),
        Questao(
            questionId = "info_q35",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Em servidores de armazenamento de dados, a tecnologia RAID (Redundant Array of Independent Disks) combina múltiplos discos físicos para obter maior desempenho e/ou tolerância a falhas. Qual nível de RAID funciona exclusivamente por meio do 'espelhamento' (mirroring), gravando exatamente os mesmos dados simultaneamente em dois discos, garantindo alta segurança caso um deles queime?",
            alternatives = listOf(
                Alternative("A", "RAID 0."),
                Alternative("B", "RAID 1."),
                Alternative("C", "RAID 5."),
                Alternative("D", "RAID 6."),
                Alternative("E", "JBOD.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O RAID 1 realiza o espelhamento (mirroring) de dados: tudo o que é gravado no Disco 1 é duplicado exatamente igual no Disco 2. Se um disco falhar fisicamente, o sistema continua operando normalmente a partir da cópia espelhada.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 35)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O RAID 0 trabalha com fracionamento/distribuicão (striping) focado apenas em velocidade, não possuindo nenhuma redundância ou tolerância a falhas (se um disco parar, perde-se tudo).",
                "C" to "Incorreta. O RAID 5 utiliza distribuição de dados com bits de paridade distribuídos entre pelo menos 3 discos, não espelhamento puro.",
                "D" to "Incorreta. O RAID 6 é similar ao RAID 5, mas utiliza dupla paridade distribuída (exigindo no mínimo 4 discos).",
                "E" to "Incorreta. JBOD (Just a Bunch Of Disks) apenas concatena discos para somar seus espaços como se fossem uma única unidade lógica, sem espelhamento ou paridade."
            )
        ),
        Questao(
            questionId = "info_q36",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Os programas espiões (Spywares) podem utilizar diferentes mecanismos para capturar informações confidenciais da vítima. Quando um golpista instala um código malicioso capaz de tirar 'fotos' (capturas de tela) da região próxima ao cursor do mouse no exato momento em que o usuário clica nos botões de um teclado virtual bancário, ele está utilizando especificamente um:",
            alternatives = listOf(
                Alternative("A", "Keylogger."),
                Alternative("B", "Screenlogger."),
                Alternative("C", "Adware."),
                Alternative("D", "Time Bomb."),
                Alternative("E", "Scareware.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O Screenlogger é uma variação avançada de spyware desenvolvida justamente para burlar os teclados virtuais de bancos: ele monitora a posição do cursor e captura imagens da tela (screenshots) a cada clique do mouse.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 36)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O Keylogger captura apenas as teclas digitadas no teclado físico, sendo ineficaz contra cliques de mouse em teclados virtuais na tela.",
                "C" to "Incorreta. Adware tem a finalidade de exibir propagandas e anúncios publicitários sem autorização.",
                "D" to "Incorreta. Time Bomb (Bomba Lógica) é um código programado para ser ativado apenas em uma data, hora ou condição específica.",
                "E" to "Incorreta. Scareware induz o usuário ao medo (ex: falsos alertas de que o PC está cheio de vírus) para convencê-lo a comprar ou instalar um software falso."
            )
        ),
        Questao(
            questionId = "info_q37",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Na Computação em Nuvem (Cloud Computing), além dos modelos de serviço (IaaS, PaaS, SaaS), existem os modelos de implantação. Quando um órgão governamental mantém uma nuvem privada interna para armazenar dados sigilosos de segurança pública, mas a integra com uma nuvem pública comercial para rodar um portal de serviços de consulta aberta ao cidadão, mantendo a orquestração entre ambas, configura-se uma:",
            alternatives = listOf(
                Alternative("A", "Nuvem Comunitária."),
                Alternative("B", "Nuvem Híbrida."),
                Alternative("C", "Nuvem Pública Estendida."),
                Alternative("D", "Nuvem Descentralizada."),
                Alternative("E", "Grid Computing.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A Nuvem Híbrida é a composição de duas ou mais infraestruturas de nuvem distintas (como uma Privada e uma Pública) que permanecem como entidades únicas, mas são conectadas por tecnologias padronizadas que permitem a portabilidade de dados e aplicações entre elas.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 37)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A Nuvem Comunitária é compartilhada por várias organizações distintas que possuem interesses, missões ou requisitos de conformidade em comum.",
                "C" to "Incorreta. 'Nuvem Pública Estendida' não é um modelo oficial de implantação definido pelo NIST.",
                "D" to "Incorreta. 'Nuvem Descentralizada' não corresponde à nomenclatura técnica dos modelos de implantação de nuvem.",
                "E" to "Incorreta. Grid Computing (Computação em Grade) é um paradigma de processamento distribuído para resolver tarefas matemáticas pesadas, não um modelo de implantação de nuvem."
            )
        ),
        Questao(
            questionId = "info_q38",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Para fortalecer a proteção das contas de e-mail institucional e sistemas policiais, recomenda-se o uso de Autenticação Multifator (MFA / 2FA). Assinale a alternativa que apresenta um exemplo legítimo de combinação de DOIS fatores de autenticação de naturezas distintas:",
            alternatives = listOf(
                Alternative("A", "Digitar uma senha alfanumérica e, em seguida, responder a uma pergunta secreta ('qual o nome do seu primeiro animal de estimação?')."),
                Alternative("B", "Digitar um PIN numérico de 6 dígitos e, na tela seguinte, digitar uma senha com caracteres especiais."),
                Alternative("C", "Digitar a senha pessoal do usuário (algo que você sabe) e validar a impressão digital no leitor biométrico (algo que você é)."),
                Alternative("D", "Fazer login utilizando o nome de usuário no computador do trabalho e repetir a mesma senha no navegador do celular."),
                Alternative("E", "Utilizar a leitura da íris seguida pelo reconhecimento facial na mesma câmera.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. A Autenticação Multifator exige a combinação de pelo menos duas categorias diferentes entre: 1) Algo que você sabe (senha, PIN); 2) Algo que você tem (token físico, celular, cartão inteligente); e 3) Algo que você é (biometria: digital, face, íris). Senha + Biometria combina 'algo que sabe' com 'algo que é'.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 38)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Tanto a senha quanto a resposta de uma pergunta secreta pertencem à mesma categoria ('algo que você sabe'), configurando apenas autenticação em duas etapas de mesmo fator.",
                "B" to "Incorreta. PIN e senha são ambos fatores de conhecimento ('algo que você sabe').",
                "D" to "Incorreta. Digitar a mesma senha em dois aparelhos diferentes continua utilizando apenas um único fator ('algo que você sabe').",
                "E" to "Incorreta. Íris e reconhecimento facial pertencem ambos à mesma categoria biométrica ('algo que você é')."
            )
        ),
        Questao(
            questionId = "info_q39",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Em uma rede local cabeada (Ethernet), qual equipamento opera tipicamente na Camada 2 (Enlace) do modelo OSI, utilizando uma tabela de endereços físicos (MAC Address) para encaminhar os quadros de dados exclusivamente para a porta onde está conectado o computador de destino, evitando colisões desnecessárias?",
            alternatives = listOf(
                Alternative("A", "Hub (Concentrador)."),
                Alternative("B", "Repetidor."),
                Alternative("C", "Modem."),
                Alternative("D", "Switch (Comutador)."),
                Alternative("E", "Firewall de Aplicação (WAF).")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa correta é a 'D'. O Switch (comutador) é um equipamento inteligente de Camada 2 que aprende o endereço MAC de cada placa de rede conectada às suas portas, direcionando os quadros apenas para a porta de destino correta (segmentando os domínios de colisão).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 39)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O Hub opera na Camada 1 (Física) e não lê endereços MAC; ele simplesmente replica (faz broadcast) o sinal elétrico para todas as portas indistintamente.",
                "B" to "Incorreta. O Repetidor também atua na Camada 1 apenas regenerando e amplificando o sinal físico para alcançar distâncias maiores.",
                "C" to "Incorreta. O Modem atua na modulação e demodulação de sinais para conectar a rede local à infraestrutura da operadora de telecomunicações.",
                "E" to "Incorreta. O WAF (Web Application Firewall) atua na Camada 7 (Aplicação), inspecionando tráfego HTTP/HTTPS para proteger servidores web."
            )
        ),
        Questao(
            questionId = "info_q40",
            phaseId = "info_fase_2",
            disciplineId = "informatica",
            statement = "Ao acessar o portal de serviços de um banco ou de um órgão público na Web, o usuário observa a presença de um ícone de cadeado fechado ao lado da URL, que inicia com o prefixo 'https://'. Isso indica que a comunicação entre o navegador e o servidor está protegida criptograficamente na camada de transporte por meio dos protocolos:",
            alternatives = listOf(
                Alternative("A", "FTP ou Telnet."),
                Alternative("B", "SSL ou TLS."),
                Alternative("C", "POP3 ou IMAP."),
                Alternative("D", "ARP ou RARP."),
                Alternative("E", "SNMP ou ICMP.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O protocolo HTTPS (HyperText Transfer Protocol Secure) é a junção do protocolo de navegação HTTP com uma camada de segurança e criptografia implementada pelos protocolos SSL (Secure Sockets Layer) ou seu sucessor mais moderno e seguro, o TLS (Transport Layer Security), operando por padrão na porta 443.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 40)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. FTP e Telnet são protocolos antigos que trafegam dados em texto claro (sem criptografia) e não compõem o HTTPS.",
                "C" to "Incorreta. POP3 e IMAP são protocolos exclusivos para recebimento de mensagens de correio eletrônico.",
                "D" to "Incorreta. ARP e RARP são protocolos de resolução de endereços físicos (MAC) na rede local.",
                "E" to "Incorreta. SNMP (gerenciamento) e ICMP (mensagens de controle/diagnóstico) não fornecem camada criptográfica para navegação web."
            )
        )
    )
}
