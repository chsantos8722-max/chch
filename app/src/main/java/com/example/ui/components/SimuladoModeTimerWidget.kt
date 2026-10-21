package com.example.ui.components

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalSurfaceVariant
import kotlinx.coroutines.delay
import java.util.Locale

enum class SimuladoPreset(val label: String, val minutes: Int) {
    BLITZ_15("Blitz (15 min)", 15),
    PADRAO_25("Padrão (25 min)", 25),
    CEBRASPE_40("Cebraspe (40 min)", 40),
    PROVA_60("Oficial (60 min)", 60)
}

/**
 * Widget do Modo Simulado Realista:
 * Bloqueia a interface assim que o tempo limite da prova é atingido e
 * força o envio das respostas para avaliação de nota.
 */
@Composable
fun SimuladoModeTimerWidget(
    totalQuestions: Int,
    onTimeExpiredForceSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // Preset inicial baseado na quantidade de questões (aprox. 1.5 a 2 min por questão)
    val defaultPreset = remember(totalQuestions) {
        when {
            totalQuestions <= 10 -> SimuladoPreset.BLITZ_15
            totalQuestions <= 20 -> SimuladoPreset.PADRAO_25
            totalQuestions <= 30 -> SimuladoPreset.CEBRASPE_40
            else -> SimuladoPreset.PROVA_60
        }
    }

    var selectedPreset by rememberSaveable { mutableStateOf(defaultPreset) }
    var remainingSeconds by rememberSaveable { mutableIntStateOf(selectedPreset.minutes * 60) }
    var isRunning by rememberSaveable { mutableStateOf(true) } // Começa rodando no simulado
    var isTimeExpired by rememberSaveable { mutableStateOf(false) }
    var showExpiredDialog by remember { mutableStateOf(false) }
    var isExpanded by rememberSaveable { mutableStateOf(false) }

    val totalSeconds = selectedPreset.minutes * 60
    val progressFraction = if (totalSeconds > 0) {
        (remainingSeconds.toFloat() / totalSeconds.toFloat()).coerceIn(0f, 1f)
    } else 0f

    val isUrgent = remainingSeconds <= 180 // Menos de 3 minutos
    val isCritical = remainingSeconds <= 60 // Menos de 1 minuto

    // Animação de pulsação para os últimos segundos
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_alpha"
    )

    val timerColor by animateColorAsState(
        targetValue = when {
            isCritical -> PoliceError
            isUrgent -> Color(0xFFF97316)
            else -> PoliceGold
        },
        label = "timer_color"
    )

    // Contagem Regressiva do Simulado
    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
            if (remainingSeconds <= 0) {
                isRunning = false
                isTimeExpired = true
                showExpiredDialog = true
                vibrateDeviceUrgent(context)
            }
        }
    }

    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val formattedTime = String.format(Locale.ROOT, "%02d:%02d", minutes, seconds)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("simulado_timer_widget"),
        shape = RoundedCornerShape(14.dp),
        color = if (isCritical) PoliceError.copy(alpha = 0.15f) else TacticalSurfaceVariant.copy(alpha = 0.85f),
        border = BorderStroke(
            width = if (isCritical) 1.5.dp else 1.dp,
            color = if (isCritical) PoliceError.copy(alpha = pulseAlpha) else TacticalBorder
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Indicador de Modo Simulado
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.clickable { isExpanded = !isExpanded }
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = timerColor.copy(alpha = 0.2f),
                        border = BorderStroke(0.8.dp, timerColor.copy(alpha = 0.5f)),
                        modifier = Modifier.size(30.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isUrgent) Icons.Default.Warning else Icons.Default.HourglassBottom,
                                contentDescription = null,
                                tint = timerColor,
                                modifier = Modifier
                                    .size(16.dp)
                                    .alpha(if (isCritical) pulseAlpha else 1f)
                            )
                        }
                    }

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (isUrgent) "🚨 TEMPO CRÍTICO!" else "SIMULADO CRONOMETRADO",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 10.sp,
                                    color = timerColor
                                )
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(14.dp)
                            )
                        }

                        Text(
                            text = if (isTimeExpired) "Tempo encerrado!" else "Bloqueio automático ao zerar",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }

                // Display do Timer Regressivo e Controles
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Contagem Regressiva MM:SS
                    Text(
                        text = formattedTime,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Black,
                            color = timerColor,
                            letterSpacing = 1.sp
                        ),
                        modifier = Modifier
                            .testTag("simulado_time_display")
                            .alpha(if (isCritical) pulseAlpha else 1f)
                    )

                    // Pausar/Continuar
                    IconButton(
                        onClick = { isRunning = !isRunning },
                        enabled = !isTimeExpired,
                        modifier = Modifier
                            .size(32.dp)
                            .testTag("simulado_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = if (isRunning) "Pausar" else "Continuar",
                            tint = timerColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Reiniciar Tempo
                    IconButton(
                        onClick = {
                            remainingSeconds = selectedPreset.minutes * 60
                            isRunning = true
                            isTimeExpired = false
                        },
                        modifier = Modifier
                            .size(28.dp)
                            .testTag("simulado_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.RestartAlt,
                            contentDescription = "Reiniciar tempo",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Barra Regressiva Fina
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.5.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = timerColor,
                trackColor = TacticalBorder
            )

            // Painel Expansível de Presets de Tempo de Prova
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
                        text = "Definir Tempo Limite do Simulado:",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SimuladoPreset.entries.forEach { preset ->
                            val isSelected = selectedPreset == preset
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    selectedPreset = preset
                                    remainingSeconds = preset.minutes * 60
                                    isRunning = true
                                    isTimeExpired = false
                                    isExpanded = false
                                },
                                label = {
                                    Text(
                                        text = preset.label,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 10.sp,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                        )
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PoliceGold.copy(alpha = 0.25f),
                                    selectedLabelColor = PoliceGold
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    borderColor = TacticalBorder,
                                    selectedBorderColor = PoliceGold,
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

    // Modal Inviolável de Tempo Esgotado (Bloqueia a tela e força envio)
    if (showExpiredDialog) {
        AlertDialog(
            onDismissRequest = {
                // Não permite fechar sem forçar o envio
                showExpiredDialog = false
                onTimeExpiredForceSubmit()
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = null,
                    tint = PoliceError,
                    modifier = Modifier.size(44.dp)
                )
            },
            title = {
                Text(
                    text = "🚨 TEMPO ESGOTADO!",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = PoliceError
                    )
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "O tempo regulamentar deste bloco de simulado encerrou.",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "Conforme o regulamento de prova policial, a interface de respostas foi bloqueada e o simulado foi submetido automaticamente para apuração da nota.",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showExpiredDialog = false
                        onTimeExpiredForceSubmit()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PoliceError,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("confirm_forced_submission_button")
                ) {
                    Text(
                        text = "Ver Resultado Oficial da Prova",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}

private fun vibrateDeviceUrgent(context: Context) {
    try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            val vibrator = vibratorManager?.defaultVibrator
            vibrator?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 500, 200, 500, 200, 500), -1))
        } else {
            @Suppress("DEPRECATION")
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 500, 200, 500, 200, 500), -1))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(longArrayOf(0, 500, 200, 500, 200, 500), -1)
            }
        }
    } catch (_: Exception) {}
}
