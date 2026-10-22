package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.CategoriaMedalha
import com.example.model.GrauMedalha
import com.example.model.MedalhaMerito
import com.example.model.PatenteExercitoBrasileiro
import com.example.model.PatenteProgressoInfo
import com.example.model.QuadroMedalhasEstatisticas
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess

/**
 * Diálogo unificado do Quadro de Honra:
 * 1. Condecorações de Mérito: Assiduidade (dias seguidos), Tiro Certeiro (acertos seguidos),
 *    Dominação de Matérias (Regra dos 70%), Volume de Questões e Perfeição Tática.
 * 2. Postos e Graduações do Exército Brasileiro (18 patentes com platinas desenhadas em Canvas).
 */
@Composable
fun QuadroDeMedalhasDialog(
    patenteInfo: PatenteProgressoInfo,
    medalhasStats: QuadroMedalhasEstatisticas,
    isDarkMode: Boolean,
    onDismiss: () -> Unit
) {
    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }
    var selectedMedalhaForDetail by remember { mutableStateOf<MedalhaMerito?>(null) }
    var selectedPatenteForDetail by remember { mutableStateOf<PatenteExercitoBrasileiro?>(null) }
    var selectedFilterCategory by rememberSaveable { mutableStateOf<String>("TODAS") }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.96f)
                .fillMaxHeight(0.94f)
                .testTag("quadro_de_medalhas_dialog"),
            shape = RoundedCornerShape(22.dp),
            color = if (isDarkMode) Color(0xFF0F172A) else Color(0xFFF8FAFC),
            border = BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.6f))
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Topo: Cabeçalho Militar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF1B281E),
                                    Color(0xFF0F172A)
                                )
                            )
                        )
                        .padding(horizontal = 16.dp, vertical = 12.dp)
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
                                modifier = Modifier.size(40.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = PoliceGold.copy(alpha = 0.2f),
                                border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.MilitaryTech,
                                        contentDescription = null,
                                        tint = PoliceGold,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }

                            Column {
                                Text(
                                    text = "QUADRO DE HONRA & MÉRITO",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        letterSpacing = 1.sp
                                    )
                                )
                                Text(
                                    text = "Medalhas Táticas & Postos do Exército",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = Color(0xFF94A3B8),
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Fechar quadro",
                                tint = Color(0xFF94A3B8)
                            )
                        }
                    }
                }

                // Abas de navegação: 1. Condecorações de Mérito / 2. Postos do Exército (18)
                TabRow(
                    selectedTabIndex = selectedTabIndex,
                    containerColor = if (isDarkMode) Color(0xFF1E293B) else Color(0xFFE2E8F0),
                    contentColor = PoliceGold
                ) {
                    Tab(
                        selected = selectedTabIndex == 0,
                        onClick = { selectedTabIndex = 0 },
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "🎖️ Condecorações de Mérito",
                                    fontWeight = if (selectedTabIndex == 0) FontWeight.ExtraBold else FontWeight.Medium,
                                    fontSize = 12.sp
                                )
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = PoliceGold.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = "${medalhasStats.totalConquistadas}/${medalhasStats.totalMedalhas}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        },
                        modifier = Modifier.testTag("tab_condecoracoes_merito")
                    )

                    Tab(
                        selected = selectedTabIndex == 1,
                        onClick = { selectedTabIndex = 1 },
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "⭐ Postos do Exército (18)",
                                    fontWeight = if (selectedTabIndex == 1) FontWeight.ExtraBold else FontWeight.Medium,
                                    fontSize = 12.sp
                                )
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = PoliceBlue.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = patenteInfo.patenteAtual.titulo,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (isDarkMode) Color(0xFF93C5FD) else PoliceBlue,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        },
                        modifier = Modifier.testTag("tab_postos_exercito")
                    )
                }

                HorizontalDivider(color = PoliceGold.copy(alpha = 0.2f))

                // Conteúdo da Aba Selecionada
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    if (selectedTabIndex == 0) {
                        AbaCondecoracoesDeMerito(
                            stats = medalhasStats,
                            selectedFilter = selectedFilterCategory,
                            onSelectFilter = { selectedFilterCategory = it },
                            onSelectMedalha = { selectedMedalhaForDetail = it },
                            isDarkMode = isDarkMode
                        )
                    } else {
                        AbaPostosDoExercito(
                            patenteInfo = patenteInfo,
                            onSelectPatente = { selectedPatenteForDetail = it },
                            isDarkMode = isDarkMode
                        )
                    }
                }
            }
        }
    }

    // Modal de Detalhe da Medalha de Mérito Selecionada
    selectedMedalhaForDetail?.let { medalha ->
        MedalhaDetalhesDialog(
            medalha = medalha,
            isDarkMode = isDarkMode,
            onDismiss = { selectedMedalhaForDetail = null }
        )
    }

    // Modal de Detalhe do Posto Militar Selecionado
    selectedPatenteForDetail?.let { patente ->
        PatenteDetalhesDialog(
            patente = patente,
            patenteInfo = patenteInfo,
            isDarkMode = isDarkMode,
            onDismiss = { selectedPatenteForDetail = null }
        )
    }
}

