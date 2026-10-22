package com.example.ui.components

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalSurface
import com.example.ui.theme.TacticalSurfaceVariant
import kotlinx.coroutines.delay
import java.util.Locale

enum class PomodoroMode(val label: String, val minutes: Int, val isBreak: Boolean) {
    FOCUS_25("Foco (25 min)", 25, false),
    SPRINT_15("Sprint (15 min)", 15, false),
    SHORT_BREAK("Pausa Curta (5 min)", 5, true),
    LONG_BREAK("Pausa Longa (15 min)", 15, true)
}

/**
 * Widget Tático de Pomodoro integrado à tela de resolução de questões.
 * Permite ao candidato manter o foco cronometrado por blocos de estudo
 * com pausas estruturadas, contagem de ciclos concluídos e alerta tático.
 */
@Composable
fun PomodoroTimerWidget(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    var currentMode by rememberSaveable { mutableStateOf(PomodoroMode.FOCUS_25) }
    var remainingSeconds by rememberSaveable { mutableIntStateOf(currentMode.minutes * 60) }
    var isRunning by rememberSaveable { mutableStateOf(false) }
    var completedCycles by rememberSaveable { mutableIntStateOf(0) }
    var isExpanded by rememberSaveable { mutableStateOf(false) }
    var showCompletionDialog by remember { mutableStateOf(false) }
    var finishedModeName by remember { mutableStateOf("") }

    val totalSeconds = currentMode.minutes * 60
    val progressFraction = if (totalSeconds > 0) {
        ((totalSeconds - remainingSeconds).toFloat() / totalSeconds.toFloat()).coerceIn(0f, 1f)
    } else 0f

    val animatedProgress by animateFloatAsState(
        targetValue = progressFraction,
        label = "pomodoro_progress"
    )

    // Efeito de contagem regressiva
    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
            if (remainingSeconds <= 0) {
                isRunning = false
                vibrateDevice(context)
                finishedModeName = currentMode.label
                if (!currentMode.isBreak) {
                    completedCycles += 1
                    com.example.data.MedalhasManager.getInstance(context).recordPomodoroBlockCompleted()
                }
                showCompletionDialog = true
            }
        }
    }

    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val formattedTime = String.format(Locale.ROOT, "%02d:%02d", minutes, seconds)

    val modeColor by animateColorAsState(
        targetValue = if (currentMode.isBreak) PoliceSuccess else PoliceGold,
        label = "mode_color"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("pomodoro_timer_widget"),
        shape = RoundedCornerShape(14.dp),
        color = TacticalSurfaceVariant.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, TacticalBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            // Barra Principal Compacta do Pomodoro
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Título e Ícone do Modo Atual
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.clickable { isExpanded = !isExpanded }
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = modeColor.copy(alpha = 0.2f),
                        border = BorderStroke(0.8.dp, modeColor.copy(alpha = 0.4f)),
                        modifier = Modifier.size(30.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (currentMode.isBreak) Icons.Default.Coffee else Icons.Default.Timer,
                                contentDescription = null,
                                tint = modeColor,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (currentMode.isBreak) "PAUSA POMODORO" else "BLOCO POMODORO",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    color = modeColor
                                )
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = if (isExpanded) "Recolher opções" else "Expandir opções",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(14.dp)
                            )
                        }

                        Text(
                            text = if (isRunning) "Em andamento..." else "Pausado",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }

                // Tempo Restante e Controles (Play/Pause/Reset)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Badge de ciclos cumpridos
                    if (completedCycles > 0) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFFF97316).copy(alpha = 0.2f),
                            border = BorderStroke(0.8.dp, Color(0xFFF97316).copy(alpha = 0.4f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = Color(0xFFF97316),
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = "$completedCycles",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFFF97316),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }

                    // Contador Digital MM:SS
                    Text(
                        text = formattedTime,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = modeColor,
                            letterSpacing = 1.sp
                        ),
                        modifier = Modifier.testTag("pomodoro_time_display")
                    )

                    // Botão Iniciar / Pausar
                    IconButton(
                        onClick = { isRunning = !isRunning },
                        modifier = Modifier
                            .size(34.dp)
                            .testTag("pomodoro_toggle_button")
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = modeColor,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = if (isRunning) "Pausar Pomodoro" else "Iniciar Pomodoro",
                                    tint = Color.Black,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    // Botão Reiniciar
                    IconButton(
                        onClick = {
                            isRunning = false
                            remainingSeconds = currentMode.minutes * 60
                        },
                        modifier = Modifier
                            .size(28.dp)
                            .testTag("pomodoro_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.RestartAlt,
                            contentDescription = "Reiniciar bloco atual",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Barra de Progresso Fina do Bloco
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = modeColor,
                trackColor = TacticalBorder
            )

            // Painel Expansível de Opções de Bloco
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Configurar Bloco de Estudo:",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        PomodoroMode.entries.forEach { mode ->
                            val isSelected = currentMode == mode
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    currentMode = mode
                                    remainingSeconds = mode.minutes * 60
                                    isRunning = false
                                    isExpanded = false
                                },
                                label = {
                                    Text(
                                        text = mode.label,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 10.sp,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                        )
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = if (mode.isBreak) PoliceSuccess.copy(alpha = 0.25f) else PoliceGold.copy(alpha = 0.25f),
                                    selectedLabelColor = if (mode.isBreak) PoliceSuccess else PoliceGold
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    borderColor = TacticalBorder,
                                    selectedBorderColor = if (mode.isBreak) PoliceSuccess else PoliceGold,
                                    enabled = true,
                                    selected = isSelected
                                ),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }

    // Alerta de Fim de Bloco Pomodoro
    if (showCompletionDialog) {
        val wasBreak = currentMode.isBreak
        AlertDialog(
            onDismissRequest = { showCompletionDialog = false },
            icon = {
                Icon(
                    imageVector = if (wasBreak) Icons.Default.Coffee else Icons.Default.LocalFireDepartment,
                    contentDescription = null,
                    tint = if (wasBreak) PoliceSuccess else Color(0xFFF97316),
                    modifier = Modifier.size(36.dp)
                )
            },
            title = {
                Text(
                    text = if (wasBreak) "Descanso Concluído!" else "Bloco de Foco Concluído!",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            text = {
                Text(
                    text = if (wasBreak) {
                        "Sua pausa acabou! Você está revigorado para o próximo bloco de questões policiais."
                    } else {
                        "Excelente disciplina tática! Você completou o bloco de estudo. Descanse 5 minutos para oxigenar a mente ou continue focado."
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showCompletionDialog = false
                        if (!wasBreak) {
                            // Alterna para pausa curta
                            currentMode = PomodoroMode.SHORT_BREAK
                            remainingSeconds = PomodoroMode.SHORT_BREAK.minutes * 60
                            isRunning = true
                        } else {
                            // Alterna para foco
                            currentMode = PomodoroMode.FOCUS_25
                            remainingSeconds = PomodoroMode.FOCUS_25.minutes * 60
                            isRunning = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!wasBreak) PoliceSuccess else PoliceGold,
                        contentColor = Color.Black
                    )
                ) {
                    Text(
                        text = if (!wasBreak) "Iniciar Pausa (5 min)" else "Iniciar Foco (25 min)",
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = {
                        showCompletionDialog = false
                        remainingSeconds = currentMode.minutes * 60
                        isRunning = false
                    }
                ) {
                    Text("Fechar")
                }
            }
        )
    }
}

private fun vibrateDevice(context: Context) {
    try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            val vibrator = vibratorManager?.defaultVibrator
            vibrator?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 300, 200, 400), -1))
        } else {
            @Suppress("DEPRECATION")
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 300, 200, 400), -1))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(longArrayOf(0, 300, 200, 400), -1)
            }
        }
    } catch (_: Exception) {
        // Fallback silencioso se o dispositivo não tiver motor de vibração
    }
}
