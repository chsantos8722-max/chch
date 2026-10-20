package com.example.ui.pdf

data class VadeMecumSection(
    val title: String,
    val subtitle: String,
    val page: Int,
    val category: String,
    val iconName: String = "law"
)

object VadeMecumIndex {
    val sections: List<VadeMecumSection> = listOf(
        VadeMecumSection(
            title = "Apresentação & Editorial",
            subtitle = "Coordenação de Edições Técnicas do Senado Federal",
            page = 6,
            category = "Geral",
            iconName = "info"
        ),
        VadeMecumSection(
            title = "Constituição Federal de 1988",
            subtitle = "Constituição da República Federativa do Brasil",
            page = 11,
            category = "Constitucional",
            iconName = "constitution"
        ),
        VadeMecumSection(
            title = "ADCT",
            subtitle = "Atos das Disposições Constitucionais Transitórias",
            page = 77,
            category = "Constitucional",
            iconName = "constitution"
        ),
        VadeMecumSection(
            title = "Código Civil",
            subtitle = "Lei nº 10.406/2002 - Direitos e Obrigações Civis",
            page = 111,
            category = "Civil",
            iconName = "civil"
        ),
        VadeMecumSection(
            title = "Código de Processo Civil",
            subtitle = "Lei nº 13.105/2015 - Procedimentos Processuais Civis",
            page = 220,
            category = "Civil",
            iconName = "process"
        ),
        VadeMecumSection(
            title = "Lei de Introdução ao Código Penal",
            subtitle = "Decreto-Lei nº 3.914/1941 - Regras de Aplicação Penal",
            page = 319,
            category = "Penal",
            iconName = "penal"
        ),
        VadeMecumSection(
            title = "Código Penal",
            subtitle = "Decreto-Lei nº 2.848/1940 - Parte Geral e Especial",
            page = 321,
            category = "Penal",
            iconName = "penal"
        ),
        VadeMecumSection(
            title = "Lei das Contravenções Penais",
            subtitle = "Decreto-Lei nº 3.688/1941 - Infrações de Menor Potencial",
            page = 361,
            category = "Penal",
            iconName = "penal"
        ),
        VadeMecumSection(
            title = "Lei de Introdução ao CPP",
            subtitle = "Decreto-Lei nº 3.931/1941 - Aplicação Processual Penal",
            page = 368,
            category = "Processo Penal",
            iconName = "process_penal"
        ),
        VadeMecumSection(
            title = "Código de Processo Penal",
            subtitle = "Decreto-Lei nº 3.689/1941 - Inquérito, Ação e Provas",
            page = 372,
            category = "Processo Penal",
            iconName = "process_penal"
        ),
        VadeMecumSection(
            title = "Código Tributário Nacional",
            subtitle = "Lei nº 5.172/1966 - Sistema Tributário Nacional",
            page = 431,
            category = "Tributário",
            iconName = "tax"
        ),
        VadeMecumSection(
            title = "Código de Defesa do Consumidor",
            subtitle = "Lei nº 8.078/1990 - Relações de Consumo e Crimes",
            page = 451,
            category = "Consumidor",
            iconName = "consumer"
        ),
        VadeMecumSection(
            title = "Código Eleitoral",
            subtitle = "Lei nº 4.737/1965 - Crimes Eleitorais e Organização",
            page = 467,
            category = "Eleitoral",
            iconName = "electoral"
        ),
        VadeMecumSection(
            title = "Código Florestal",
            subtitle = "Lei nº 12.651/2012 - Proteção da Vegetação Nativa",
            page = 505,
            category = "Ambiental",
            iconName = "environmental"
        ),
        VadeMecumSection(
            title = "CLT - Consolidação das Leis do Trabalho",
            subtitle = "Decreto-Lei nº 5.452/1943 - Direitos Trabalhistas",
            page = 527,
            category = "Trabalhista",
            iconName = "labor"
        ),
        VadeMecumSection(
            title = "Estatuto da Cidade",
            subtitle = "Lei nº 10.257/2001 - Política Urbana e Diretrizes",
            page = 612,
            category = "Estatutos",
            iconName = "statute"
        ),
        VadeMecumSection(
            title = "ECA - Estatuto da Criança e do Adolescente",
            subtitle = "Lei nº 8.069/1990 - Proteção Integral e Atos Infracionais",
            page = 620,
            category = "Estatutos",
            iconName = "statute"
        ),
        VadeMecumSection(
            title = "Estatuto da Igualdade Racial",
            subtitle = "Lei nº 12.288/2010 - Combate ao Racismo e Direitos",
            page = 654,
            category = "Estatutos",
            iconName = "statute"
        ),
        VadeMecumSection(
            title = "Estatuto da Juventude",
            subtitle = "Lei nº 12.852/2013 - Direitos e Políticas para Jovens",
            page = 660,
            category = "Estatutos",
            iconName = "statute"
        ),
        VadeMecumSection(
            title = "Estatuto da Pessoa com Deficiência",
            subtitle = "Lei nº 13.146/2015 - Inclusão e Acessibilidade",
            page = 666,
            category = "Estatutos",
            iconName = "statute"
        ),
        VadeMecumSection(
            title = "Estatuto da Pessoa Idosa",
            subtitle = "Lei nº 10.741/2003 - Proteção e Crimes contra Idosos",
            page = 679,
            category = "Estatutos",
            iconName = "statute"
        ),
        VadeMecumSection(
            title = "Lei Antidrogas",
            subtitle = "Lei nº 11.343/2006 - Tráfico, Prevenção e Procedimentos",
            page = 690,
            category = "Extravagante",
            iconName = "penal"
        ),
        VadeMecumSection(
            title = "LDB - Diretrizes e Bases da Educação",
            subtitle = "Lei nº 9.394/1996 - Estrutura da Educação Nacional",
            page = 702,
            category = "Administrativo",
            iconName = "education"
        ),
        VadeMecumSection(
            title = "Nova Lei de Licitações e Contratos",
            subtitle = "Lei nº 14.133/2021 - Administração Pública e Contratos",
            page = 719,
            category = "Administrativo",
            iconName = "admin"
        ),
        VadeMecumSection(
            title = "Lei de Responsabilidade Fiscal",
            subtitle = "Lei Complementar nº 101/2000 - Gestão Financeira Pública",
            page = 760,
            category = "Administrativo",
            iconName = "admin"
        ),
        VadeMecumSection(
            title = "Lei do Emprego Doméstico",
            subtitle = "Lei Complementar nº 150/2015 - Regime dos Domésticos",
            page = 775,
            category = "Trabalhista",
            iconName = "labor"
        ),
        VadeMecumSection(
            title = "Lei nº 8.112/1990 - Regime dos Servidores",
            subtitle = "Estatuto dos Servidores Públicos Civis da União",
            page = 780,
            category = "Administrativo",
            iconName = "admin"
        ),
        VadeMecumSection(
            title = "Lei Maria da Penha",
            subtitle = "Lei nº 11.340/2006 - Violência Doméstica e Familiar",
            page = 802,
            category = "Extravagante",
            iconName = "penal"
        )
    )

    val categories: List<String> = listOf(
        "Todas",
        "Penal",
        "Processo Penal",
        "Constitucional",
        "Extravagante",
        "Administrativo",
        "Estatutos",
        "Civil",
        "Trabalhista"
    )

    fun filter(query: String, selectedCategory: String = "Todas"): List<VadeMecumSection> {
        return sections.filter { section ->
            val matchesCategory = if (selectedCategory == "Todas") true else section.category.equals(selectedCategory, ignoreCase = true)
            val matchesQuery = query.isBlank() ||
                section.title.contains(query, ignoreCase = true) ||
                section.subtitle.contains(query, ignoreCase = true) ||
                section.category.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
    }
}