/**
 * ABA 1: Painel completo de Condecorações de Mérito Tático e Policial.
 */
@Composable
private fun AbaCondecoracoesDeMerito(
    stats: QuadroMedalhasEstatisticas,
    selectedFilter: String,
    onSelectFilter: (String) -> Unit,
    onSelectMedalha: (MedalhaMerito) -> Unit,
    isDarkMode: Boolean
) {
    val medalhasFiltradas = remember(stats.medalhas, selectedFilter) {
        when (selectedFilter) {
            "ASSIDUIDADE" -> stats.medalhas.filter { it.categoria == CategoriaMedalha.ASSIDUIDADE }
            "SNIPER" -> stats.medalhas.filter { it.categoria == CategoriaMedalha.TIRO_CERTEIRO }
            "DOMINIO" -> stats.medalhas.filter { it.categoria == CategoriaMedalha.DOMINACAO_CONTEUDO }
            "VOLUME" -> stats.medalhas.filter { it.categoria == CategoriaMedalha.VOLUME_OPERACIONAL }
            "HONRA" -> stats.medalhas.filter { it.categoria == CategoriaMedalha.EXCELENCIA_TATICA }
            "CONQUISTADAS" -> stats.medalhas.filter { it.isConquistada }
            else -> stats.medalhas
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("lista_medalhas_merito"),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Banner de Destaque com Métricas de Mérito Operacional
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("banner_metricas_merito"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDarkMode) Color(0xFF1E293B) else Color(0xFFF1F5F9)
                ),
                border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "MÉTRICAS DO COMBATENTE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    letterSpacing = 1.sp
                                )
                            )
                            Text(
                                text = "${stats.totalConquistadas} de ${stats.totalMedalhas} Honrarias Conquistadas",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = PoliceGold.copy(alpha = 0.15f),
                            border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.4f))
                        ) {
                            Text(
                                text = "${stats.percentualConclusao}% Concluído",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontSize = 11.sp
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    // 4 Mini indicadores operacionais
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        MetricPill(
                            iconEmoji = "🔥",
                            value = "${stats.streakDiasAtual} d",
                            label = "Assiduidade",
                            color = Color(0xFFF97316),
                            modifier = Modifier.weight(1f)
                        )
                        MetricPill(
                            iconEmoji = "🎯",
                            value = "${stats.maxStreakAcertosSeguidos}",
                            label = "Sniper Max",
                            color = Color(0xFFEF4444),
                            modifier = Modifier.weight(1f)
                        )
                        MetricPill(
                            iconEmoji = "🏛️",
                            value = "${stats.materiasDominadas70}",
                            label = "Matérias 70%",
                            color = Color(0xFF3B82F6),
                            modifier = Modifier.weight(1f)
                        )
                        MetricPill(
                            iconEmoji = "⚔️",
                            value = "${stats.fasesVencidasCount}",
                            label = "Fases Vencidas",
                            color = PoliceGold,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Barra de Filtros por Categoria
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterCategoryChip("TODAS", "Todas (${stats.totalMedalhas})", selectedFilter, onSelectFilter)
                FilterCategoryChip("CONQUISTADAS", "🏆 Conquistadas (${stats.totalConquistadas})", selectedFilter, onSelectFilter)
                FilterCategoryChip("ASSIDUIDADE", "🔥 Assiduidade", selectedFilter, onSelectFilter)
                FilterCategoryChip("SNIPER", "🎯 Tiro Certeiro", selectedFilter, onSelectFilter)
                FilterCategoryChip("DOMINIO", "🏛️ Domínio", selectedFilter, onSelectFilter)
                FilterCategoryChip("VOLUME", "⚔️ Volume", selectedFilter, onSelectFilter)
                FilterCategoryChip("HONRA", "👑 Perfeição", selectedFilter, onSelectFilter)
            }
        }

        // Lista de Cartões de Medalha
        items(medalhasFiltradas, key = { it.id }) { medalha ->
            MedalhaCardItem(
                medalha = medalha,
                isDarkMode = isDarkMode,
                onClick = { onSelectMedalha(medalha) }
            )
        }
    }
}

