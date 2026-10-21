package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DisciplineMasteryStats
import com.example.model.Regra70DominioStats
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess

/**
 * Componente principal de acompanhamento de progresso que calcula e exibe
 * a porcentagem de domínio atual do usuário com base na Regra dos 70%.
 */
@Composable
fun DominioRegra70Card(
    stats: Regra70DominioStats,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier,
    onSelectDiscipline: (String) -> Unit = {}
) {
    var showExplanation by rememberSaveable { mutableStateOf(false) }
    var showBreakdown by rememberSaveable { mutableStateOf(false) }

    val masteryFraction = (stats.masteryPercentage / 100f).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = masteryFraction,
        animationSpec = tween(durationMillis = 900),
        label = "mastery_70_progress"
    )

    val isTargetMet = stats.isTargetReached
    val accentStatusColor = when {
        stats.masteryPercentage >= 70 -> PoliceSuccess
        stats.masteryPercentage >= 40 -> PoliceGold
        else -> PoliceBlue
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("regra_70_tracker_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = if (isTargetMet) 1.5.dp else 1.dp,
            color = if (isTargetMet) PoliceSuccess.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header: Tag + Title + Info Action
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
                        shape = RoundedCornerShape(12.dp),
                        color = accentStatusColor.copy(alpha = 0.18f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isTargetMet) Icons.Default.Stars else Icons.AutoMirrored.Filled.TrendingUp,
                                contentDescription = "Ícone Regra dos 70%",
                                tint = accentStatusColor,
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
                                color = PoliceGold.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "REGRA DOS 70%",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.8.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }

                            if (isTargetMet) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = PoliceSuccess.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = "CORTE ATINGIDO",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = PoliceSuccess,
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 0.6.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        Text(
                            text = "Porcentagem de Domínio Atual",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    }
                }

                IconButton(
                    onClick = { showExplanation = !showExplanation },
                    modifier = Modifier
                        .size(40.dp)
                        .testTag("rule_70_info_button")
                ) {
                    Icon(
                        imageVector = if (showExplanation) Icons.Default.Close else Icons.Default.Info,
                        contentDescription = "Entender a Regra dos 70%",
                        tint = if (showExplanation) PoliceGold else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Explicativo da Regra dos 70% (Expandido)
            AnimatedVisibility(
                visible = showExplanation,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Como funciona a Regra dos 70% nas Polícias?",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                        Text(
                            text = "• Em concursos de carreiras policiais (PF, PRF, PC e PM), a nota de corte para as vagas diretas gira historicamente em 70% de aproveitamento líquido.\n" +
                                    "• No sistema de progressão, cada fase exige no mínimo 70% de acertos para liberação da fase seguinte e consolidação do domínio.\n" +
                                    "• Seu Domínio Global reflete a proporção de fases do edital conquistadas com 70% ou mais de aproveitamento.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 18.sp
                            )
                        )
                    }
                }
            }

            // Placar Central de Domínio + Margem Tática
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "${stats.masteryPercentage}%",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontSize = 42.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = accentStatusColor
                            )
                        )
                        Text(
                            text = "DOMÍNIO",
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            ),
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                    }

                    Text(
                        text = "${stats.masteredPhases} de ${stats.totalPhases} fases aprovadas (≥70%)",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }

                // Margem em Relação ao Corte dos 70%
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (stats.isTargetReached) PoliceSuccess.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (stats.isTargetReached) PoliceSuccess.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = "META DE CORTE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 9.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = "70% MÍNIMO",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = PoliceGold
                            )
                        )
                        val statusText = if (stats.masteryPercentage >= 70) {
                            "+${stats.masteryPercentage - 70}% acima do corte"
                        } else {
                            "Faltam ${70 - stats.masteryPercentage}% para o corte"
                        }
                        Text(
                            text = statusText,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                color = if (stats.masteryPercentage >= 70) PoliceSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                }
            }

            // Barra de Progresso Tática com Marcador Fixo de 70%
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(28.dp)
                        .testTag("gauge_progress_track")
                ) {
                    val fullWidth = maxWidth
                    val cutoffOffset = fullWidth * 0.70f

                    // Fundo da barra
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp)
                            .align(Alignment.CenterStart)
                            .clip(RoundedCornerShape(7.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        // Progresso preenchido animado
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction = animatedProgress.coerceAtLeast(0.01f))
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(7.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            PoliceBlue,
                                            Color(0xFF3B82F6),
                                            PoliceGold,
                                            PoliceSuccess
                                        )
                                    )
                                )
                        )
                    }

                    // Marcador visual vertical em exatos 70% (Nota de Corte)
                    Box(
                        modifier = Modifier
                            .offset(x = cutoffOffset - 1.5.dp)
                            .width(3.dp)
                            .height(26.dp)
                            .align(Alignment.CenterStart)
                            .clip(RoundedCornerShape(1.5.dp))
                            .background(if (stats.masteryPercentage >= 70) PoliceSuccess else PoliceGold)
                            .testTag("threshold_marker_70")
                    )

                    // Pin no topo do marcador de 70%
                    Surface(
                        modifier = Modifier
                            .offset(x = cutoffOffset - 10.dp)
                            .align(Alignment.TopStart),
                        shape = RoundedCornerShape(4.dp),
                        color = if (stats.masteryPercentage >= 70) PoliceSuccess else PoliceGold
                    ) {
                        Text(
                            text = "70%",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 9.sp,
                                color = Color.Black,
                                fontWeight = FontWeight.ExtraBold
                            ),
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                }

                // Legendas da régua
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "0% Base",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 10.sp
                        )
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(if (stats.masteryPercentage >= 70) PoliceSuccess else PoliceGold)
                        )
                        Text(
                            text = "Ponto de Corte (70%)",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (stats.masteryPercentage >= 70) PoliceSuccess else PoliceGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        )
                    }

                    Text(
                        text = "100% Elite",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 10.sp
                        )
                    )
                }
            }

            // Diagnóstico Tático Personalizado
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = if (stats.isTargetReached) Icons.Default.CheckCircle else Icons.AutoMirrored.Filled.TrendingUp,
                        contentDescription = null,
                        tint = accentStatusColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = stats.tacticalDiagnostic,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 16.sp
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Grid de 4 Métricas Chave
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MasteryMetricTile(
                    title = "${stats.masteredPhases} / ${stats.totalPhases}",
                    subtitle = "Fases ≥ 70%",
                    icon = Icons.Default.CheckCircle,
                    tint = PoliceSuccess,
                    modifier = Modifier.weight(1f)
                )

                MasteryMetricTile(
                    title = if (stats.hasAttemptedAny) "${stats.averageScoreAttempted}%" else "--",
                    subtitle = "Média de Acertos",
                    icon = Icons.Default.Analytics,
                    tint = PoliceGold,
                    modifier = Modifier.weight(1f)
                )

                MasteryMetricTile(
                    title = "${stats.disciplinesMasteredCount}/${stats.totalDisciplines}",
                    subtitle = "Matérias Aptas",
                    icon = Icons.Default.Shield,
                    tint = Color(0xFF60A5FA),
                    modifier = Modifier.weight(1f)
                )

                MasteryMetricTile(
                    title = stats.tacticalRank.split("•").first().trim(),
                    subtitle = "Patente",
                    icon = Icons.Default.MilitaryTech,
                    tint = Color(0xFFA78BFA),
                    modifier = Modifier.weight(1.1f)
                )
            }

            // Botão para Expandir / Recolher o Domínio Detalhado por Disciplina
            if (stats.disciplinesMastery.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { showBreakdown = !showBreakdown }
                        .testTag("toggle_disciplines_breakdown_button"),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Detalhamento por Disciplina (${stats.disciplinesMastery.size})",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }

                        Icon(
                            imageVector = if (showBreakdown) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = if (showBreakdown) "Recolher disciplinas" else "Ver detalhes por disciplina",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                // Lista de Disciplinas com a Regra dos 70% Aplicada
                AnimatedVisibility(
                    visible = showBreakdown,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        stats.disciplinesMastery.forEach { discStats ->
                            DisciplineMasteryRow(
                                stats = discStats,
                                onClick = { onSelectDiscipline(discStats.disciplineId) }
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Item de métrica individual em formato de card.
 */
@Composable
private fun MasteryMetricTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = subtitle,
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 12.sp
                ),
                maxLines = 1
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 10.sp
                ),
                maxLines = 1
            )
        }
    }
}

