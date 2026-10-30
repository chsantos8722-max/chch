package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.ViewAgenda
import androidx.compose.material.icons.filled.ViewCarousel
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess

/**
 * Item estruturado com métricas de conclusão para cada módulo / disciplina de estudo.
 */
data class ModuleProgressItem(
    val discipline: DisciplineEntity,
    val phases: List<PhaseEntity>,
    val totalPhases: Int,
    val completedPhases: Int,
    val unlockedPhases: Int,
    val completionPercentage: Int,
    val averageScorePercent: Int,
    val isMastered: Boolean,
    val is70Met: Boolean,
    val statusLabel: String,
    val badgeLabel: String,
    val badgeColor: Color
)

/**
 * Componente Visual Progress Tracker: Exibe em tempo real o percentual de conclusão
 * de cada módulo de estudo, permitindo visualização comparativa e ágil do progresso na preparação.
 */
@Composable
fun ModuleProgressTrackerCard(
    disciplines: List<DisciplineEntity>,
    phasesByDiscipline: Map<String, List<PhaseEntity>>,
    isDarkMode: Boolean,
    onSelectDiscipline: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by rememberSaveable { mutableStateOf(true) }
    var selectedFilter by rememberSaveable { mutableStateOf(ProgressFilter.ALL) }
    var isCarouselView by rememberSaveable { mutableStateOf(true) }

    // Constrói a lista ordenada de módulos com estatísticas de progresso
    val moduleItems = remember(disciplines, phasesByDiscipline) {
        disciplines.map { disc ->
            val phases = phasesByDiscipline[disc.disciplineId] ?: emptyList()
            val total = phases.size
            val completed = phases.count { it.completed }
            val unlocked = phases.count { it.isUnlocked }
            val pct = if (total > 0) {
                ((completed.toDouble() / total.toDouble()) * 100).toInt().coerceIn(0, 100)
            } else 0
            val attempted = phases.filter { it.bestScorePercent > 0 || it.completed }
            val avg = if (attempted.isNotEmpty()) {
                attempted.map { it.bestScorePercent }.average().toInt()
            } else 0
            val mastered = total > 0 && completed == total
            val met70 = pct >= 70 || (total > 0 && phases.count { it.completed || it.bestScorePercent >= 70 }.toDouble() / total.toDouble() >= 0.70)
            val statusLabel = when {
                mastered -> "100% Concluído"
                met70 -> "Domínio 70% Atingido"
                pct > 0 -> "Em Andamento ($pct%)"
                else -> "Não Iniciado (0%)"
            }
            val (badgeText, badgeColor) = getModulePriorityBadge(disc.disciplineId)

            ModuleProgressItem(
                discipline = disc,
                phases = phases,
                totalPhases = total,
                completedPhases = completed,
                unlockedPhases = unlocked,
                completionPercentage = pct,
                averageScorePercent = avg,
                isMastered = mastered,
                is70Met = met70,
                statusLabel = statusLabel,
                badgeLabel = badgeText,
                badgeColor = badgeColor
            )
        }
    }

    val totalModules = moduleItems.size
    val totalPhases = moduleItems.sumOf { it.totalPhases }
    val totalCompletedPhases = moduleItems.sumOf { it.completedPhases }
    val overallPercentage = if (totalPhases > 0) {
        ((totalCompletedPhases.toDouble() / totalPhases.toDouble()) * 100).toInt().coerceIn(0, 100)
    } else 0

    val animatedOverallProgress by animateFloatAsState(
        targetValue = overallPercentage / 100f,
        animationSpec = tween(durationMillis = 800),
        label = "overall_progress_anim"
    )

    val filteredItems = remember(moduleItems, selectedFilter) {
        when (selectedFilter) {
            ProgressFilter.ALL -> moduleItems
            ProgressFilter.IN_PROGRESS -> moduleItems.filter { it.completionPercentage in 1..99 }
            ProgressFilter.MASTERED -> moduleItems.filter { it.is70Met || it.isMastered }
            ProgressFilter.NOT_STARTED -> moduleItems.filter { it.completionPercentage == 0 }
        }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("module_visual_progress_tracker_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            1.dp,
            if (overallPercentage >= 70) PoliceSuccess.copy(alpha = 0.6f) else PoliceGold.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header: Título, Subtítulo e Botões de Controle
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        modifier = Modifier.size(42.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = PoliceGold.copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.4f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Analytics,
                                contentDescription = "Visual Progress Tracker",
                                tint = PoliceGold,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = PoliceGold.copy(alpha = 0.18f)
                            ) {
                                Text(
                                    text = "TRACKER VISUAL",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.8.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }

                            if (overallPercentage >= 70) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = PoliceSuccess.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = "META EDITAL 70%+",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = PoliceSuccess,
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 0.5.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        Text(
                            text = "Progresso por Módulo de Estudo",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Alternador de Visualização (Carrossel vs Lista)
                    IconButton(
                        onClick = { isCarouselView = !isCarouselView },
                        modifier = Modifier
                            .size(36.dp)
                            .testTag("toggle_view_mode_button")
                    ) {
                        Icon(
                            imageVector = if (isCarouselView) Icons.Default.ViewAgenda else Icons.Default.ViewCarousel,
                            contentDescription = if (isCarouselView) "Mudar para Lista" else "Mudar para Carrossel",
                            tint = PoliceGold,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    // Botão Expandir / Recolher
                    IconButton(
                        onClick = { isExpanded = !isExpanded },
                        modifier = Modifier
                            .size(36.dp)
                            .testTag("toggle_tracker_expansion_button")
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = if (isExpanded) "Recolher Tracker" else "Expandir Tracker",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            // Barra Global Consolidada com porcentagem em destaque
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Conclusão Geral do Preparatório:",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                            Text(
                                text = "$overallPercentage%",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (overallPercentage >= 70) PoliceSuccess else PoliceGold
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        // Barra de Progresso com Gradiente
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(fraction = animatedOverallProgress.coerceAtLeast(0.01f))
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                PoliceBlue,
                                                PoliceGold,
                                                PoliceSuccess
                                            )
                                        )
                                    )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    // Estatística rápida de fases
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PoliceGold.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = "$totalCompletedPhases / $totalPhases fases",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Conteúdo Expansível (Carrossel ou Lista Detalhada de Módulos)
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Filtros Rápidos (Chips)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ProgressFilterChip(
                            label = "Todos ($totalModules)",
                            selected = selectedFilter == ProgressFilter.ALL,
                            onClick = { selectedFilter = ProgressFilter.ALL }
                        )
                        ProgressFilterChip(
                            label = "Em Andamento (${moduleItems.count { it.completionPercentage in 1..99 }})",
                            selected = selectedFilter == ProgressFilter.IN_PROGRESS,
                            onClick = { selectedFilter = ProgressFilter.IN_PROGRESS }
                        )
                        ProgressFilterChip(
                            label = "Dominados ≥70% (${moduleItems.count { it.is70Met || it.isMastered }})",
                            selected = selectedFilter == ProgressFilter.MASTERED,
                            onClick = { selectedFilter = ProgressFilter.MASTERED }
                        )
                        ProgressFilterChip(
                            label = "0% (${moduleItems.count { it.completionPercentage == 0 }})",
                            selected = selectedFilter == ProgressFilter.NOT_STARTED,
                            onClick = { selectedFilter = ProgressFilter.NOT_STARTED }
                        )
                    }

                    if (filteredItems.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Nenhum módulo encontrado neste filtro.",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    } else if (isCarouselView) {
                        // Visualização em Carrossel Horizontal
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(horizontal = 2.dp, vertical = 4.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("modules_progress_carousel")
                        ) {
                            items(filteredItems, key = { it.discipline.disciplineId }) { item ->
                                ModuleProgressGaugeCard(
                                    item = item,
                                    isDarkMode = isDarkMode,
                                    onClick = { onSelectDiscipline(item.discipline.disciplineId) }
                                )
                            }
                        }
                    } else {
                        // Visualização em Linhas Detalhadas Verticais
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            filteredItems.forEach { item ->
                                ModuleProgressDetailedRow(
                                    item = item,
                                    isDarkMode = isDarkMode,
                                    onClick = { onSelectDiscipline(item.discipline.disciplineId) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Card Individual em Formato de Medidor / Gauge para o Carrossel do Tracker.
 */
@Composable
private fun ModuleProgressGaugeCard(
    item: ModuleProgressItem,
    isDarkMode: Boolean,
    onClick: () -> Unit
) {
    val isPortuguês = item.discipline.disciplineId == "lingua_portuguesa"
    val progressFraction = (item.completionPercentage / 100f).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = progressFraction,
        animationSpec = tween(durationMillis = 600),
        label = "module_card_progress_anim"
    )

    val progressColor = when {
        item.isMastered -> PoliceSuccess
        item.completionPercentage >= 70 -> PoliceSuccess
        item.completionPercentage > 0 -> PoliceGold
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
    }

    val cardBorder = when {
        item.isMastered -> BorderStroke(1.5.dp, PoliceSuccess.copy(alpha = 0.8f))
        isPortuguês -> BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.8f))
        item.completionPercentage > 0 -> BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
        else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
    }

    val containerColor = if (isPortuguês) {
        if (isDarkMode) Color(0xFF221A0E) else Color(0xFFFFFBEB)
    } else {
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
    }

    Surface(
        modifier = Modifier
            .width(180.dp)
            .defaultMinSize(minHeight = 190.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("module_gauge_${item.discipline.disciplineId}"),
        shape = RoundedCornerShape(16.dp),
        color = containerColor,
        border = cardBorder
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Priority Tag
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = item.badgeColor.copy(alpha = 0.15f),
                border = BorderStroke(1.dp, item.badgeColor.copy(alpha = 0.35f))
            ) {
                Text(
                    text = item.badgeLabel,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = item.badgeColor,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 9.sp
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Circular Progress Gauge
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(76.dp)
            ) {
                // Background Track
                CircularProgressIndicator(
                    progress = { 1f },
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
                    strokeWidth = 7.dp,
                    strokeCap = StrokeCap.Round
                )
                // Active Progress Arc
                CircularProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier.fillMaxSize(),
                    color = progressColor,
                    strokeWidth = 7.dp,
                    strokeCap = StrokeCap.Round
                )

                // Central Percentage
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${item.completionPercentage}%",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = if (item.isMastered || item.completionPercentage >= 70) PoliceSuccess else MaterialTheme.colorScheme.onSurface
                        )
                    )
                    Text(
                        text = "concluído",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 9.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Module Title
            Text(
                text = item.discipline.title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            // Quantities: completed / total phases
            Text(
                text = "${item.completedPhases} de ${item.totalPhases} fases",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp
                )
            )

            // Status Pill
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = progressColor.copy(alpha = 0.15f)
            ) {
                Text(
                    text = when {
                        item.isMastered -> "100% DOMINADO"
                        item.completionPercentage >= 70 -> "70%+ ATINGIDO"
                        item.completionPercentage > 0 -> "EM ANDAMENTO"
                        else -> "NÃO INICIADO"
                    },
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = progressColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 9.sp
                    ),
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
    }
}

/**
 * Linha detalhada de progresso do módulo (visão vertical).
 */
@Composable
private fun ModuleProgressDetailedRow(
    item: ModuleProgressItem,
    isDarkMode: Boolean,
    onClick: () -> Unit
) {
    val isPortuguês = item.discipline.disciplineId == "lingua_portuguesa"
    val progressFraction = (item.completionPercentage / 100f).coerceIn(0f, 1f)
    val progressColor = when {
        item.isMastered || item.completionPercentage >= 70 -> PoliceSuccess
        item.completionPercentage > 0 -> PoliceGold
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 60.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag("module_row_${item.discipline.disciplineId}"),
        shape = RoundedCornerShape(12.dp),
        color = if (isPortuguês) {
            if (isDarkMode) Color(0xFF221A0E) else Color(0xFFFFFBEB)
        } else {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
        },
        border = BorderStroke(
            1.dp,
            if (item.isMastered) PoliceSuccess.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Icon
            Surface(
                modifier = Modifier.size(36.dp),
                shape = RoundedCornerShape(10.dp),
                color = getModuleAccentColor(item.discipline.iconName).copy(alpha = 0.16f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = getModuleIcon(item.discipline.iconName),
                        contentDescription = null,
                        tint = getModuleAccentColor(item.discipline.iconName),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Info + Progress Bar
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item.discipline.title,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Text(
                        text = "${item.completionPercentage}%",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = progressColor
                        )
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Progress Bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = progressFraction.coerceAtLeast(0f))
                            .fillMaxSize()
                            .clip(RoundedCornerShape(3.dp))
                            .background(progressColor)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${item.completedPhases} de ${item.totalPhases} fases concluídas",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    Text(
                        text = item.statusLabel,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            color = progressColor,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }

            // Forward Arrow
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Abrir módulo",
                tint = progressColor,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
private fun ProgressFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (selected) PoliceGold.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = BorderStroke(
            1.dp,
            if (selected) PoliceGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
        ),
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = if (selected) PoliceGold else MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp
            ),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

enum class ProgressFilter {
    ALL,
    IN_PROGRESS,
    MASTERED,
    NOT_STARTED
}

internal fun getModulePriorityBadge(disciplineId: String): Pair<String, Color> {
    return when (disciplineId) {
        "lingua_portuguesa" -> Pair("⭐ #01 • PESO MÁXIMO", PoliceGold)
        "direito_penal" -> Pair("#02 • NÚCLEO PENAL", Color(0xFFEF4444))
        "direito_processual_penal" -> Pair("#03 • PROCEDIMENTO", Color(0xFF3B82F6))
        "direito_constitucional" -> Pair("#04 • DIR. FUNDAMENTAIS", Color(0xFF10B981))
        "direito_administrativo" -> Pair("#05 • REGIME JURÍDICO", Color(0xFFF59E0B))
        "legislacao_extravagante" -> Pair("#06 • LEIS ESPECIAIS", Color(0xFF8B5CF6))
        "informatica" -> Pair("#07 • TI & INTELIGÊNCIA", Color(0xFF38BDF8))
        "raciocinio_logico" -> Pair("#08 • RACIOCÍNIO ANALÍTICO", Color(0xFFEC4899))
        "estatistica" -> Pair("#09 • ANÁLISE DE DADOS", Color(0xFF14B8A6))
        "contabilidade" -> Pair("#10 • GESTÃO & CONTAS", Color(0xFFA855F7))
        "atualidades" -> Pair("#11 • SEGURANÇA & BRASIL", Color(0xFFF97316))
        else -> Pair("MÓDULO", PoliceGold)
    }
}

internal fun getModuleIcon(iconName: String): ImageVector {
    return when (iconName) {
        "gavel" -> Icons.Default.Gavel
        "shield" -> Icons.Default.Shield
        "account_balance" -> Icons.Default.AccountBalance
        "business_center" -> Icons.Default.BusinessCenter
        "menu_book" -> Icons.AutoMirrored.Filled.MenuBook
        "auto_stories" -> Icons.Default.AutoStories
        "computer" -> Icons.Default.Computer
        "psychology" -> Icons.Default.Psychology
        "analytics" -> Icons.Default.Analytics
        "receipt_long" -> Icons.AutoMirrored.Filled.ReceiptLong
        "public" -> Icons.Default.Public
        else -> Icons.Default.Security
    }
}

internal fun getModuleAccentColor(iconName: String): Color {
    return when (iconName) {
        "gavel" -> Color(0xFFEF4444)
        "shield" -> Color(0xFF3B82F6)
        "account_balance" -> Color(0xFF10B981)
        "business_center" -> Color(0xFFF59E0B)
        "menu_book" -> Color(0xFF8B5CF6)
        "auto_stories" -> Color(0xFF06B6D4)
        "computer" -> Color(0xFF38BDF8)
        "psychology" -> Color(0xFFEC4899)
        "analytics" -> Color(0xFF14B8A6)
        "receipt_long" -> Color(0xFFA855F7)
        else -> PoliceGold
    }
}
