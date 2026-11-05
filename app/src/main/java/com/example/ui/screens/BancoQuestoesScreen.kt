package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.QuestionEntity
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldDark
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalDarkBg
import com.example.ui.theme.TacticalSurface
import com.example.ui.theme.TacticalSurfaceVariant
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

enum class QuestionStatusFilter(val label: String) {
    TODAS("Todas"),
    NAO_RESOLVIDAS("Não Resolvidas"),
    ACERTOS("Acertos"),
    ERROS("Erros (Caderno)")
}

/**
 * Tela da Pasta Geral de Questões:
 * Permite filtrar o assunto estudado no dia por disciplina, tópico/fase do edital,
 * palavra-chave ou artigo de lei, e iniciar um estudo abrangente ou simulado focado daquele tema.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BancoQuestoesScreen(
    allQuestions: List<QuestionEntity>,
    disciplines: List<DisciplineEntity>,
    allPhases: List<PhaseEntity>,
    initialDisciplineId: String? = null,
    initialPhaseId: String? = null,
    isDarkMode: Boolean = true,
    onStartTopicStudy: (topicTitle: String, questions: List<QuestionEntity>) -> Unit,
    onToggleBookmarkError: (QuestionEntity) -> Unit = {},
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackClick()
    }

    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedDisciplineId by rememberSaveable { mutableStateOf(initialDisciplineId) }
    var selectedPhaseId by rememberSaveable { mutableStateOf(initialPhaseId) }
    var statusFilter by rememberSaveable { mutableStateOf(QuestionStatusFilter.TODAS) }

    // Map para controlar expansão individual de detalhes das questões
    val expandedQuestionIds = remember { mutableStateMapOf<String, Boolean>() }

    // Tópicos/Fases disponíveis para a matéria selecionada (ou todas)
    val availablePhases = remember(selectedDisciplineId, allPhases) {
        if (selectedDisciplineId.isNullOrBlank()) {
            allPhases
        } else {
            allPhases.filter { it.disciplineId == selectedDisciplineId }
        }
    }

    // Mapa de faseId -> PhaseEntity para exibição de título amigável do assunto
    val phasesMap = remember(allPhases) {
        allPhases.associateBy { it.id }
    }

    // Mapa de disciplineId -> DisciplineEntity para exibição de ícones e cores
    val disciplinesMap = remember(disciplines) {
        disciplines.associateBy { it.disciplineId }
    }

    // Filtragem otimizada das questões
    val filteredQuestions = remember(
        allQuestions,
        selectedDisciplineId,
        selectedPhaseId,
        searchQuery,
        statusFilter
    ) {
        allQuestions.filter { q ->
            // Filtro por Matéria
            val matchesDiscipline = selectedDisciplineId.isNullOrBlank() || q.disciplineId == selectedDisciplineId

            // Filtro por Assunto / Tópico / Fase
            val matchesPhase = selectedPhaseId.isNullOrBlank() || q.phaseId == selectedPhaseId

            // Filtro por Status
            val matchesStatus = when (statusFilter) {
                QuestionStatusFilter.TODAS -> true
                QuestionStatusFilter.NAO_RESOLVIDAS -> q.timesAnsweredCorrectly == 0 && q.timesAnsweredWrongly == 0
                QuestionStatusFilter.ACERTOS -> q.timesAnsweredCorrectly > 0
                QuestionStatusFilter.ERROS -> q.isInErrorNotebook || q.timesAnsweredWrongly > 0
            }

            // Filtro por Busca Textual (enunciado, artigo ou fundamentação jurídica)
            val matchesSearch = if (searchQuery.isBlank()) {
                true
            } else {
                val queryClean = searchQuery.trim().lowercase()
                q.statement.lowercase().contains(queryClean) ||
                    q.legalArticleOrPrecedent.lowercase().contains(queryClean) ||
                    q.legalBasis.lowercase().contains(queryClean)
            }

            matchesDiscipline && matchesPhase && matchesStatus && matchesSearch
        }
    }

    // Título do assunto ativo para o estudo do dia
    val activeTopicTitle = remember(selectedDisciplineId, selectedPhaseId, disciplinesMap, phasesMap) {
        val selectedPhase = selectedPhaseId?.let { phasesMap[it] }
        val selectedDisc = selectedDisciplineId?.let { disciplinesMap[it] }

        when {
            selectedPhase != null -> selectedPhase.title.replace(Regex("Fase \\d+:?\\s*"), "")
            selectedDisc != null -> selectedDisc.title
            searchQuery.isNotBlank() -> "Busca: \"$searchQuery\""
            else -> "Estudo Geral do Edital"
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("banco_questoes_screen"),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Pasta de Todas as Questões",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        )
                        Text(
                            text = "Estudo Abrangente por Assunto • ${allQuestions.size} Questões",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PoliceGold
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("banco_questoes_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                actions = {
                    // Botão de Limpar Filtros se houver algum filtro ativo
                    val hasActiveFilters = !selectedDisciplineId.isNullOrBlank() ||
                        !selectedPhaseId.isNullOrBlank() ||
                        searchQuery.isNotBlank() ||
                        statusFilter != QuestionStatusFilter.TODAS

                    if (hasActiveFilters) {
                        OutlinedButton(
                            onClick = {
                                selectedDisciplineId = null
                                selectedPhaseId = null
                                searchQuery = ""
                                statusFilter = QuestionStatusFilter.TODAS
                            },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Limpar", fontSize = 12.sp)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Hero Card: Estudo Abrangente do Assunto Estudado no Dia
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_topic_study_card"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = TacticalSurface
                    ),
                    border = BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(PoliceGold.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.FolderSpecial,
                                    contentDescription = null,
                                    tint = PoliceGold,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "ASSUNTO ESTUDADO HOJE",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = PoliceGold,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 1.sp
                                    )
                                )
                                Text(
                                    text = activeTopicTitle,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    ),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Filtre as questões do tema que você acabou de estudar na teoria para consolidar o conhecimento e fixar pegadinhas de prova.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = TextSecondary,
                                lineHeight = 18.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = TacticalSurfaceVariant
                            ) {
                                Text(
                                    text = "${filteredQuestions.size} Questões Prontas",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = PoliceGold,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            Button(
                                onClick = {
                                    if (filteredQuestions.isNotEmpty()) {
                                        onStartTopicStudy(activeTopicTitle, filteredQuestions)
                                    }
                                },
                                enabled = filteredQuestions.isNotEmpty(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = PoliceGoldDark,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.testTag("btn_iniciar_estudo_assunto")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Iniciar Treino do Tema",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // 2. Barra de Pesquisa Rápida por Palavra, Artigo ou Jurisprudência
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_questions_input"),
                    placeholder = {
                        Text(
                            text = "Pesquisar por assunto, artigo (ex: Art. 17 CPP), súmula...",
                            style = MaterialTheme.typography.bodyMedium.copy(color = TextMuted)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Buscar",
                            tint = PoliceGold
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Limpar busca",
                                    tint = TextSecondary
                                )
                            }
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PoliceGold,
                        unfocusedBorderColor = TacticalBorder,
                        focusedContainerColor = TacticalSurface,
                        unfocusedContainerColor = TacticalSurface
                    ),
                    singleLine = true
                )
            }

            // 3. Carrossel de Matérias (Disciplinas)
            item {
                Column {
                    Text(
                        text = "1. Filtrar por Disciplina:",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        ),
                        modifier = Modifier.padding(bottom = 6.dp)
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        item {
                            FilterChip(
                                selected = selectedDisciplineId == null,
                                onClick = {
                                    selectedDisciplineId = null
                                    selectedPhaseId = null
                                },
                                label = { Text("Todas as Matérias") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PoliceBlue,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        items(disciplines) { discipline ->
                            val isSelected = selectedDisciplineId == discipline.disciplineId
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    if (isSelected) {
                                        selectedDisciplineId = null
                                        selectedPhaseId = null
                                    } else {
                                        selectedDisciplineId = discipline.disciplineId
                                        selectedPhaseId = null
                                    }
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = getIconForDiscipline(discipline.disciplineId),
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                label = { Text(discipline.shortName.ifBlank { discipline.title }) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PoliceGold,
                                    selectedLabelColor = Color.Black
                                )
                            )
                        }
                    }
                }
            }

            // 4. Seletor de Assunto Específico / Tópico do Edital
            if (availablePhases.isNotEmpty()) {
                item {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "2. Assuntos e Fases do Edital:",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                            )
                            if (selectedPhaseId != null) {
                                Text(
                                    text = "Limpar Assunto",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = PoliceGold,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.clickable { selectedPhaseId = null }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            item {
                                FilterChip(
                                    selected = selectedPhaseId == null,
                                    onClick = { selectedPhaseId = null },
                                    label = { Text("Todos os Assuntos") }
                                )
                            }

                            items(availablePhases) { phase ->
                                val isSelected = selectedPhaseId == phase.id
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        selectedPhaseId = if (isSelected) null else phase.id
                                    },
                                    label = {
                                        Text(
                                            text = phase.title.replace(Regex("Fase \\d+:?\\s*"), ""),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PoliceSuccess,
                                        selectedLabelColor = Color.Black
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // 5. Filtro por Status da Questão
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuestionStatusFilter.entries.forEach { filter ->
                        val isSelected = statusFilter == filter
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) PoliceGold.copy(alpha = 0.2f) else TacticalSurfaceVariant.copy(alpha = 0.5f),
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) PoliceGold else TacticalBorder
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { statusFilter = filter }
                        ) {
                            Text(
                                text = filter.label,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) PoliceGold else TextSecondary,
                                    fontSize = 11.sp
                                ),
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // 6. Cabeçalho da Lista de Questões com Contagem
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${filteredQuestions.size} Questões Encontradas",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    )

                    Text(
                        text = "Toque no card para abrir o gabarito",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextMuted,
                            fontSize = 11.sp
                        )
                    )
                }
            }

            // 7. Lista de Questões Filtradas
            if (filteredQuestions.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = TacticalSurface),
                        border = BorderStroke(1.dp, TacticalBorder)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.FilterAlt,
                                contentDescription = null,
                                tint = TextMuted,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Nenhuma questão encontrada com esses filtros",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Tente selecionar outra disciplina, outro assunto ou limpar a barra de pesquisa.",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = TextSecondary
                                )
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedButton(
                                onClick = {
                                    selectedDisciplineId = null
                                    selectedPhaseId = null
                                    searchQuery = ""
                                    statusFilter = QuestionStatusFilter.TODAS
                                }
                            ) {
                                Text("Limpar Todos os Filtros")
                            }
                        }
                    }
                }
            } else {
                items(
                    items = filteredQuestions,
                    key = { it.questionId }
                ) { question ->
                    val isExpanded = expandedQuestionIds[question.questionId] == true
                    val discipline = disciplinesMap[question.disciplineId]
                    val phase = phasesMap[question.phaseId]

                    QuestionFolderItemCard(
                        question = question,
                        disciplineTitle = discipline?.shortName ?: discipline?.title ?: "Matéria Policial",
                        phaseTitle = phase?.title?.replace(Regex("Fase \\d+:?\\s*"), "") ?: "Assunto do Edital",
                        isExpanded = isExpanded,
                        onToggleExpand = {
                            expandedQuestionIds[question.questionId] = !isExpanded
                        },
                        onStartSingleQuestion = {
                            onStartTopicStudy(
                                phase?.title ?: "Estudo da Questão",
                                listOf(question)
                            )
                        },
                        onToggleBookmark = {
                            onToggleBookmarkError(question)
                        }
                    )
                }
            }
        }
    }
}

/**
 * Card individual de questão dentro da pasta de questões.
 * Permite leitura minuciosa com enunciado, alternativas, gabarito e fundamentação jurídica completa.
 */
