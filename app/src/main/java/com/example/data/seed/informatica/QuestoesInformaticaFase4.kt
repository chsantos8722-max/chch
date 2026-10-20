package com.example.data.seed.informatica

import com.example.data.db.entity.Questao
import com.example.model.Alternative

object QuestoesInformaticaFase4 {
    fun getQuestions(): List<Questao> = listOf(
        Questao(
            questionId = "info_q61",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Em uma planilha do Microsoft Excel (ou LibreOffice Calc), a célula A1 armazena a média final de um candidato, cujo valor atual é 6. Na célula B1, foi inserida a seguinte fórmula condicional aninhada: '=SE(A1>=7; \"Aprovado\"; SE(A1>=5; \"Recuperação\"; \"Reprovado\"))'. Qual será o resultado exibido na célula B1?",
            alternatives = listOf(
                Alternative("A", "Aprovado"),
                Alternative("B", "Recuperação"),
                Alternative("C", "Reprovado"),
                Alternative("D", "VERDADEIRO"),
                Alternative("E", "#VALOR!")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A função SE avalia primeiramente o teste lógico 'A1>=7'. Como A1 vale 6, o teste é FALSO, fazendo o Excel pular o primeiro resultado ('Aprovado') e avaliar o segundo SE aninhado: 'A1>=5'. Como 6 é maior ou igual a 5, este segundo teste é VERDADEIRO, retornando o texto 'Recuperação'.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 61)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Para retornar 'Aprovado', o valor de A1 precisaria ser maior ou igual a 7.",
                "C" to "Incorreta. Para retornar 'Reprovado', o valor de A1 precisaria ser estritamente menor que 5.",
                "D" to "Incorreta. A função retorna o valor definido nos argumentos de texto, e não o valor booleano puro do teste lógico.",
                "E" to "Incorreta. A sintaxe da fórmula está perfeitamente construída, não gerando erro de valor."
            )
        ),
        Questao(
            questionId = "info_q62",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "No Microsoft Excel, um analista possui os valores 15, 42, 8, 90 e 63 distribuídos no intervalo de A1 até A5. Caso ele deseje descobrir qual é o SEGUNDO maior valor desse conjunto de dados, qual fórmula deverá utilizar?",
            alternatives = listOf(
                Alternative("A", "=MÁXIMO(A1:A5; 2)"),
                Alternative("B", "=MAIOR(A1:A5; 2)"),
                Alternative("C", "=SEGUNDO.MAIOR(A1:A5)"),
                Alternative("D", "=MENOR(A1:A5; 2)"),
                Alternative("E", "=MED(A1:A5)")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A função MAIOR(matriz; k) retorna o k-ésimo maior valor de um conjunto de dados. Ao informar o argumento '2' após o ponto e vírgula, a função busca o 2º maior número da lista (que, no caso, seria o 63, ficando atrás apenas do 90).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 62)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A função MÁXIMO retorna apenas o maior valor absoluto de todos (o 1º maior) e não aceita um segundo argumento para indicar posição (se colocado, somaria o número 2 à avaliação como se fosse parte do conjunto).",
                "C" to "Incorreta. A função 'SEGUNDO.MAIOR' não existe na biblioteca do Excel.",
                "D" to "Incorreta. A função MENOR(A1:A5; 2) retornaria o segundo menor valor do intervalo (que seria o 15).",
                "E" to "Incorreta. A função MED retorna a mediana (o valor central de uma distribuição ordenada), que corresponde ao 3º elemento em uma lista de 5 itens."
            )
        ),
        Questao(
            questionId = "info_q63",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Durante a elaboração conjunta de uma minuta de portaria no Microsoft Word, o chefe de uma seção deseja que todas as inserções, exclusões e mudanças de formatação feitas pelos revisores fiquem visualmente destacadas no documento (geralmente com sublinhados e textos tachados em cores diferentes), permitindo aceitá-las ou rejeitá-las posteriormente. Para isso, deve-se ativar na guia 'Revisão' o recurso:",
            alternatives = listOf(
                Alternative("A", "Mala Direta."),
                Alternative("B", "Controlar Alterações."),
                Alternative("C", "Autocorreção."),
                Alternative("D", "Pincel de Formatação."),
                Alternative("E", "Comparar Índices.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O recurso 'Controlar Alterações' (atalho clássico Ctrl + Shift + E), localizado na guia Revisão, registra todas as edições feitas no documento por diferentes autores, possibilitando que o responsável revise cada modificação individualmente e decida se deve Aceitar ou Rejeitar a mudança.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 63)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Mala Direta fica na guia Correspondências e serve para produzir documentos padronizados em massa.",
                "C" to "Incorreta. Autocorreção corrige erros de digitação automaticamente enquanto o usuário escreve, sem manter histórico de revisão colaborativa.",
                "D" to "Incorreta. Pincel de Formatação fica na guia Página Inicial e apenas replica estilos visuais de um texto para outro.",
                "E" to "Incorreta. O recurso 'Comparar Índices' não existe; há o botão 'Comparar', usado para confrontar dois arquivos salvos separadamente."
            )
        ),
        Questao(
            questionId = "info_q64",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Para evitar que dados sensíveis de investigações sejam acessados caso um notebook institucional seja furtado ou perdido, o administrador de TI decide criptografar integralmente o disco rígido (SSD) do equipamento utilizando a ferramenta nativa de criptografia de unidade completa presente nas edições Pro e Enterprise do Windows 10 e 11. Essa ferramenta denomina-se:",
            alternatives = listOf(
                Alternative("A", "Windows Defender Firewall."),
                Alternative("B", "BitLocker."),
                Alternative("C", "Desfragmentador de Disco."),
                Alternative("D", "Windows Sandbox."),
                Alternative("E", "ReadyBoost.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O BitLocker é o recurso nativo de criptografia de unidade de disco completa (Full Disk Encryption) do Windows. Ele frequentemente trabalha em conjunto com o chip de segurança física TPM (Trusted Platform Module) da placa-mãe para proteger volumes inteiros (discos fixos ou pen drives via BitLocker To Go) contra acesso físico não autorizado.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 64)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O Windows Defender Firewall filtra pacotes de tráfego de rede, não criptografando unidades de armazenamento.",
                "C" to "Incorreta. O Desfragmentador reorganiza blocos de arquivos em discos magnéticos (HDs) para otimizar a leitura.",
                "D" to "Incorreta. O Windows Sandbox cria um ambiente de área de trabalho temporário e isolado para testar programas suspeitos com segurança.",
                "E" to "Incorreta. O ReadyBoost permitia usar memória flash (pen drive) como cache auxiliar para melhorar o desempenho de computadores antigos com HDs lentos."
            )
        ),
        Questao(
            questionId = "info_q65",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Ao salvar um novo documento no sistema operacional Windows 10 ou 11, o sistema impõe restrições quanto ao uso de determinados caracteres reservados no nome do arquivo. Assinale a alternativa que apresenta um nome de arquivo VÁLIDO e aceito pelo Windows:",
            alternatives = listOf(
                Alternative("A", "Relatorio_Policial:2026.docx"),
                Alternative("B", "Inquerito_01/2026.pdf"),
                Alternative("C", "Depoimento_Testemunha(01)#Final.docx"),
                Alternative("D", "Caso_Sigiloso*.xlsx"),
                Alternative("E", "Escuta_Telefonica?.mp3")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. No Windows, existem 9 caracteres estritamente proibidos em nomes de arquivos e pastas: barra invertida (\\), barra normal (/), dois-pontos (:), asterisco (*), ponto de interrogação (?), aspas duplas (\"), sinal de menor (<), sinal de maior (>) e barra vertical/pipe (|). Símbolos como underline (_), parênteses (), jogo da velha (#), cifrão (\$) e porcentagem (%) são perfeitamente permitidos.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 65)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Contém dois-pontos (:), caractere reservado para identificar letras de unidades de disco (ex: C:).",
                "B" to "Incorreta. Contém a barra (/), caractere proibido por ser usado como separador de parâmetros e caminhos.",
                "D" to "Incorreta. Contém o asterisco (*), caractere curinga reservado pelo sistema para buscas.",
                "E" to "Incorreta. Contém o ponto de interrogação (?), que também é um caractere curinga reservado para pesquisas."
            )
        ),
        Questao(
            questionId = "info_q66",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "No terminal de comandos do sistema operacional Linux, o administrador (superusuário 'root') possui privilégios totais sobre o sistema, enquanto contas comuns possuem restrições de segurança. Quando um usuário comum precisa executar um único comando administrativo com privilégios temporários de superusuário (mediante autenticação), qual instrução deve preceder o comando e qual símbolo identifica visualmente o prompt do superusuário root, respectivamente?",
            alternatives = listOf(
                Alternative("A", "admin e @"),
                Alternative("B", "sudo e #"),
                Alternative("C", "chmod e \$"),
                Alternative("D", "root e %"),
                Alternative("E", "exec e &")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O comando 'sudo' (superuser do) permite que usuários autorizados executem comandos com privilégios de segurança de outro usuário (por padrão, o superusuário root). Além disso, no terminal Linux, o prompt de comando de um usuário comum termina com o símbolo cifrão (\$), enquanto o prompt do superusuário root é identificado pelo símbolo sustenido/cerquilha (#).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 66)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. 'admin' não é comando nativo de elevação de privilégio e '@' apenas separa o nome do usuário do nome da máquina no prompt (ex: usuario@servidor).",
                "C" to "Incorreta. 'chmod' altera permissões de arquivos, e o símbolo '\$' representa o prompt de um usuário comum sem privilégios administrativos.",
                "D" to "Incorreta. 'root' é o nome da conta do superusuário, não o comando de delegação temporária.",
                "E" to "Incorreta. 'exec' substitui o processo atual do shell e '&' serve para rodar um comando em segundo plano (background)."
            )
        ),
        Questao(
            questionId = "info_q67",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Um técnico de redes está diagnosticando a lentidão no acesso a um servidor externo a partir de uma máquina com Windows. Ele deseja não apenas testar se o servidor responde, mas mapear e exibir na tela todos os roteadores intermediários (saltos/hops) pelos quais os pacotes passam desde a sua máquina até o destino final, medindo o tempo de resposta de cada salto. Para isso, ele deve executar no Prompt de Comando a ferramenta:",
            alternatives = listOf(
                Alternative("A", "ping"),
                Alternative("B", "ipconfig /all"),
                Alternative("C", "tracert"),
                Alternative("D", "netstat"),
                Alternative("E", "nslookup")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O comando 'tracert' (Trace Route no Windows; 'traceroute' no Linux) rastreia a rota completa que um pacote IP percorre até o destino, listando o endereço IP e o tempo de latência de cada roteador intermediário no caminho.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 67)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O comando 'ping' testa apenas a conectividade fim-a-fim e o tempo de ida e volta com o destino final, sem listar os roteadores intermediários da rota.",
                "B" to "Incorreta. 'ipconfig /all' exibe as configurações locais das placas de rede da própria máquina (IP, MAC, DHCP, DNS).",
                "D" to "Incorreta. 'netstat' exibe as conexões de rede ativas (portas abertas e conexões TCP/UDP estabelecidas) no próprio computador.",
                "E" to "Incorreta. 'nslookup' é utilizado para consultar servidores DNS e descobrir o endereço IP correspondente a um domínio."
            )
        ),
        Questao(
            questionId = "info_q68",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "No endereçamento IPv4, existem faixas de endereços reservadas para funções especiais que não são roteáveis na Internet pública. O endereço IP '127.0.0.1' (frequentemente associado ao nome 'localhost') é reservado especificamente para:",
            alternatives = listOf(
                Alternative("A", "Representar o Gateway Padrão (roteador de borda) de qualquer rede doméstica."),
                Alternative("B", "Testes de retroalimentação (Loopback), permitindo que a máquina envie pacotes para si mesma a fim de validar o funcionamento da pilha TCP/IP local."),
                Alternative("C", "Enviar mensagens de Broadcast para todos os computadores do planeta simultaneamente."),
                Alternative("D", "Servir como endereço exclusivo dos servidores raiz de DNS da Internet."),
                Alternative("E", "Identificar computadores que estão com o cabo de rede desconectado.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A faixa 127.0.0.0/8 (sendo o 127.0.0.1 o endereço mais comum) é reservada para o endereço de Loopback (interface local virtual). Qualquer tráfego enviado para 127.0.0.1 retorna imediatamente para o próprio computador sem sair pela placa de rede física, sendo usado para testar a pilha de protocolos TCP/IP ou acessar serviços rodando na própria máquina.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 68)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Gateways domésticos geralmente utilizam endereços de faixas privadas, como 192.168.0.1 ou 10.0.0.1.",
                "C" to "Incorreta. O endereço de broadcast limitado local é o 255.255.255.255, e não existe broadcast global para toda a Internet.",
                "D" to "Incorreta. Servidores DNS públicos possuem IPs públicos roteáveis (como 8.8.8.8 ou 1.1.1.1).",
                "E" to "Incorreta. Quando uma máquina não encontra servidor DHCP na rede, o Windows atribui um endereço APIPA na faixa 169.254.x.x."
            )
        ),
        Questao(
            questionId = "info_q69",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "A segurança das redes sem fio (Wi-Fi / padrão IEEE 802.11) evoluiu significativamente ao longo dos anos para corrigir vulnerabilidades de interceptação. Entre os protocolos de segurança e criptografia para redes Wi-Fi listados abaixo, qual representa o padrão MAIS MODERNO e seguro atualmente, trazendo proteção reforçada contra ataques de dicionário offline (via protocolo SAE) e criptografia individualizada em redes abertas?",
            alternatives = listOf(
                Alternative("A", "WEP (Wired Equivalent Privacy)."),
                Alternative("B", "WPA (Wi-Fi Protected Access)."),
                Alternative("C", "WPA2."),
                Alternative("D", "WPA3."),
                Alternative("E", "WPS (Wi-Fi Protected Setup).")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa correta é a 'D'. O WPA3 é a geração mais recente de segurança certificada pela Wi-Fi Alliance (sucessor do WPA2). Ele substitui o antigo handshake PSK pelo protocolo SAE (Simultaneous Authentication of Equals), mitigando ataques de força bruta/dicionário offline, além de exigir Quadros de Gerenciamento Protegidos (PMF).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 69)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O WEP foi o primeiro protocolo de segurança Wi-Fi; hoje é considerado totalmente obsoleto e inseguro, podendo ser quebrado em poucos minutos.",
                "B" to "Incorreta. O WPA (primeira versão, baseado em TKIP) foi uma solução intermediária provisória lançada após as falhas do WEP e já está defasado.",
                "C" to "Incorreta. Embora o WPA2 (baseado em criptografia AES) ainda seja amplamente utilizado e seguro, ele antecede o WPA3 e é vulnerável a ataques específicos como o KRACK e captura de handshake para força bruta offline.",
                "E" to "Incorreta. O WPS não é um protocolo de criptografia, mas um recurso de configuração rápida (via botão ou PIN de 8 dígitos) que, inclusive, possui falhas graves conhecidas de segurança."
            )
        ),
        Questao(
            questionId = "info_q70",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Enquanto o Phishing tradicional consiste no disparo massivo e genérico de mensagens fraudulentas para milhares de usuários aleatórios, existem variações altamente personalizadas. Quando os criminosos realizam um levantamento prévio detalhado sobre um alvo específico (como o diretor financeiro de uma estatal ou um delegado titular) e enviam uma mensagem fraudulenta sob medida contendo dados reais do seu contexto profissional, o ataque passa a ser classificado tecnicamente como:",
            alternatives = listOf(
                Alternative("A", "Defacement."),
                Alternative("B", "Spear Phishing (ou Whaling, quando focado na alta cúpula executiva)."),
                Alternative("C", "Smishing Genérico."),
                Alternative("D", "Carding."),
                Alternative("E", "Spoofing de MAC.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O Spear Phishing ('pesca com arpão') é um ataque de phishing direcionado a um indivíduo, departamento ou organização específica, utilizando informações personalizadas coletadas previamente sobre a vítima para aumentar a credibilidade da armadilha. Quando esse alvo específico é um executivo de alto escalão (CEO, diretor, alta autoridade), recebe o nome específico de Whaling ('caça às baleias').",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 70)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Defacement é a alteração visual da página inicial de um site por invasores.",
                "C" to "Incorreta. Smishing refere-se ao meio de envio do golpe (via mensagens SMS), não definindo a natureza de alta personalização contra alvos de alto escalão.",
                "D" to "Incorreta. Carding é a prática criminosa de testar e utilizar dados de cartões de crédito clonados ou roubados em compras online.",
                "E" to "Incorreta. Spoofing de MAC é a alteração do endereço físico da placa de rede do computador."
            )
        ),
        Questao(
            questionId = "info_q71",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "A criptografia moderna divide-se em dois grandes paradigmas: Simétrica e Assimétrica. Assinale a alternativa que apresenta uma característica exclusiva da Criptografia Simétrica (como o algoritmo AES):",
            alternatives = listOf(
                Alternative("A", "Utiliza um par de chaves matematicamente vinculadas: uma chave pública divulgada abertamente e uma chave privada mantida em segredo."),
                Alternative("B", "Garante nativamente o princípio do Não-Repúdio (Irretratabilidade) em documentos públicos sem necessidade de terceiros."),
                Alternative("C", "Utiliza exatamente a mesma chave secreta tanto para cifrar (criptografar) quanto para decifrar (descriptografar) a informação, possuindo processamento muito mais rápido que a criptografia assimétrica."),
                Alternative("D", "É um processo unidirecional (irreversível), ou seja, uma vez criptografado o arquivo, é matematicamente impossível recuperar o texto original."),
                Alternative("E", "Dispensa qualquer cuidado no compartilhamento da chave, pois a chave de descriptografia pode ser publicada em redes sociais sem risco ao sigilo.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. Na criptografia simétrica (ou de chave secreta/única, exemplificada pelos algoritmos AES, DES, 3DES e RC4), a mesma chave que tranca a mensagem é usada para destrancá-la. Por exigir cálculos matemáticos menos pesados que a assimétrica, ela é extremamente rápida e ideal para criptografar grandes volumes de dados (como discos inteiros e tráfego de VPN).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 71)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O uso de chave pública e chave privada é a definição da criptografia Assimétrica (ex: RSA).",
                "B" to "Incorreta. Como remetente e destinatário possuem exatamente a mesma chave na criptografia simétrica, um pode alegar que foi o outro quem gerou a mensagem, não garantindo o não-repúdio direto como faz a assinatura digital assimétrica.",
                "D" to "Incorreta. O processo unidirecional e irreversível é a Função de Hash, e não a criptografia (que precisa ser reversível mediante o uso da chave).",
                "E" to "Incorreta. O maior desafio da criptografia simétrica é justamente o 'problema da distribuição de chaves': a chave única precisa ser compartilhada por um canal seguro em absoluto sigilo."
            )
        ),
        Questao(
            questionId = "info_q72",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Durante a apreensão de um arquivo digital em uma operação policial, o perito criminal submete o documento ao algoritmo matemático SHA-256 para gerar uma sequência alfanumérica única de tamanho fixo, que consta no laudo pericial como a 'impressão digital' daquele arquivo. Se um único caractere ou bit do documento original for modificado posteriormente, o valor gerado pelo SHA-256 mudará completamente. Essa técnica baseia-se no conceito de:",
            alternatives = listOf(
                Alternative("A", "Criptografia de Chave Pública."),
                Alternative("B", "Esteganografia."),
                Alternative("C", "Função de Hash Criptográfico (Resumo Criptográfico)."),
                Alternative("D", "Tunelamento SSH."),
                Alternative("E", "Certificado de Atributo.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. As Funções de Hash (como SHA-256, SHA-512 e o antigo MD5) são algoritmos matemáticos unidirecionais que transformam um conjunto de dados de qualquer tamanho em uma sequência de bits de tamanho fixo (resumo ou digest). Elas são fundamentais na computação forense para comprovar a Integridade da prova digital (cadeia de custódia), pois qualquer alteração mínima nos dados originais produz um hash totalmente diferente.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 72)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Criptografia de chave pública é reversível e serve para cifrar dados ou assinar chaves, não sendo o algoritmo gerador do resumo em si.",
                "B" to "Incorreta. Esteganografia é a técnica de ocultar a existência de uma mensagem secreta dentro de outro arquivo (como esconder um texto dentro dos pixels de uma imagem).",
                "D" to "Incorreta. Tunelamento SSH é um método de comunicação segura em rede.",
                "E" to "Incorreta. Certificado de Atributo é um documento digital que define privilégios e autorizações de um titular."
            )
        ),
        Questao(
            questionId = "info_q73",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Os softwares antivírus tradicionais identificam ameaças comparando os arquivos do computador com um banco de dados de 'assinaturas' (sequências conhecidas de código malicioso). Para tentar burlar essa detecção por assinatura, existe uma categoria avançada de vírus que utiliza um motor de mutação para alterar sua própria estrutura de código (criptografando seu corpo de maneira diferente) a cada nova infecção, embora sua função maliciosa permaneça a mesma. Trata-se do:",
            alternatives = listOf(
                Alternative("A", "Vírus de Boot."),
                Alternative("B", "Vírus de Macro."),
                Alternative("C", "Vírus Polimórfico."),
                Alternative("D", "Time Bomb (Bomba Relógio)."),
                Alternative("E", "Hoax.")
            ),
            correctLetter = "C",
            legalBasis = "A alternativa correta é a 'C'. O Vírus Polimórfico ('muitas formas') modifica sua aparência/assinatura binária a cada vez que infecta um novo arquivo, utilizando diferentes chaves ou rotinas de criptografia para dificultar que os antivírus baseados apenas em assinaturas estáticas o reconheçam.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 73)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. O Vírus de Boot caracteriza-se pelo local onde ataca (setor de inicialização do disco), e não pela mutação do seu código.",
                "B" to "Incorreta. O Vírus de Macro é escrito em linguagens de script de programas de escritório (como VBA no Word/Excel).",
                "D" to "Incorreta. Time Bomb define a condição de ativação baseada em data/hora, não o mecanismo de mutação de assinatura.",
                "E" to "Incorreta. Hoax é apenas uma notícia falsa ou boato corrente na rede, não sendo um código executável."
            )
        ),
        Questao(
            questionId = "info_q74",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Ao pressionar o botão de ligar (Power) de um computador, antes mesmo de o sistema operacional (Windows ou Linux) começar a ser carregado a partir do SSD, um firmware gravado em memória não volátil na placa-mãe assume o controle inicial. A primeira rotina executada por esse firmware — responsável por verificar se os componentes vitais de hardware (como memória RAM, processador e teclado) estão presentes e funcionando corretamente — é denominada:",
            alternatives = listOf(
                Alternative("A", "Swap."),
                Alternative("B", "POST (Power-On Self-Test)."),
                Alternative("C", "Spooling."),
                Alternative("D", "Overclocking."),
                Alternative("E", "Paginação.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O POST (Power-On Self-Test, ou Autoteste de Inicialização) é a rotina de diagnóstico executada pelo firmware da placa-mãe (BIOS ou UEFI) imediatamente após o computador ser ligado. Se o POST detectar uma falha crítica (como ausência de memória RAM), ele interrompe o boot e emite alertas sonoros (bipes) ou códigos visuais de erro.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 74)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Swap é a área de troca no disco usada pelo sistema operacional como memória virtual.",
                "C" to "Incorreta. Spooling é o gerenciamento de fila de tarefas em um buffer (muito comum na fila de documentos enviados para a impressora).",
                "D" to "Incorreta. Overclocking é a prática de forçar um componente (como a CPU) a operar em uma frequência (clock) superior à especificada pelo fabricante.",
                "E" to "Incorreta. Paginação é a técnica de gerência de memória usada pelo sistema operacional para dividir a memória virtual em blocos chamados páginas."
            )
        ),
        Questao(
            questionId = "info_q75",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Em um portal web mal programado de uma instituição, o formulário de login não valida nem filtra os caracteres digitados pelo usuário antes de enviá-los ao banco de dados. Aproveitando-se dessa falha, um invasor digita no campo de usuário a expressão `' OR '1'='1` e consegue acessar o sistema administrativo sem saber a senha, além de conseguir extrair a tabela inteira de CPFs cadastrados. Esse ataque clássico contra aplicações web é conhecido como:",
            alternatives = listOf(
                Alternative("A", "SQL Injection (Injeção de SQL)."),
                Alternative("B", "DDoS (Negação de Serviço Distribuída)."),
                Alternative("C", "Sniffing de Rede."),
                Alternative("D", "Defacement Simples."),
                Alternative("E", "Ransomware de Disco.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. O SQL Injection ocorre quando uma aplicação insere dados fornecidos pelo usuário diretamente em uma instrução de banco de dados (SQL) sem a devida sanitização ou parametrização. Ao injetar trechos como `' OR '1'='1`, o atacante altera a lógica da consulta SQL para que ela seja sempre verdadeira, burlando logins ou extraindo/apagando tabelas inteiras do banco.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 75)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. DDoS visa derrubar um servidor por sobrecarga de tráfego, e não manipular consultas lógicas ao banco de dados.",
                "C" to "Incorreta. Sniffing é a captura passiva de pacotes que trafegam na rede local.",
                "D" to "Incorreta. Defacement é apenas a pichação virtual da página HTML, não descrevendo a técnica de manipulação da linguagem de consulta do banco de dados.",
                "E" to "Incorreta. Ransomware é o malware que criptografa arquivos locais ou de rede para exigir pagamento de resgate."
            )
        ),
        Questao(
            questionId = "info_q76",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "A linguagem SQL (Structured Query Language), utilizada universalmente em Bancos de Dados Relacionais, é dividida em subconjuntos de acordo com a finalidade de seus comandos (DDL, DML, DCL, TCL). Assinale a alternativa que contém APENAS comandos pertencentes ao subconjunto DML (Data Manipulation Language - Linguagem de Manipulação de Dados), usados para consultar, inserir, alterar e apagar registros dentro das tabelas:",
            alternatives = listOf(
                Alternative("A", "CREATE, ALTER e DROP."),
                Alternative("B", "GRANT e REVOKE."),
                Alternative("C", "COMMIT, ROLLBACK e SAVEPOINT."),
                Alternative("D", "SELECT, INSERT, UPDATE e DELETE."),
                Alternative("E", "PRIMARY KEY, FOREIGN KEY e INDEX.")
            ),
            correctLetter = "D",
            legalBasis = "A alternativa correta é a 'D'. Os comandos DML (Linguagem de Manipulação de Dados) atuam diretamente sobre os registros (linhas/dados) armazenados nas tabelas: INSERT (insere novos registros), UPDATE (atualiza valores de registros existentes), DELETE (remove registros) e SELECT (consulta registros — Nota: algumas bancas classificam o SELECT isoladamente como DQL, mas em questões que o agrupam nas divisões clássicas ao lado de INSERT/UPDATE/DELETE, ele integra a DML).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 76)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. CREATE, ALTER e DROP pertencem à DDL (Data Definition Language), pois criam, alteram ou destroem a estrutura das tabelas em si, e não os registros.",
                "B" to "Incorreta. GRANT e REVOKE pertencem à DCL (Data Control Language), usados para conceder ou revogar permissões de acesso de usuários.",
                "C" to "Incorreta. COMMIT, ROLLBACK e SAVEPOINT pertencem à TCL/DTL (Transaction Control Language), usados para gerenciar transações.",
                "E" to "Incorreta. São restrições (constraints) e objetos estruturais definidos via DDL, não comandos de manipulação de registros."
            )
        ),
        Questao(
            questionId = "info_q77",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Na área de Inteligência de Negócios (Business Intelligence) e Análise de Dados para Segurança Pública, as instituições costumam manter um grande repositório centralizado que consolida dados históricos provenientes de diversas fontes operacionais ao longo de anos, estruturado especificamente para apoiar consultas analíticas complexas (OLAP) e a tomada de decisão estratégica, sem que esses dados sofram exclusões rotineiras. Segundo a definição clássica de Bill Inmon, esse repositório orientado por assunto, integrado, variante no tempo e não volátil é o:",
            alternatives = listOf(
                Alternative("A", "Sistema Transacional OLTP."),
                Alternative("B", "Data Warehouse."),
                Alternative("C", "Cookie de Sessão."),
                Alternative("D", "Memória Cache L1."),
                Alternative("E", "Servidor DHCP.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. O Data Warehouse (Armazém de Dados) é o banco de dados corporativo voltado para análise e suporte à decisão (processamento analítico OLAP). Suas quatro propriedades fundamentais cobradas em provas são: Orientado por assunto (focado em temas como 'criminalidade', 'viaturas'), Integrado (padroniza dados de sistemas diferentes), Variante no tempo (mantém histórico de longo prazo, de 5 a 10 anos ou mais) e Não volátil (os dados entram para leitura e análise, não sofrendo atualizações ou deleções transacionais do dia a dia).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 77)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. Sistemas OLTP (Online Transaction Processing) são os bancos operacionais do dia a dia (ex: sistema que registra um BO na hora), sendo altamente voláteis e focados em operações rápidas de inserção e edição.",
                "C" to "Incorreta. Cookie é apenas um pequeno arquivo de texto salvo no navegador web.",
                "D" to "Incorreta. Cache L1 é memória de hardware interna do processador.",
                "E" to "Incorreta. Servidor DHCP distribui endereços IP automaticamente na rede local."
            )
        ),
        Questao(
            questionId = "info_q78",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "No vocabulário de Segurança Cibernética, ocorre situações críticas em que criminosos ou grupos de espionagem descobrem uma falha grave em um sistema operacional ou navegador e passam a explorá-la ativamente antes mesmo que o fabricante do software tome conhecimento da existência desse defeito — ou seja, o desenvolvedor teve 'zero dias' de prazo para criar e disponibilizar uma atualização de correção (patch). Esse tipo de ameaça é mundialmente conhecido como:",
            alternatives = listOf(
                Alternative("A", "Ataque de Dia Zero (Zero-Day Exploit / Vulnerability)."),
                Alternative("B", "Falso Positivo de Antivírus."),
                Alternative("C", "Engenharia Reversa Legal."),
                Alternative("D", "Teste de Intrusão Autorizado (Pentest)."),
                Alternative("E", "Restauração de Ponto de Sistema.")
            ),
            correctLetter = "A",
            legalBasis = "A alternativa correta é a 'A'. Uma vulnerabilidade ou ataque Zero-Day (Dia Zero) refere-se a uma falha de segurança de software recém-descoberta que ainda não é conhecida pelo fabricante ou para a qual ainda não existe correção (patch) oficial disponível. São ataques altamente perigosos porque as defesas baseadas em assinaturas conhecidas ainda não possuem vacina contra eles.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 78)",
            wrongAlternativesReasons = mapOf(
                "B" to "Incorreta. Falso positivo ocorre quando o antivírus classifica erroneamente um arquivo legítimo e inofensivo como sendo um vírus.",
                "C" to "Incorreta. Engenharia reversa é o processo de desmontar um software ou equipamento para entender seu funcionamento interno.",
                "D" to "Incorreta. Pentest é um teste de invasão contratado e autorizado pela própria empresa para encontrar falhas preventivamente e corrigi-las.",
                "E" to "Incorreta. Restauração do Sistema é uma ferramenta do Windows para reverter configurações do sistema operacional a um estado anterior."
            )
        ),
        Questao(
            questionId = "info_q79",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Golpistas frequentemente utilizam a técnica de 'E-mail Spoofing' para falsificar o cabeçalho de uma mensagem eletrônica, fazendo parecer ao destinatário que o e-mail foi enviado por um domínio oficial do governo (ex: `@policia.pe.gov.br`), quando na verdade partiu de um servidor clandestino. Para combater essa fraude, os administradores de rede configuram registros de segurança no servidor DNS do domínio oficial, permitindo que os servidores de destino verifiquem quais IPs têm permissão para enviar e-mails em nome daquele órgão e validem assinaturas criptográficas da mensagem. Assinale a alternativa que apresenta os três protocolos/padrões mundialmente utilizados em conjunto para autenticar e-mails e evitar o Spoofing:",
            alternatives = listOf(
                Alternative("A", "POP3, IMAP e SMTP."),
                Alternative("B", "SPF, DKIM e DMARC."),
                Alternative("C", "HTML, CSS e JavaScript."),
                Alternative("D", "FAT32, NTFS e exFAT."),
                Alternative("E", "VGA, HDMI e DisplayPort.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A tríade de proteção e autenticação de e-mail contra falsificação de remetente (Spoofing) e Phishing é composta por: SPF (Sender Policy Framework — lista no DNS quais endereços IP estão autorizados a enviar e-mails por aquele domínio), DKIM (DomainKeys Identified Mail — adiciona uma assinatura criptográfica ao cabeçalho do e-mail) e DMARC (Domain-based Message Authentication, Reporting, and Conformance — define a política do que o servidor destinatário deve fazer caso o e-mail falhe nas verificações SPF e DKIM, como rejeitar ou mandar para o Spam).",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 79)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. POP3, IMAP e SMTP são os protocolos básicos de transporte e recebimento de e-mails, sendo justamente o protocolo SMTP puro vulnerável ao spoofing se não for acompanhado de SPF, DKIM e DMARC.",
                "C" to "Incorreta. HTML, CSS e JavaScript são tecnologias de estruturação, estilo e programação de páginas Web.",
                "D" to "Incorreta. FAT32, NTFS e exFAT são sistemas de arquivos para formatação de discos e pen drives.",
                "E" to "Incorreta. VGA, HDMI e DisplayPort são padrões de cabos e conectores de vídeo."
            )
        ),
        Questao(
            questionId = "info_q80",
            phaseId = "info_fase_4",
            disciplineId = "informatica",
            statement = "Nas investigações policiais envolvendo crimes na Internet, é fundamental distinguir corretamente as camadas da rede (Surface Web, Deep Web e Dark Web). A respeito da diferença conceitual e técnica entre a Deep Web (Web Profunda) e a Dark Web (Web Obscura), assinale a alternativa CORRETA:",
            alternatives = listOf(
                Alternative("A", "A Deep Web é totalmente ilegal e só pode ser acessada pelo navegador Tor, enquanto a Dark Web compreende os sites indexados pelo Google."),
                Alternative("B", "A Deep Web compreende todo conteúdo legítimo ou privado que simplesmente não é indexado pelos motores de busca tradicionais (como caixas de entrada de e-mail, extratos bancários, sistemas internos de tribunais e bancos de dados acadêmicos), enquanto a Dark Web é uma pequena fração dentro da Deep Web composta por redes sobrepostas criptografadas que exigem softwares e protocolos específicos para acesso anônimo (como a rede Tor e domínios .onion)."),
                Alternative("C", "Qualquer site que utilize o protocolo seguro HTTPS faz parte exclusivamente da Dark Web."),
                Alternative("D", "A Surface Web (Web de Superfície) representa cerca de 99% de todos os dados existentes na Internet mundial, restando apenas 1% para a Deep Web."),
                Alternative("E", "Para acessar o webmail corporativo ou o Internet Banking de um banco comercial, o usuário é obrigado a desativar o protocolo TCP/IP e entrar na Dark Web.")
            ),
            correctLetter = "B",
            legalBasis = "A alternativa correta é a 'B'. A Deep Web (Web Profunda ou Invisível) refere-se a qualquer página ou banco de dados online que não está indexado por mecanismos de busca convencionais (Google, Bing) por exigir login/senha, pagamento ou bloqueio de indexação — o que inclui a imensa maioria dos dados da internet, como Intranets policiais, processos em segredo de justiça, webmails e contas bancárias. Já a Dark Web é uma pequena subcamada intencionalmente oculta que utiliza redes de anonimato (como Tor, I2P ou Freenet), onde servidores e usuários têm seus IPs mascarados, sendo frequentemente explorada para mercados ilícitos, mas também usada por jornalistas e ativistas.",
            legalArticleOrPrecedent = "Conceito e Jurisprudência Técnica em Informática - Cebraspe (Questão 80)",
            wrongAlternativesReasons = mapOf(
                "A" to "Incorreta. A Deep Web é majoritariamente composta por sistemas perfeitamente legais do nosso cotidiano (bancos, e-mails, sistemas governamentais) e é acessada por navegadores comuns.",
                "C" to "Incorreta. O protocolo HTTPS é o padrão de segurança de quase toda a Surface Web e Deep Web atual, não transformando um site comum em parte da Dark Web.",
                "D" to "Incorreta. A proporção é exatamente o inverso: a Surface Web (sites públicos indexados pelo Google) representa apenas uma pequena ponta do iceberg (estimada entre 4% e 10%), enquanto a Deep Web concentra mais de 90% dos dados da rede.",
                "E" to "Incorreta. Webmails e bancos operam sobre a pilha TCP/IP normal e são acessados por navegadores padrão (Chrome, Edge, Firefox), fazendo parte da Deep Web apenas por estarem protegidos por autenticação de login e senha."
            )
        )
    )
}
