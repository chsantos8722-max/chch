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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.example.model.CheckInDayStatus
import com.example.model.DailyCheckInState
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess

/**
 * Card completo de Check-in Diário e Sequência de Estudo (Streak) na Tela Principal.
 * Recompensa o usuário com XP extra para sua patente caso estude pelo menos 15 minutos
 * em dias consecutivos.
 */
@Composable
fun DailyCheckInCard(
    state: DailyCheckInState,
    isDarkMode: Boolean,
    onToggleTimer: () -> Unit,
    onComplete15Minutes: () -> Unit,
    onPerformCheckIn: () -> Unit,
    modifier: Modifier = Modifier,
    onClose: (() -> Unit)? = null
) {
    var isExpanded by remember { mutableStateOf(false) }

    val animatedProgress by animateFloatAsState(
        targetValue = state.progressFraction,
        animationSpec = tween(durationMillis = 600),
        label = "study_time_progress"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("daily_check_in_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (state.isCheckedInToday) PoliceSuccess.copy(alpha = 0.5f)
            else if (state.isGoalCompleted) PoliceGold.copy(alpha = 0.8f)
            else PoliceGold.copy(alpha = 0.35f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Linha Principal Superior: Título, Ícone de Fogo e Badges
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
                        modifier = Modifier.size(38.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFFF97316).copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, Color(0xFFF97316).copy(alpha = 0.45f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = "Sequência Diária",
                                tint = Color(0xFFF97316),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Check-in Diário",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            )
                            if (state.isCheckedInToday) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = PoliceSuccess.copy(alpha = 0.18f)
                                ) {
                                    Text(
                                        text = "FEITO HOJE",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = PoliceSuccess,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 9.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        Text(
                            text = "Meta: 15 min de estudo consecutivo",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                // Badges da Sequência e XP
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFF97316).copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, Color(0xFFF97316).copy(alpha = 0.5f)),
                        modifier = Modifier.testTag("checkin_streak_badge")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = null,
                                tint = Color(0xFFF97316),
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "${state.consecutiveDays}d",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFF97316),
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PoliceGold.copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f)),
                        modifier = Modifier.testTag("checkin_xp_badge")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = "+${state.totalPatenteXp} XP",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }

                    if (onClose != null) {
                        IconButton(
                            onClick = onClose,
                            modifier = Modifier
                                .size(32.dp)
                                .testTag("close_checkin_card_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Ocultar Check-in por hoje",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Barra de Progresso dos 15 minutos de estudo
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (state.isGoalCompleted) "🎯 15 minutos cumpridos!" else "Tempo de estudo hoje:",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (state.isGoalCompleted) PoliceSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = if (state.isGoalCompleted) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 11.sp
                        )
                    )
                    Text(
                        text = "${state.formattedTodayStudyTime} / 15:00 (${state.progressPercent}%)",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (state.isGoalCompleted) PoliceSuccess else PoliceGold,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        ),
                        modifier = Modifier.testTag("checkin_study_progress_text")
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .testTag("checkin_study_progress_bar")
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = animatedProgress.coerceAtLeast(0.02f))
                            .fillMaxSize()
                            .clip(RoundedCornerShape(4.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = if (state.isGoalCompleted) listOf(PoliceSuccess, Color(0xFF10B981))
                                    else listOf(PoliceBlue, PoliceGold)
                                )
                            )
                    )
                }
            }

            // Calendário dos 7 Dias da Semana (Streaks)
            if (state.weekDays.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    state.weekDays.forEach { day ->
                        DayCircleItem(day = day, isDarkMode = isDarkMode)
                    }
                }
            }

            // Botão Principal de Check-in
            if (state.isCheckedInToday) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("checkin_completed_banner"),
                    shape = RoundedCornerShape(10.dp),
                    color = PoliceSuccess.copy(alpha = 0.15f),
                    border = BorderStroke(1.dp, PoliceSuccess.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = PoliceSuccess,
                            modifier = Modifier.size(18.dp)
                        )
                        Column {
                            Text(
                                text = "Check-in de hoje concluído! (+${state.nextXpReward} XP aplicados)",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PoliceSuccess
                                )
                            )
                            Text(
                                text = "Mantenha a sequência amanhã para ganhar mais XP!",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
                }
            } else {
                Button(
                    onClick = onPerformCheckIn,
                    enabled = state.isGoalCompleted,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PoliceGold,
                        contentColor = Color(0xFF0F172A),
                        disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .testTag("claim_checkin_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (state.isGoalCompleted) Icons.Default.MilitaryTech else Icons.Default.Speed,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (state.isGoalCompleted) "FAZER CHECK-IN DIÁRIO (+${state.nextXpReward} XP)"
                            else "ESTUDE MAIS ${state.formattedRemainingTime} PARA CHECK-IN",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }

            // Linha com Ações Táticas Rápidas: Cronômetro e Botão de Sessão 15min
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Alternar Cronômetro Tático
                OutlinedButton(
                    onClick = onToggleTimer,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (state.isTimerRunning) PoliceSuccess else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                    ),
                    modifier = Modifier
                        .height(34.dp)
                        .testTag("toggle_study_timer_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = if (state.isTimerRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = if (state.isTimerRunning) PoliceSuccess else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = if (state.isTimerRunning) "Pausar Estudo" else "Cronômetro Tático",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = if (state.isTimerRunning) PoliceSuccess else MaterialTheme.colorScheme.onSurface,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                // Atalho Rápido para simular/concluir a sessão de 15 minutos
                if (!state.isGoalCompleted) {
                    OutlinedButton(
                        onClick = onComplete15Minutes,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .height(34.dp)
                            .testTag("complete_15min_button")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "Completar 15 min",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }
                }

                // Botão de expandir detalhes e regras do XP da patente
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable { isExpanded = !isExpanded }
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = if (isExpanded) "Ocultar regras" else "Ver regras",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceBlue,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 11.sp
                        )
                    )
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = PoliceBlue,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            // Explicação expandida das regras do Check-in e Patente
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Regras do Check-in Diário & XP Militar:",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = "• Estude ao menos 15 minutos em questões, simulados ou no Vade Mecum para validar o check-in do dia.\n" +
                                    "• Dias consecutivos aumentam sua sequência (Streak 🔥) e garantem bônus progressivos de XP.\n" +
                                    "• Recompensa: 100 XP base + 25 XP por dia consecutivo adicional (até 250 XP/dia).\n" +
                                    "• O XP acumulado é vinculado à sua Patente Militar, fortalecendo seu histórico tático.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 16.sp,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

/**
 * Item circular representando um dia da semana no rastreador de frequência.
 */
@Composable
private fun DayCircleItem(
    day: CheckInDayStatus,
    isDarkMode: Boolean
) {
    val bgColor = when {
        day.isCompleted -> PoliceSuccess
        day.isToday -> PoliceGold.copy(alpha = 0.25f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    val borderColor = when {
        day.isCompleted -> PoliceSuccess
        day.isToday -> PoliceGold
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = day.dayName,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (day.isToday) FontWeight.Bold else FontWeight.Normal,
                color = if (day.isToday) PoliceGold else MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 10.sp
            )
        )

        Surface(
            modifier = Modifier.size(28.dp),
            shape = CircleShape,
            color = bgColor,
            border = BorderStroke(1.dp, borderColor)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                if (day.isCompleted) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Concluído",
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                } else if (day.isToday) {
                    Icon(
                        imageVector = Icons.Default.LocalFireDepartment,
                        contentDescription = "Hoje",
                        tint = Color(0xFFF97316),
                        modifier = Modifier.size(15.dp)
                    )
                } else {
                    Text(
                        text = "${day.dayNumber}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    }
}