/**
 * Linha resumida de disciplina no detalhamento de domínio da Regra dos 70%.
 */
@Composable
fun DisciplineMasteryRow(
    stats: DisciplineMasteryStats,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isMastered = stats.masteryPercentage >= 70
    val progressFraction = (stats.masteryPercentage / 100f).coerceIn(0f, 1f)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .testTag("discipline_breakdown_item_${stats.disciplineId}"),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = BorderStroke(
            1.dp,
            if (isMastered) PoliceSuccess.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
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
                        modifier = Modifier.size(34.dp),
                        shape = RoundedCornerShape(8.dp),
                        color = getDisciplineAccent(stats.iconName).copy(alpha = 0.2f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = getDisciplineIconShared(stats.iconName),
                                contentDescription = stats.title,
                                tint = getDisciplineAccent(stats.iconName),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = stats.title,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            ),
                            maxLines = 1
                        )
                        Text(
                            text = "${stats.masteredPhases} de ${stats.totalPhases} fases com 70%+",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isMastered) PoliceSuccess.copy(alpha = 0.18f) else PoliceGold.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = "${stats.masteryPercentage}%",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isMastered) PoliceSuccess else PoliceGold
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Acessar disciplina",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            // Barra de Progresso com marcador 70%
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            ) {
                val fullW = maxWidth
                val markOffset = fullW * 0.70f

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = progressFraction.coerceAtLeast(0f))
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(3.dp))
                            .background(
                                if (isMastered) PoliceSuccess else getDisciplineAccent(stats.iconName)
                            )
                    )
                }

                // Ponto de corte 70%
                Box(
                    modifier = Modifier
                        .offset(x = markOffset - 1.dp)
                        .width(2.dp)
                        .height(8.dp)
                        .clip(RoundedCornerShape(1.dp))
                        .background(PoliceGold)
                )
            }
        }
    }
}