@Composable
private fun MetricPill(
    iconEmoji: String,
    value: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = color.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "$iconEmoji $value",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = color,
                    fontSize = 11.sp
                ),
                maxLines = 1
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 9.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                maxLines = 1
            )
        }
    }
}

@Composable
private fun FilterCategoryChip(
    key: String,
    label: String,
    selectedKey: String,
    onSelect: (String) -> Unit
) {
    val isSelected = key == selectedKey
    FilterChip(
        selected = isSelected,
        onClick = { onSelect(key) },
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 11.sp
                )
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = PoliceGold.copy(alpha = 0.25f),
            selectedLabelColor = PoliceGold,
            containerColor = Color.Transparent
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = isSelected,
            borderColor = if (isSelected) PoliceGold else Color(0xFF64748B).copy(alpha = 0.4f),
            borderWidth = 1.dp
        ),
        modifier = Modifier.height(32.dp)
    )
}

/**
 * Card individual de condecoração de mérito.
 */
@Composable
private fun MedalhaCardItem(
    medalha: MedalhaMerito,
    isDarkMode: Boolean,
    onClick: () -> Unit
) {
    val metalColor = Color(medalha.grau.corMetalHex)
    val ribbonColor = Color(medalha.grau.corFitaHex)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .testTag("medalha_card_${medalha.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDarkMode) {
                if (medalha.isConquistada) Color(0xFF1E293B) else Color(0xFF131D2D).copy(alpha = 0.6f)
            } else {
                if (medalha.isConquistada) Color.White else Color(0xFFF1F5F9).copy(alpha = 0.7f)
            }
        ),
        border = BorderStroke(
            width = if (medalha.isConquistada) 1.5.dp else 1.dp,
            color = if (medalha.isConquistada) metalColor.copy(alpha = 0.8f) else Color(0xFF64748B).copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Emblema visual da Medalha
            Surface(
                modifier = Modifier.size(54.dp),
                shape = RoundedCornerShape(12.dp),
                color = if (medalha.isConquistada) ribbonColor.copy(alpha = 0.2f) else Color(0xFF334155).copy(alpha = 0.3f),
                border = BorderStroke(
                    1.5.dp,
                    if (medalha.isConquistada) metalColor else Color(0xFF64748B).copy(alpha = 0.4f)
                )
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = medalha.iconeSimbolo,
                        fontSize = 26.sp
                    )
                }
            }

            // Textos informativos e barra de progresso
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = Color(medalha.categoria.corDestaqueHex).copy(alpha = 0.18f)
                    ) {
                        Text(
                            text = medalha.categoria.titulo.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(medalha.categoria.corDestaqueHex),
                                fontSize = 9.sp
                            ),
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                        )
                    }

                    Text(
                        text = medalha.grau.rotulo,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = metalColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    )
                }

                Text(
                    text = medalha.nome,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )

                Text(
                    text = medalha.criterioDescricao,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        lineHeight = 15.sp
                    )
                )

                // Barra de progresso da meta
                Spacer(modifier = Modifier.height(2.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (medalha.isConquistada) "Meta Conquistada" else "${medalha.progressoAtual} de ${medalha.metaNecessaria} ${medalha.unidadeMedida}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (medalha.isConquistada) PoliceSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = if (medalha.isConquistada) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 10.sp
                        )
                    )

                    Text(
                        text = "${medalha.percentualProgresso}%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (medalha.isConquistada) PoliceSuccess else metalColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    )
                }

                LinearProgressIndicator(
                    progress = { (medalha.percentualProgresso / 100f).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = if (medalha.isConquistada) PoliceSuccess else metalColor,
                    trackColor = if (isDarkMode) Color(0xFF334155) else Color(0xFFE2E8F0)
                )
            }

            // Ícone de Status Conquistada ou Bloqueada
            if (medalha.isConquistada) {
                Surface(
                    shape = CircleShape,
                    color = PoliceSuccess.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, PoliceSuccess)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Conquistada",
                        tint = PoliceSuccess,
                        modifier = Modifier
                            .padding(6.dp)
                            .size(20.dp)
                    )
                }
            } else {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFF64748B).copy(alpha = 0.15f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Bloqueada",
                        tint = Color(0xFF94A3B8),
                        modifier = Modifier
                            .padding(6.dp)
                            .size(18.dp)
                    )
                }
            }
        }
    }
}

