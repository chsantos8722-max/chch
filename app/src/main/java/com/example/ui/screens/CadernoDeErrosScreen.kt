package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entity.CadernoDeErros
import com.example.data.db.entity.DisciplineEntity
import com.example.ui.theme.LightBg
import com.example.ui.theme.LightBorder
import com.example.ui.theme.LightSurface
import com.example.ui.theme.LightSurfaceVariant
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceBlueLight
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalDarkBg
import com.example.ui.theme.TacticalSurface
import com.example.ui.theme.TacticalSurfaceVariant
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadernoDeErrosScreen(
    mistakes: List<CadernoDeErros>,
    disciplines: List<DisciplineEntity>,
    isDarkMode: Boolean,
    onDeleteMistake: (CadernoDeErros) -> Unit,
    onClearAll: () -> Unit,
    onStartFlashcards: () -> Unit,
    onBackToHome: () -> Unit,
    onToggleResolveMistake: (CadernoDeErros) -> Unit = {},
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackToHome()
    }

    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedDisciplineFilter by rememberSaveable { mutableStateOf("TODAS") }
    var selectedStatusFilter by rememberSaveable { mutableStateOf("TODOS") } // "TODOS", "PENDENTES", "RESOLVIDOS"

    // Item to delete confirmation dialog
    var itemToDelete by remember { mutableStateOf<CadernoDeErros?>(null) }
    // Clear all confirmation dialog
    var showClearAllDialog by remember { mutableStateOf(false) }

    // Item selected for full modal review dialog
    var selectedItemForDetailModal by remember { mutableStateOf<CadernoDeErros?>(null) }

    // Discipline names lookup map
    val disciplineNamesMap = remember(disciplines) {
        disciplines.associate { it.disciplineId to it.title }
    }

    // Filtered mistakes list
    val filteredMistakes by remember(mistakes, searchQuery, selectedDisciplineFilter, selectedStatusFilter) {
        derivedStateOf {
            mistakes.filter { item ->
                val matchesSearch = if (searchQuery.isBlank()) {
                    true
                } else {
                    val query = searchQuery.trim().lowercase(Locale.ROOT)
                    item.statement.lowercase(Locale.ROOT).contains(query) ||
                            item.comentarioExplicativo.lowercase(Locale.ROOT).contains(query) ||
                            item.fundamentacaoJuridica.lowercase(Locale.ROOT).contains(query) ||
                            item.artigoOuPrecedente.lowercase(Locale.ROOT).contains(query) ||
                            item.disciplineId.lowercase(Locale.ROOT).contains(query)
                }

                val matchesDiscipline = if (selectedDisciplineFilter == "TODAS") {
                    true
                } else {
                    item.disciplineId.equals(selectedDisciplineFilter, ignoreCase = true)
                }

                val matchesStatus = when (selectedStatusFilter) {
                    "PENDENTES" -> !item.isResolved
                    "RESOLVIDOS" -> item.isResolved
                    else -> true
                }

                matchesSearch && matchesDiscipline && matchesStatus
            }
        }
    }

    val surfaceBg = if (isDarkMode) TacticalDarkBg else LightBg
    val cardBg = if (isDarkMode) TacticalSurface else LightSurface
    val cardVariantBg = if (isDarkMode) TacticalSurfaceVariant else LightSurfaceVariant
    val borderColor = if (isDarkMode) TacticalBorder else LightBorder
    val textColor = MaterialTheme.colorScheme.onSurface
    val subtitleColor = MaterialTheme.colorScheme.onSurfaceVariant

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("caderno_de_erros_screen"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Bookmark,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier
                                    .size(20.dp)
                                    .padding(end = 4.dp)
                            )
                            Text(
                                text = "Caderno de Erros",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                        Text(
                            text = "${mistakes.size} questões registradas no banco",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = subtitleColor
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackToHome,
                        modifier = Modifier.testTag("caderno_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar para o início"
                        )
                    }
                },
                actions = {
                    if (mistakes.isNotEmpty()) {
                        IconButton(
                            onClick = onStartFlashcards,
                            modifier = Modifier.testTag("caderno_train_flashcards_action")
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = "Modo Treinar Flashcards",
                                tint = PoliceGold
                            )
                        }
                        IconButton(
                            onClick = { showClearAllDialog = true },
                            modifier = Modifier.testTag("caderno_clear_all_action")
                        ) {
                            Icon(
                                imageVector = Icons.Default.DeleteSweep,
                                contentDescription = "Limpar Caderno de Erros",
                                tint = PoliceError
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = surfaceBg,
                    titleContentColor = textColor
                )
            )
        },
        containerColor = surfaceBg
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Stats Banner
            item {
                CadernoHeaderBanner(
                    totalCount = mistakes.size,
                    unresolvedCount = mistakes.count { !it.isResolved },
                    resolvedCount = mistakes.count { it.isResolved },
                    isDarkMode = isDarkMode,
                    onStartFlashcards = onStartFlashcards
                )
            }

            // Search and Filters Bar
            item {
                CadernoSearchAndFilters(
                    searchQuery = searchQuery,
                    onSearchQueryChange = { searchQuery = it },
                    selectedDisciplineFilter = selectedDisciplineFilter,
                    onDisciplineFilterChange = { selectedDisciplineFilter = it },
                    selectedStatusFilter = selectedStatusFilter,
                    onStatusFilterChange = { selectedStatusFilter = it },
                    disciplines = disciplines,
                    mistakes = mistakes,
                    isDarkMode = isDarkMode
                )
            }

            // Results count & summary header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (filteredMistakes.size == mistakes.size) {
                            "Todas as questões salvas (${filteredMistakes.size})"
                        } else {
                            "Filtradas: ${filteredMistakes.size} de ${mistakes.size}"
                        },
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = textColor
                        )
                    )

                    if (searchQuery.isNotBlank() || selectedDisciplineFilter != "TODAS" || selectedStatusFilter != "TODOS") {
                        TextButton(
                            onClick = {
                                searchQuery = ""
                                selectedDisciplineFilter = "TODAS"
                                selectedStatusFilter = "TODOS"
                            },
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Limpar filtros", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            // Empty State
            if (filteredMistakes.isEmpty()) {
                item {
                    CadernoEmptyState(
                        isSearchActive = searchQuery.isNotBlank() || selectedDisciplineFilter != "TODAS" || selectedStatusFilter != "TODOS",
                        isDarkMode = isDarkMode,
                        onClearFilters = {
                            searchQuery = ""
                            selectedDisciplineFilter = "TODAS"
                            selectedStatusFilter = "TODOS"
                        },
                        onBackToHome = onBackToHome
                    )
                }
            } else {
                // List of Questions in Caderno de Erros
                items(
                    items = filteredMistakes,
                    key = { it.id.toString() + "_" + it.questionId }
                ) { mistakeItem ->
                    CadernoErroCard(
                        item = mistakeItem,
                        disciplineTitle = disciplineNamesMap[mistakeItem.disciplineId]
                            ?: mistakeItem.disciplineId.replace("_", " ").replaceFirstChar { it.uppercase() },
                        isDarkMode = isDarkMode,
                        onDeleteClick = {
                            itemToDelete = mistakeItem
                        },
                        onToggleResolveClick = {
                            onToggleResolveMistake(mistakeItem)
                        },
                        onOpenDetailModal = {
                            selectedItemForDetailModal = mistakeItem
                        }
                    )
                }
            }
        }
    }

    // Modal Dialog: Full Legal Justification & Examiner Commentary
    selectedItemForDetailModal?.let { item ->
        CadernoDetailModalDialog(
            item = item,
            disciplineTitle = disciplineNamesMap[item.disciplineId] ?: item.disciplineId,
            isDarkMode = isDarkMode,
            onDismiss = { selectedItemForDetailModal = null },
            onDelete = {
                onDeleteMistake(item)
                selectedItemForDetailModal = null
            }
        )
    }

    // Delete Confirmation Dialog
    itemToDelete?.let { item ->
        AlertDialog(
            onDismissRequest = { itemToDelete = null },
            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = null,
                    tint = PoliceError,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = "Excluir questão do Caderno?",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
            },
            text = {
                Text(
                    text = "Esta questão será removida definitivamente do seu banco de dados de erros. Essa ação não pode ser desfeita.",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val toDelete = item
                        itemToDelete = null
                        onDeleteMistake(toDelete)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PoliceError),
                    modifier = Modifier.testTag("confirm_delete_button")
                ) {
                    Text("Excluir", fontWeight = FontWeight.Bold, color = Color.White)
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { itemToDelete = null }) {
                    Text("Cancelar")
                }
            }
        )
    }

    // Clear All Confirmation Dialog
    if (showClearAllDialog) {
        AlertDialog(
            onDismissRequest = { showClearAllDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Default.DeleteSweep,
                    contentDescription = null,
                    tint = PoliceError,
                    modifier = Modifier.size(36.dp)
                )
            },
            title = {
                Text(
                    text = "Limpar Todo o Caderno?",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
            },
            text = {
                Text(
                    text = "Tem certeza que deseja apagar todas as ${mistakes.size} questões cadastradas no banco de dados do Caderno de Erros?",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showClearAllDialog = false
                        onClearAll()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PoliceError),
                    modifier = Modifier.testTag("confirm_clear_all_button")
                ) {
                    Text("Apagar Tudo", fontWeight = FontWeight.Bold, color = Color.White)
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { showClearAllDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

/**
 * Top statistics and flashcard training call to action banner.
 */
@Composable
private fun CadernoHeaderBanner(
    totalCount: Int,
    unresolvedCount: Int,
    resolvedCount: Int,
    isDarkMode: Boolean,
    onStartFlashcards: () -> Unit
) {
    val containerBg = if (isDarkMode) TacticalSurface else LightSurface
    val borderCol = if (isDarkMode) TacticalBorder else LightBorder

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("caderno_header_banner"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = containerBg),
        border = BorderStroke(1.dp, borderCol)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(42.dp),
                        shape = CircleShape,
                        color = PoliceGold.copy(alpha = 0.2f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "BANCO DE FIXAÇÃO JURÍDICA",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = PoliceGold,
                                letterSpacing = 1.sp
                            )
                        )
                        Text(
                            text = "Auditoria de Questões Erradas",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    }
                }

                if (totalCount > 0) {
                    Button(
                        onClick = onStartFlashcards,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PoliceGold),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        modifier = Modifier.testTag("btn_train_flashcards_banner")
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Treinar",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        )
                    }
                }
            }

            // Stat counters row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatBadgeBox(
                    label = "Total Cadastrado",
                    value = totalCount.toString(),
                    color = PoliceBlue,
                    modifier = Modifier.weight(1f),
                    isDarkMode = isDarkMode
                )
                StatBadgeBox(
                    label = "Pendentes",
                    value = unresolvedCount.toString(),
                    color = PoliceError,
                    modifier = Modifier.weight(1f),
                    isDarkMode = isDarkMode
                )
                StatBadgeBox(
                    label = "Revisados",
                    value = resolvedCount.toString(),
                    color = PoliceSuccess,
                    modifier = Modifier.weight(1f),
                    isDarkMode = isDarkMode
                )
            }
        }
    }
}