/**
 * Banner compacto da Regra dos 70% para uso no topo do mapa de fases ou telas secundárias.
 */
@Composable
fun DominioRegra70CompactBanner(
    masteryPercentage: Int,
    masteredPhases: Int,
    totalPhases: Int,
    modifier: Modifier = Modifier,
    disciplineTitle: String? = null
) {
    val isTargetMet = masteryPercentage >= 70

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("compact_rule_70_banner"),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (isTargetMet) PoliceSuccess.copy(alpha = 0.5f) else PoliceGold.copy(alpha = 0.35f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    modifier = Modifier.size(32.dp),
                    shape = CircleShape,
                    color = if (isTargetMet) PoliceSuccess.copy(alpha = 0.2f) else PoliceGold.copy(alpha = 0.2f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (isTargetMet) Icons.Default.CheckCircle else Icons.Default.LockOpen,
                            contentDescription = null,
                            tint = if (isTargetMet) PoliceSuccess else PoliceGold,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Column {
                    Text(
                        text = if (disciplineTitle != null) "Domínio em $disciplineTitle" else "Regra dos 70% • Domínio",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )
                    Text(
                        text = "$masteredPhases de $totalPhases fases com nota ≥ 70%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isTargetMet) PoliceSuccess.copy(alpha = 0.15f) else PoliceGold.copy(alpha = 0.15f)
            ) {
                Text(
                    text = "$masteryPercentage%",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isTargetMet) PoliceSuccess else PoliceGold
                    ),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

/**
 * Utilitários compartilhados para mapear ícones e cores de disciplinas.
 */
fun getDisciplineIconShared(iconName: String): ImageVector {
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

fun getDisciplineAccent(iconName: String): Color {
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