/**
 * ABA 2: Os 18 Postos e Graduações do Exército Brasileiro com divisas oficiais.
 */
@Composable
private fun AbaPostosDoExercito(
    patenteInfo: PatenteProgressoInfo,
    onSelectPatente: (PatenteExercitoBrasileiro) -> Unit,
    isDarkMode: Boolean
) {
    val hierarquia = PatenteExercitoBrasileiro.hierarquiaOrdenada
    val nivelAtual = patenteInfo.patenteAtual.nivel

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 96.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp)
            .testTag("grid_postos_exercito"),
        contentPadding = PaddingValues(top = 12.dp, bottom = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Destaque da Patente Atual
        item(span = { GridItemSpan(maxLineSpan) }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("quadro_status_atual_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDarkMode) Color(0xFF1E293B) else Color(0xFFF1F5F9)
                ),
                border = BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.7f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    InsigniaMilitarPlatina(
                        patente = patenteInfo.patenteAtual,
                        isConquistada = true,
                        isAtual = true,
                        modifier = Modifier
                            .width(58.dp)
                            .height(86.dp)
                    )

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = PoliceGold.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "PATENTE ATUAL",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = PoliceGold,
                                        fontSize = 9.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }

                            Text(
                                text = patenteInfo.patenteAtual.categoriaMilitar,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFF94A3B8),
                                    fontSize = 10.sp
                                )
                            )
                        }

                        Text(
                            text = patenteInfo.patenteAtual.titulo,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )

                        Text(
                            text = patenteInfo.patenteAtual.descricaoDivisa,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        )

                        if (!patenteInfo.isMaxPatente && patenteInfo.proximaPatente != null) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = PoliceGold.copy(alpha = 0.15f),
                                modifier = Modifier.padding(top = 2.dp)
                            ) {
                                Text(
                                    text = "🎯 Próxima Divisa: ${patenteInfo.proximaPatente.titulo} (ao vencer mais 1 fase com ≥ 70%)",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        fontSize = 10.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Título de Seção
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Todas as 18 Graduações do Exército",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Text(
                    text = "${patenteInfo.fasesVencidasCount} de 17 promoções",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = Color(0xFF94A3B8),
                        fontSize = 11.sp
                    )
                )
            }
        }

        // Grid das 18 Patentes
        items(hierarquia) { p ->
            val isConquistada = p.nivel <= nivelAtual
            val isAtual = p.nivel == nivelAtual

            PatenteItemCard(
                patente = p,
                isConquistada = isConquistada,
                isAtual = isAtual,
                isDarkMode = isDarkMode,
                onClick = { onSelectPatente(p) }
            )
        }
    }
}

/**
 * Card individual de patente na grade militar.
 */
