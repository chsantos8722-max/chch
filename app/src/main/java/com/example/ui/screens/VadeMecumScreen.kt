package com.example.ui.screens

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.NavigateBefore
import androidx.compose.material.icons.automirrored.filled.NavigateNext
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.pdf.PdfDocumentManager
import com.example.ui.pdf.PdfViewer
import com.example.ui.pdf.VadeMecumIndex
import com.example.ui.pdf.VadeMecumSection
import com.example.ui.pdf.rememberPdfReaderState
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import kotlinx.coroutines.launch

private const val PREFS_NAME = "vade_mecum_prefs"
private const val KEY_LAST_PAGE = "last_page"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VadeMecumScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    initialPage: Int = 1,
    isAppDarkMode: Boolean = true
) {
    BackHandler {
        onBackClick()
    }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Retrieve last saved page from preferences
    val sharedPrefs = remember {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
    val savedPage = remember {
        if (initialPage > 1) initialPage else sharedPrefs.getInt(KEY_LAST_PAGE, 1)
    }

    val documentManager = remember { PdfDocumentManager() }
    val readerState = rememberPdfReaderState(
        initialPage = savedPage,
        initialNightMode = isAppDarkMode
    )

    var isInitializing by remember { mutableStateOf(true) }
    var initError by remember { mutableStateOf<String?>(null) }

    // Dialog & BottomSheet state
    var showJumpDialog by rememberSaveable { mutableStateOf(false) }
    var showIndexSheet by rememberSaveable { mutableStateOf(false) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf("Todas") }

    // Slider scrubber state
    var sliderValue by remember(readerState.currentPage) {
        mutableFloatStateOf(readerState.currentPage.toFloat())
    }
    var isDraggingSlider by remember { mutableStateOf(false) }

    // Initialize PDF Document
    LaunchedEffect(Unit) {
        isInitializing = true
        initError = null
        val result = documentManager.initialize(context)
        result.onSuccess { total ->
            readerState.totalPages = total
            readerState.jumpToPage(savedPage)
            isInitializing = false
        }.onFailure { err ->
            initError = err.message ?: "Erro ao abrir o Vade Mecum"
            isInitializing = false
        }
    }

    // Persist last read page
    LaunchedEffect(readerState.currentPage) {
        sharedPrefs.edit().putInt(KEY_LAST_PAGE, readerState.currentPage).apply()
    }

    // Clean up PdfRenderer when leaving screen
    DisposableEffect(Unit) {
        onDispose {
            documentManager.close()
        }
    }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("vade_mecum_screen"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Vade Mecum",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            )
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = PoliceGold.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "3ª ED.",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = PoliceGold,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 10.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                )
                            }
                        }
                        Text(
                            text = "Senado Federal • 809 Páginas",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("vade_mecum_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar ao início",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                actions = {
                    // Botão Sumário / Índice
                    IconButton(
                        onClick = { showIndexSheet = true },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("open_vade_mecum_index_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = "Índice e Legislação do Vade Mecum",
                            tint = PoliceGold
                        )
                    }

                    // Botão Ir para página
                    IconButton(
                        onClick = { showJumpDialog = true },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("jump_page_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.FindInPage,
                            contentDescription = "Ir para página",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Alternar Modo Noturno da leitura
                    IconButton(
                        onClick = { readerState.toggleNightMode() },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("toggle_reader_night_mode_button")
                    ) {
                        Icon(
                            imageVector = if (readerState.isNightMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = if (readerState.isNightMode) "Ativar modo diurno" else "Ativar modo noturno",
                            tint = if (readerState.isNightMode) PoliceGoldLight else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            VadeMecumBottomControlBar(
                readerState = readerState,
                sliderValue = sliderValue,
                isDragging = isDraggingSlider,
                onSliderValueChange = { newValue ->
                    isDraggingSlider = true
                    sliderValue = newValue
                },
                onSliderChangeFinished = {
                    isDraggingSlider = false
                    readerState.jumpToPage(sliderValue.toInt())
                },
                onOpenJumpDialog = { showJumpDialog = true }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                isInitializing -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator(
                            color = PoliceGold,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Carregando Vade Mecum Oficial...",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Preparando 809 páginas de legislação para consulta rápida offline.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }

                initError != null -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Erro ao carregar documento",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.error
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = initError ?: "",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                scope.launch {
                                    isInitializing = true
                                    initError = null
                                    val res = documentManager.initialize(context)
                                    res.onSuccess {
                                        readerState.totalPages = it
                                        isInitializing = false
                                    }.onFailure {
                                        initError = it.message
                                        isInitializing = false
                                    }
                                }
                            }
                        ) {
                            Text("Tentar novamente")
                        }
                    }
                }

                else -> {
                    PdfViewer(
                        documentManager = documentManager,
                        state = readerState,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }

    // Modal BottomSheet com Sumário e Legislação do Vade Mecum
    if (showIndexSheet) {
        ModalBottomSheet(
            onDismissRequest = { showIndexSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface,
            modifier = Modifier.testTag("vade_mecum_index_bottom_sheet")
        ) {
            VadeMecumIndexSheetContent(
                searchQuery = searchQuery,
                onSearchQueryChange = { searchQuery = it },
                selectedCategory = selectedCategory,
                onSelectCategory = { selectedCategory = it },
                currentPage = readerState.currentPage,
                onSelectSection = { section ->
                    readerState.jumpToPage(section.page)
                    scope.launch {
                        sheetState.hide()
                        showIndexSheet = false
                    }
                },
                onClose = {
                    scope.launch {
                        sheetState.hide()
                        showIndexSheet = false
                    }
                }
            )
        }
    }

    // Diálogo "Ir para Página"
    if (showJumpDialog) {
        JumpToPageDialog(
            currentPage = readerState.currentPage,
            totalPages = readerState.totalPages,
            onDismiss = { showJumpDialog = false },
            onConfirm = { targetPage ->
                readerState.jumpToPage(targetPage)
                showJumpDialog = false
            }
        )
    }
}

@Composable
private fun VadeMecumBottomControlBar(
    readerState: com.example.ui.pdf.PdfReaderState,
    sliderValue: Float,
    isDragging: Boolean,
    onSliderValueChange: (Float) -> Unit,
    onSliderChangeFinished: () -> Unit,
    onOpenJumpDialog: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("vade_mecum_bottom_bar"),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Slider Scrubber row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "1",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )

                Slider(
                    value = sliderValue,
                    onValueChange = onSliderValueChange,
                    onValueChangeFinished = onSliderChangeFinished,
                    valueRange = 1f..readerState.totalPages.toFloat().coerceAtLeast(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = PoliceGold,
                        activeTrackColor = PoliceGold,
                        inactiveTrackColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                        .testTag("vade_mecum_page_slider")
                )

                Text(
                    text = "${readerState.totalPages}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }

            // Controls Row: Prev Page | Page Indicator Chip | Next Page | Zoom Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Paginação Anterior / Próxima
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(
                        onClick = { readerState.prevPage() },
                        enabled = readerState.hasPrevPage,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("vade_mecum_prev_page_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.NavigateBefore,
                            contentDescription = "Página anterior",
                            tint = if (readerState.hasPrevPage) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    // Chip de Página atual (ao tocar abre o diálogo para digitar a página)
                    Surface(
                        modifier = Modifier
                            .defaultMinSize(minHeight = 40.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onOpenJumpDialog() }
                            .testTag("vade_mecum_page_chip"),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Bookmark,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (isDragging) "Pág. ${sliderValue.toInt()}" else "Pág. ${readerState.currentPage} / ${readerState.totalPages}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                    }

                    IconButton(
                        onClick = { readerState.nextPage() },
                        enabled = readerState.hasNextPage,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("vade_mecum_next_page_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.NavigateNext,
                            contentDescription = "Próxima página",
                            tint = if (readerState.hasNextPage) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                // Zoom Controls (+ / - / reset)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    IconButton(
                        onClick = { readerState.zoomOut() },
                        enabled = readerState.scale > 1.0f,
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("zoom_out_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ZoomOut,
                            contentDescription = "Diminuir zoom",
                            tint = if (readerState.scale > 1.0f) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    if (readerState.scale > 1.05f) {
                        IconButton(
                            onClick = { readerState.resetZoom() },
                            modifier = Modifier
                                .size(44.dp)
                                .testTag("reset_zoom_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.RestartAlt,
                                contentDescription = "Ajustar à tela",
                                tint = PoliceGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    IconButton(
                        onClick = { readerState.zoomIn() },
                        enabled = readerState.scale < 4.0f,
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("zoom_in_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ZoomIn,
                            contentDescription = "Aumentar zoom",
                            tint = if (readerState.scale < 4.0f) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VadeMecumIndexSheetContent(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedCategory: String,
    onSelectCategory: (String) -> Unit,
    currentPage: Int,
    onSelectSection: (VadeMecumSection) -> Unit,
    onClose: () -> Unit
) {
    val filteredSections = remember(searchQuery, selectedCategory) {
        VadeMecumIndex.filter(searchQuery, selectedCategory)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp)
            .testTag("index_sheet_content")
    ) {
        // Sheet Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Índice Sistemático do Vade Mecum",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Text(
                    text = "25 Códigos, Estatutos e Legislações do Senado Federal",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }

            IconButton(
                onClick = onClose,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Fechar índice",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Search Input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 6.dp)
                .testTag("vade_mecum_search_input"),
            placeholder = { Text("Buscar código, lei ou estatuto (ex: Penal, Drogas, CF)") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = PoliceGold
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Limpar busca")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PoliceGold,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
            )
        )

        // Category Filter Chips
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(VadeMecumIndex.categories) { category ->
                val isSelected = selectedCategory == category
                FilterChip(
                    selected = isSelected,
                    onClick = { onSelectCategory(category) },
                    label = { Text(category) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PoliceGold.copy(alpha = 0.2f),
                        selectedLabelColor = PoliceGoldLight
                    )
                )
            }
        }

        // Section list
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(420.dp)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            if (filteredSections.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Nenhuma legislação encontrada para \"$searchQuery\".",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            } else {
                items(filteredSections, key = { it.title + it.page }) { section ->
                    val isCurrentSection = currentPage >= section.page
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 56.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelectSection(section) }
                            .testTag("section_item_${section.page}"),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (isCurrentSection) PoliceGold.copy(alpha = 0.4f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(38.dp),
                                shape = RoundedCornerShape(8.dp),
                                color = PoliceBlue.copy(alpha = 0.15f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Gavel,
                                        contentDescription = null,
                                        tint = PoliceBlue,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = section.title,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = section.subtitle,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 11.sp
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PoliceGold.copy(alpha = 0.18f),
                                border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.3f))
                            ) {
                                Text(
                                    text = "Pág. ${section.page}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = PoliceGold,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun JumpToPageDialog(
    currentPage: Int,
    totalPages: Int,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit
) {
    var textValue by remember { mutableStateOf(currentPage.toString()) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    fun submit() {
        val target = textValue.toIntOrNull()
        if (target == null || target < 1 || target > totalPages) {
            errorMessage = "Digite um número entre 1 e $totalPages."
        } else {
            onConfirm(target)
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Ir para página",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Digite o número da página desejada (1 a $totalPages):",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )

                OutlinedTextField(
                    value = textValue,
                    onValueChange = {
                        textValue = it.filter { ch -> ch.isDigit() }
                        errorMessage = null
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("jump_page_input"),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Go
                    ),
                    keyboardActions = KeyboardActions(onGo = { submit() }),
                    isError = errorMessage != null,
                    supportingText = {
                        if (errorMessage != null) {
                            Text(errorMessage!!, color = MaterialTheme.colorScheme.error)
                        }
                    }
                )

                // Quick jump shortcut chips
                Text(
                    text = "Acesso Rápido:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PoliceGold,
                        fontWeight = FontWeight.Bold
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    QuickJumpChip(label = "CF/88 (11)", page = 11) { textValue = "11" }
                    QuickJumpChip(label = "CP (321)", page = 321) { textValue = "321" }
                    QuickJumpChip(label = "CPP (372)", page = 372) { textValue = "372" }
                    QuickJumpChip(label = "Drogas (690)", page = 690) { textValue = "690" }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { submit() },
                modifier = Modifier.testTag("confirm_jump_page_button")
            ) {
                Text("Ir para página")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
private fun QuickJumpChip(
    label: String,
    page: Int,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(6.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
        )
    }
}