@Composable
private fun StatBadgeBox(
    label: String,
    value: String,
    color: Color,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val bg = if (isDarkMode) TacticalSurfaceVariant else LightSurfaceVariant

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = bg,
        border = BorderStroke(1.dp, color.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Search text field & Filter chips by discipline and review status.
 */
@Composable
private fun CadernoSearchAndFilters(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedDisciplineFilter: String,
    onDisciplineFilterChange: (String) -> Unit,
    selectedStatusFilter: String,
    onStatusFilterChange: (String) -> Unit,
    disciplines: List<DisciplineEntity>,
    mistakes: List<CadernoDeErros>,
    isDarkMode: Boolean
) {
    val searchContainerColor = if (isDarkMode) TacticalSurface else LightSurface
    val borderCol = if (isDarkMode) TacticalBorder else LightBorder

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        // Search bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("caderno_search_input"),
            placeholder = {
                Text(
                    text = "Pesquisar por assunto, artigo de lei, fundamentação...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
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
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Limpar busca"
                        )
                    }
                }
            },
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = searchContainerColor,
                unfocusedContainerColor = searchContainerColor,
                focusedBorderColor = PoliceGold,
                unfocusedBorderColor = borderCol
            ),
            singleLine = true
        )

        // Filter chips - Disciplines
        val scrollState = rememberScrollState()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(scrollState),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // "Todas" chip
            FilterChip(
                selected = selectedDisciplineFilter == "TODAS",
                onClick = { onDisciplineFilterChange("TODAS") },
                label = { Text("Todas Matérias") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = PoliceGold,
                    selectedLabelColor = Color.Black
                ),
                shape = RoundedCornerShape(10.dp),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = selectedDisciplineFilter == "TODAS",
                    borderColor = borderCol,
                    selectedBorderColor = PoliceGold
                )
            )

            // Extract unique disciplines from existing mistakes or all disciplines
            val availableDisciplineIds = remember(mistakes, disciplines) {
                val present = mistakes.map { it.disciplineId }.filter { it.isNotBlank() }.toSet()
                if (present.isNotEmpty()) present.toList() else disciplines.map { it.disciplineId }
            }

            availableDisciplineIds.forEach { discId ->
                val discName = disciplines.firstOrNull { it.disciplineId == discId }?.shortName
                    ?: discId.replace("_", " ").replaceFirstChar { it.uppercase() }

                FilterChip(
                    selected = selectedDisciplineFilter.equals(discId, ignoreCase = true),
                    onClick = {
                        if (selectedDisciplineFilter.equals(discId, ignoreCase = true)) {
                            onDisciplineFilterChange("TODAS")
                        } else {
                            onDisciplineFilterChange(discId)
                        }
                    },
                    label = { Text(discName) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PoliceGold,
                        selectedLabelColor = Color.Black
                    ),
                    shape = RoundedCornerShape(10.dp),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selectedDisciplineFilter.equals(discId, ignoreCase = true),
                        borderColor = borderCol,
                        selectedBorderColor = PoliceGold
                    )
                )
            }
        }

        // Status Filter Chips: Todos / Pendentes / Revisados
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("TODOS" to "Todos", "PENDENTES" to "Pendentes", "RESOLVIDOS" to "Revisados").forEach { (key, label) ->
                FilterChip(
                    selected = selectedStatusFilter == key,
                    onClick = { onStatusFilterChange(key) },
                    label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = if (key == "RESOLVIDOS") PoliceSuccess else if (key == "PENDENTES") PoliceError else PoliceBlue,
                        selectedLabelColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selectedStatusFilter == key,
                        borderColor = borderCol,
                        selectedBorderColor = Color.Transparent
                    ),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/**
 * Single card representing a mistake entry in the Caderno de Erros.
 * Contains statement, chosen letter vs correct, delete action,
 * and expandable / modal legal justification with commentary.
 */
@Composable
private fun CadernoErroCard(
    item: CadernoDeErros,
    disciplineTitle: String,
    isDarkMode: Boolean,
    onDeleteClick: () -> Unit,
    onToggleResolveClick: (CadernoDeErros) -> Unit,
    onOpenDetailModal: () -> Unit
) {
    var isExpanded by rememberSaveable { mutableStateOf(false) }

    val cardBg = if (isDarkMode) TacticalSurface else LightSurface
    val cardVariantBg = if (isDarkMode) TacticalSurfaceVariant else LightSurfaceVariant
    val borderColor = if (isDarkMode) TacticalBorder else LightBorder
    val formattedDate = remember(item.timestamp) {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        sdf.format(Date(item.timestamp))
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("caderno_item_card_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .animateContentSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header: Discipline, Status & Delete Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = PoliceGold.copy(alpha = 0.18f),
                        border = BorderStroke(0.5.dp, PoliceGold.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = disciplineTitle,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = PoliceGold
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (item.isResolved) PoliceSuccess.copy(alpha = 0.18f) else PoliceError.copy(alpha = 0.18f),
                        modifier = Modifier.clickable { onToggleResolveClick(item) }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = if (item.isResolved) Icons.Default.CheckCircle else Icons.Default.Warning,
                                contentDescription = null,
                                tint = if (item.isResolved) PoliceSuccess else PoliceError,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = if (item.isResolved) "Superada" else "Pendente",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (item.isResolved) PoliceSuccess else PoliceError
                                )
                            )
                        }
                    }
                }

                // Delete Button
                IconButton(
                    onClick = onDeleteClick,
                    modifier = Modifier
                        .size(36.dp)
                        .testTag("delete_button_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Excluir questão do Caderno de Erros",
                        tint = PoliceError,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Question Statement
            Text(
                text = item.statement.ifBlank { "Questão #${item.questionId}" },
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 22.sp
                )
            )

            // Alternatives summary box
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = cardVariantBg,
                border = BorderStroke(0.5.dp, borderColor)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (item.chosenLetter.isNotBlank()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Cancel,
                                contentDescription = null,
                                tint = PoliceError,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Sua resposta: Alternativa ${item.chosenLetter} (Incorreta)",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = PoliceError
                                )
                            )
                        }
                    }

                    if (item.correctLetter.isNotBlank()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = PoliceSuccess,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Gabarito oficial: Alternativa ${item.correctLetter} (Correta)",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = PoliceSuccess
                                )
                            )
                        }
                    }

                    Text(
                        text = "Registrado em: $formattedDate",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            fontSize = 11.sp
                        )
                    )
                }
            }

            // Action Buttons Row: Ver Fundamentação & Modal Completo
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Inline Expand Toggle Button
                Button(
                    onClick = { isExpanded = !isExpanded },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isExpanded) PoliceGold else PoliceBlue
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("toggle_fundamentacao_${item.id}"),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = if (isExpanded) Color.Black else Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isExpanded) "Recolher Fundamentação" else "Ver Fundamentação",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isExpanded) Color.Black else Color.White
                        )
                    )
                }

                // Botão de Marcar como Superada / Pendente
                OutlinedButton(
                    onClick = { onToggleResolveClick(item) },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = if (item.isResolved) PoliceSuccess else PoliceGold
                    ),
                    border = BorderStroke(
                        1.dp,
                        if (item.isResolved) PoliceSuccess.copy(alpha = 0.7f) else PoliceGold.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier.testTag("toggle_resolve_${item.id}"),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = if (item.isResolved) Icons.Default.CheckCircle else Icons.Default.Check,
                        contentDescription = null,
                        tint = if (item.isResolved) PoliceSuccess else PoliceGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (item.isResolved) "Superada" else "Superar",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                    )
                }

                // Modal Detail Button for Full Focused Study
                OutlinedButton(
                    onClick = onOpenDetailModal,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.6f)),
                    modifier = Modifier.testTag("modal_detail_button_${item.id}"),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Gavel,
                        contentDescription = null,
                        tint = PoliceGold,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Detalhes",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = PoliceGold
                        )
                    )
                }
            }

            // Expandable Inline Legal Basis & Commentary
            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = shrinkVertically() + fadeOut()
            ) {
                CadernoJustificationContent(
                    item = item,
                    isDarkMode = isDarkMode,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

/**
 * Structured content block showing Legal Article/Precedent, Legal Basis and Commentary.
 */
@Composable
private fun CadernoJustificationContent(
    item: CadernoDeErros,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val sectionBg = if (isDarkMode) TacticalDarkBg else LightSurfaceVariant
    val borderColor = if (isDarkMode) TacticalBorder else LightBorder

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = sectionBg,
        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Badge
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier.size(28.dp),
                    shape = CircleShape,
                    color = PoliceGold.copy(alpha = 0.2f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Gavel,
                            contentDescription = null,
                            tint = PoliceGold,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Text(
                    text = "FUNDAMENTAÇÃO JURÍDICA COMPLETA",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = PoliceGold,
                        letterSpacing = 0.5.sp
                    )
                )
            }

            // 1. Legal Article or Precedent
            if (item.artigoOuPrecedente.isNotBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = PoliceGold.copy(alpha = 0.1f),
                    border = BorderStroke(0.8.dp, PoliceGold.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = PoliceGold,
                            modifier = Modifier
                                .size(18.dp)
                                .padding(top = 2.dp)
                        )
                        Column {
                            Text(
                                text = "Base Legal & Precedente",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PoliceGold
                                )
                            )
                            Text(
                                text = item.artigoOuPrecedente,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                    }
                }
            }

            // 2. Full Legal Basis (Fundamentação Jurídica)
            if (item.fundamentacaoJuridica.isNotBlank()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Fundamentação Legal & Doutrinária:",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    Text(
                        text = item.fundamentacaoJuridica,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 21.sp
                        )
                    )
                }
            }

            // 3. Explanatory Commentary (Comentário Explicativo da Banca)
            if (item.comentarioExplicativo.isNotBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = PoliceBlue.copy(alpha = 0.1f),
                    border = BorderStroke(0.8.dp, PoliceBlue.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = PoliceBlueLight,
                            modifier = Modifier
                                .size(18.dp)
                                .padding(top = 2.dp)
                        )
                        Column {
                            Text(
                                text = "Comentário Explicativo da Banca:",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PoliceBlueLight
                                )
                            )
                            Text(
                                text = item.comentarioExplicativo,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 20.sp
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Full-screen modal dialog providing deep focus on legal basis, precedent and commentary.
 */
@Composable
private fun CadernoDetailModalDialog(
    item: CadernoDeErros,
    disciplineTitle: String,
    isDarkMode: Boolean,
    onDismiss: () -> Unit,
    onDelete: () -> Unit
) {
    val dialogBg = if (isDarkMode) TacticalSurface else LightSurface
    val borderColor = if (isDarkMode) TacticalBorder else LightBorder

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Gavel,
                        contentDescription = null,
                        tint = PoliceGold,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = "Auditoria Jurídica",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }

                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Fechar"
                    )
                }
            }
        },
        text = {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Discipline badge & status
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = PoliceGold.copy(alpha = 0.2f),
                            border = BorderStroke(0.5.dp, PoliceGold)
                        ) {
                            Text(
                                text = disciplineTitle,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PoliceGold
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        if (item.correctLetter.isNotBlank()) {
                            Text(
                                text = "Gabarito: Alternativa ${item.correctLetter}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PoliceSuccess
                                )
                            )
                        }
                    }
                }

                // Statement
                item {
                    Text(
                        text = "Enunciado da Questão:",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.statement,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 22.sp
                        )
                    )
                }

                // Legal basis content
                item {
                    CadernoJustificationContent(
                        item = item,
                        isDarkMode = isDarkMode
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PoliceGold)
            ) {
                Text(
                    text = "Entendido",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDelete,
                colors = ButtonDefaults.textButtonColors(contentColor = PoliceError)
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Excluir Questão")
            }
        }
    )
}