@Composable
fun QuestionFolderItemCard(
    question: QuestionEntity,
    disciplineTitle: String,
    phaseTitle: String,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    onStartSingleQuestion: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("question_folder_item_${question.questionId}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = TacticalSurface
        ),
        border = BorderStroke(
            1.dp,
            if (question.isInErrorNotebook) PoliceError.copy(alpha = 0.5f) else TacticalBorder
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            // Linha de Tags: Disciplina + Assunto + Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = PoliceGold.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = disciplineTitle,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PoliceGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = TacticalSurfaceVariant
                    ) {
                        Text(
                            text = phaseTitle,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = TextSecondary,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                if (question.isInErrorNotebook) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = PoliceError.copy(alpha = 0.2f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Bookmark,
                                contentDescription = "No Caderno de Erros",
                                tint = PoliceError,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Caderno de Erros",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = PoliceError,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
                } else if (question.timesAnsweredCorrectly > 0) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Já acertou",
                        tint = PoliceSuccess,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Enunciado da Questão
            Text(
                text = question.statement,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = TextPrimary,
                    lineHeight = 20.sp
                )
            )

            // Referência de Artigo ou Jurisprudência (se houver)
            if (question.legalArticleOrPrecedent.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = PoliceBlue.copy(alpha = 0.15f),
                    border = BorderStroke(0.5.dp, PoliceBlue.copy(alpha = 0.3f))
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Gavel,
                            contentDescription = null,
                            tint = PoliceBlue,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = question.legalArticleOrPrecedent,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Botão para expandir/recolher alternativas e fundamentação jurídica
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleExpand() },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isExpanded) "Ocultar Gabarito e Fundamentação" else "Ver Gabarito Comentado e Artigo",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PoliceGold,
                        fontWeight = FontWeight.Bold
                    )
                )

                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = PoliceGold,
                    modifier = Modifier.size(18.dp)
                )
            }

            // Seção Expandida com Alternativas, Gabarito e Pegadinhas
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier.padding(top = 10.dp)
                ) {
                    HorizontalDivider(
                        color = TacticalBorder,
                        thickness = 0.5.dp,
                        modifier = Modifier.padding(bottom = 10.dp)
                    )

                    Text(
                        text = "Alternativas de Resposta:",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        ),
                        modifier = Modifier.padding(bottom = 6.dp)
                    )

                    question.alternatives.forEach { alt ->
                        val isCorrect = alt.letter.equals(question.correctLetter, ignoreCase = true)
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isCorrect) PoliceSuccess.copy(alpha = 0.15f) else TacticalSurfaceVariant.copy(alpha = 0.4f),
                            border = BorderStroke(
                                1.dp,
                                if (isCorrect) PoliceSuccess else TacticalBorder.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isCorrect) PoliceSuccess else TacticalBorder,
                                    modifier = Modifier.size(20.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = alt.letter,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                color = if (isCorrect) Color.Black else TextPrimary,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 11.sp
                                            )
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    text = alt.text,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = if (isCorrect) TextPrimary else TextSecondary,
                                        fontWeight = if (isCorrect) FontWeight.SemiBold else FontWeight.Normal,
                                        lineHeight = 18.sp
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Fundamentação Jurídica Oficial
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = TacticalSurfaceVariant.copy(alpha = 0.7f),
                        border = BorderStroke(0.5.dp, TacticalBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Gavel,
                                    contentDescription = null,
                                    tint = PoliceGold,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Fundamentação Jurídica e Gabarito Oficial:",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = PoliceGold,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = question.legalBasis,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = TextSecondary,
                                    lineHeight = 18.sp
                                )
                            )
                        }
                    }

                    // Ações da Questão
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = onToggleBookmark,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(
                                imageVector = if (question.isInErrorNotebook) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = if (question.isInErrorNotebook) PoliceError else PoliceGold
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (question.isInErrorNotebook) "No Caderno" else "Salvar Erro",
                                fontSize = 12.sp
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = onStartSingleQuestion,
                            colors = ButtonDefaults.buttonColors(containerColor = PoliceBlue),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Resolver Questão", fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

private fun getIconForDiscipline(disciplineId: String): ImageVector {
    return when (disciplineId) {
        "lingua_portuguesa" -> Icons.Default.AutoStories
        "direito_penal" -> Icons.Default.Gavel
        "direito_processual_penal" -> Icons.Default.Shield
        "direito_constitucional" -> Icons.Default.AccountBalance
        "direito_administrativo" -> Icons.Default.Gavel
        "legislacao_extravagante" -> Icons.AutoMirrored.Filled.MenuBook
        "informatica" -> Icons.Default.Computer
        "raciocinio_logico" -> Icons.Default.Psychology
        "estatistica" -> Icons.Default.Analytics
        "contabilidade" -> Icons.AutoMirrored.Filled.ReceiptLong
        "atualidades" -> Icons.Default.Public
        else -> Icons.Default.FolderSpecial
    }
}