@Composable
private fun PatenteItemCard(
    patente: PatenteExercitoBrasileiro,
    isConquistada: Boolean,
    isAtual: Boolean,
    isDarkMode: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .testTag("patente_card_${patente.name.lowercase()}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                isAtual -> if (isDarkMode) Color(0xFF1E293B) else Color(0xFFFEF3C7)
                isConquistada -> if (isDarkMode) Color(0xFF131D2D) else Color.White
                else -> if (isDarkMode) Color(0xFF0F172A).copy(alpha = 0.5f) else Color(0xFFF1F5F9).copy(alpha = 0.7f)
            }
        ),
        border = BorderStroke(
            width = if (isAtual) 2.dp else (if (isConquistada) 1.dp else 0.5.dp),
            color = when {
                isAtual -> PoliceGold
                isConquistada -> PoliceGold.copy(alpha = 0.4f)
                else -> Color(0xFF475569).copy(alpha = 0.3f)
            }
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            InsigniaMilitarPlatina(
                patente = patente,
                isConquistada = isConquistada,
                isAtual = isAtual,
                modifier = Modifier
                    .width(42.dp)
                    .height(62.dp)
            )

            Text(
                text = patente.titulo,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = if (isAtual) FontWeight.ExtraBold else FontWeight.Medium,
                    color = when {
                        isAtual -> if (isDarkMode) PoliceGoldLight else PoliceGold
                        isConquistada -> MaterialTheme.colorScheme.onSurface
                        else -> Color(0xFF64748B)
                    },
                    fontSize = 11.sp
                ),
                textAlign = TextAlign.Center,
                maxLines = 1
            )

            Text(
                text = if (patente.nivel == 0) "Inicial" else "${patente.fasesNecessarias} fase(s)",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = if (isConquistada) PoliceSuccess else Color(0xFF64748B),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

/**
 * Diálogo de Detalhes da Medalha de Mérito com decreto militar e dicas táticas.
 */
@Composable
private fun MedalhaDetalhesDialog(
    medalha: MedalhaMerito,
    isDarkMode: Boolean,
    onDismiss: () -> Unit
) {
    val metalColor = Color(medalha.grau.corMetalHex)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(text = medalha.iconeSimbolo, fontSize = 28.sp)
                Column {
                    Text(
                        text = medalha.nome,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )
                    Text(
                        text = "${medalha.categoria.titulo} • ${medalha.grau.rotulo}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = metalColor,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (medalha.isConquistada) PoliceSuccess.copy(alpha = 0.15f) else Color(0xFF64748B).copy(alpha = 0.15f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (medalha.isConquistada) "🏆 STATUS: CONQUISTADA" else "🔒 STATUS: EM PROGRESSO",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (medalha.isConquistada) PoliceSuccess else Color(0xFF94A3B8)
                            )
                        )
                        Text(
                            text = "${medalha.progressoAtual} / ${medalha.metaNecessaria} ${medalha.unidadeMedida}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    }
                }

                Text(
                    text = "Decreto de Concessão de Honra:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) PoliceGoldLight else PoliceGold
                    )
                )

                Text(
                    text = medalha.decretoConcessao,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 16.sp
                    )
                )

                Text(
                    text = "Diretriz Tática para o Concurso:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = PoliceBlue
                    )
                )

                Text(
                    text = medalha.orientacaoTatica,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        lineHeight = 15.sp
                    )
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Entendido", color = PoliceGold, fontWeight = FontWeight.Bold)
            }
        }
    )
}

/**
 * Diálogo de Detalhes da Patente Militar.
 */
@Composable
private fun PatenteDetalhesDialog(
    patente: PatenteExercitoBrasileiro,
    patenteInfo: PatenteProgressoInfo,
    isDarkMode: Boolean,
    onDismiss: () -> Unit
) {
    val isConquistada = patente.nivel <= patenteInfo.patenteAtual.nivel
    val isAtual = patente.nivel == patenteInfo.patenteAtual.nivel

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                InsigniaMilitarPlatina(
                    patente = patente,
                    isConquistada = isConquistada,
                    isAtual = isAtual,
                    modifier = Modifier
                        .width(42.dp)
                        .height(64.dp)
                )
                Column {
                    Text(
                        text = patente.titulo,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )
                    Text(
                        text = patente.categoriaMilitar,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF94A3B8)
                        )
                    )
                }
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = when {
                        isAtual -> PoliceGold.copy(alpha = 0.2f)
                        isConquistada -> PoliceSuccess.copy(alpha = 0.2f)
                        else -> Color(0xFF64748B).copy(alpha = 0.15f)
                    }
                ) {
                    Text(
                        text = when {
                            isAtual -> "⭐ SUA PATENTE ATUAL"
                            isConquistada -> "✓ GRADUAÇÃO CONQUISTADA"
                            else -> "🔒 Requer vencer ${patente.fasesNecessarias} fases com ≥ 70%"
                        },
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = when {
                                isAtual -> if (isDarkMode) PoliceGoldLight else PoliceGold
                                isConquistada -> PoliceSuccess
                                else -> Color(0xFF94A3B8)
                            }
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Text(
                    text = "Descrição das Divisas Militares:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) PoliceGoldLight else PoliceGold
                    )
                )

                Text(
                    text = patente.descricaoDivisa,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 16.sp
                    )
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Fechar", color = PoliceGold, fontWeight = FontWeight.Bold)
            }
        }
    )
}