/**
 * Empty state view when no errors are found in database or filter produces 0 items.
 */
@Composable
private fun CadernoEmptyState(
    isSearchActive: Boolean,
    isDarkMode: Boolean,
    onClearFilters: () -> Unit,
    onBackToHome: () -> Unit
) {
    val cardBg = if (isDarkMode) TacticalSurface else LightSurface
    val borderCol = if (isDarkMode) TacticalBorder else LightBorder

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp)
            .testTag("caderno_empty_state"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.dp, borderCol)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                modifier = Modifier.size(64.dp),
                shape = CircleShape,
                color = if (isSearchActive) PoliceGold.copy(alpha = 0.15f) else PoliceSuccess.copy(alpha = 0.15f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isSearchActive) Icons.Default.FilterList else Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = if (isSearchActive) PoliceGold else PoliceSuccess,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            Text(
                text = if (isSearchActive) "Nenhuma questão encontrada com esses filtros" else "Caderno de Erros Vazio!",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                ),
                textAlign = TextAlign.Center
            )

            Text(
                text = if (isSearchActive) {
                    "Tente buscar com outros termos, alterar a disciplina selecionada ou limpar os filtros de busca."
                } else {
                    "Nenhuma questão errada pendente no banco de dados. Excelente aproveitamento nos estudos!\n\nConforme você resolver as fases do simulado policial, qualquer erro será catalogado automaticamente aqui com a fundamentação jurídica e comentários da banca."
                },
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 22.sp
                ),
                textAlign = TextAlign.Center
            )

            if (isSearchActive) {
                Button(
                    onClick = onClearFilters,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PoliceGold)
                ) {
                    Text("Limpar Filtros", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            } else {
                OutlinedButton(
                    onClick = onBackToHome,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Voltar para as Disciplinas")
                }
            }
        }
    }
}
