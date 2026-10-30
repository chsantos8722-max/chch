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
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalSurfaceVariant
import kotlinx.coroutines.delay
import java.util.Locale

enum class TimeAttackPreset(val label: String, val seconds: Int) {
    BLITZ_30("⚡ Blitz (30s)", 30),
    RAPIDO_45("⚡ Rápido (45s)", 45),
    PADRAO_60("⭐ Padrão (60s)", 60),
    PROFUNDO_90("🎯 Profundo (90s)", 90)
}

/**
 * Widget do Modo "Ataque Contra o Tempo" (Time Attack por Questão):
 * Simula a pressão real dos concursos policiais (Cebraspe, FCC, FGV),
 * onde o tempo por questão é escasso e decisões rápidas são cruciais.
 *
 * Possui cronômetro regressivo individual por questão, barra de progresso com
 * gradiente de alerta, detecção de tempo esgotado e alerta tático pulsante.
 */
@Composable
fun TimeAttackTimerWidget(
    questionIndex: Int,
    hasAnswered: Boolean,
    onTimeExpired: () -> Unit,
    modifier: Modifier = Modifier,
    initialLimitSeconds: Int = 60,
    onLimitChanged: ((Int) -> Unit)? = null
) {
    val context = LocalContext.current

    var selectedPreset by rememberSaveable {
        mutableStateOf(
            TimeAttackPreset.entries.firstOrNull { it.seconds == initialLimitSeconds }
                ?: TimeAttackPreset.PADRAO_60
        )
    }

    var remainingSeconds by rememberSaveable(questionIndex) {
        mutableIntStateOf(selectedPreset.seconds)
    }
    var isRunning by rememberSaveable { mutableStateOf(true) }
    var isExpired by rememberSaveable(questionIndex) { mutableStateOf(false) }
    var timeTakenSeconds by rememberSaveable(questionIndex) { mutableIntStateOf(0) }
    var isExpanded by rememberSaveable { mutableStateOf(false) }

    val totalSeconds = selectedPreset.seconds
    val progressFraction = if (totalSeconds > 0) {
        (remainingSeconds.toFloat() / totalSeconds.toFloat()).coerceIn(0f, 1f)
    } else 0f

    val isUrgent = remainingSeconds in 11..20
    val isCritical = remainingSeconds in 1..10

    // Animação de pulsação de perigo para os últimos 10 segundos
    val infiniteTransition = rememberInfiniteTransition(label = "time_attack_pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 450),
            repeatMode = RepeatMode.Reverse
        ),
        label = "time_attack_pulse_alpha"
    )

    val timerColor by animateColorAsState(
        targetValue = when {
            isExpired -> PoliceError
            isCritical -> PoliceError
            isUrgent -> Color(0xFFF97316) // Laranja de atenção
            hasAnswered -> PoliceSuccess
            else -> Color(0xFF38BDF8) // Azul tático ciano
        },
        label = "time_attack_color"
    )

    // Contagem regressiva da questão corrente
    LaunchedEffect(questionIndex, isRunning, hasAnswered, remainingSeconds) {
        if (!hasAnswered && isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
            timeTakenSeconds += 1

            // Vibração tática curta no início da zona crítica (5 segundos finais)
            if (remainingSeconds == 5) {
                vibrateDevicePulse(context)
            }

            if (remainingSeconds <= 0) {
                isRunning = false
                isExpired = true
                vibrateDeviceTimeout(context)
                onTimeExpired()
            }
        }
    }

    val displaySeconds = remainingSeconds
    val formattedTime = String.format(Locale.ROOT, "%02d:%02d", displaySeconds / 60, displaySeconds % 60)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("time_attack_timer_widget"),
        shape = RoundedCornerShape(14.dp),
        color = when {
            isExpired -> PoliceError.copy(alpha = 0.18f)
            isCritical -> PoliceError.copy(alpha = 0.12f)
            hasAnswered -> PoliceSuccess.copy(alpha = 0.10f)
            else -> TacticalSurfaceVariant.copy(alpha = 0.85f)
        },
        border = BorderStroke(
            width = if (isCritical || isExpired) 1.5.dp else 1.dp,
            color = when {
                isExpired -> PoliceError
                isCritical -> PoliceError.copy(alpha = pulseAlpha)
                hasAnswered -> PoliceSuccess.copy(alpha = 0.6f)
                else -> timerColor.copy(alpha = 0.5f)
            }
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            // Linha Superior: Cabeçalho com Ícone, Nome do Modo e Cronômetro Digital
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.clickable { isExpanded = !isExpanded }
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = timerColor.copy(alpha = 0.2f),
                        border = BorderStroke(0.8.dp, timerColor.copy(alpha = 0.6f)),
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = when {
                                    hasAnswered -> Icons.Default.CheckCircle
                                    isExpired -> Icons.Default.Warning
                                    isCritical -> Icons.Default.Warning
                                    else -> Icons.Default.Bolt
                                },
                                contentDescription = null,
                                tint = timerColor,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "ATAQUE CONTRA O TEMPO",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = timerColor,
                                    letterSpacing = 0.5.sp
                                )
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = "Expandir opções de tempo",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            text = when {
                                hasAnswered -> "Respondido em ${timeTakenSeconds}s (+${remainingSeconds}s restantes)"
                                isExpired -> "Tempo esgotado nesta questão!"
                                isCritical -> "Acelere! Últimos 10 segundos!"
                                !isRunning -> "Cronômetro pausado"
                                else -> "Pressão de Exame • Tempo por Questão"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isCritical || isExpired) PoliceError else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = if (isCritical) FontWeight.Bold else FontWeight.Normal
                            )
                        )
                    }
                }

                // Bloco do Cronômetro Monospaçado + Controles
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color.Black.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, timerColor.copy(alpha = 0.4f)),
                        modifier = Modifier.padding(end = 4.dp)
                    ) {
                        Text(
                            text = formattedTime,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace,
                                color = timerColor,
                                letterSpacing = 1.sp
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    if (!hasAnswered) {
                        // Botão Pausar / Continuar
                        IconButton(
                            onClick = { isRunning = !isRunning },
                            modifier = Modifier
                                .size(32.dp)
                                .testTag("time_attack_toggle_button")
                        ) {
                            Icon(
                                imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = if (isRunning) "Pausar questão" else "Retomar questão",
                                tint = timerColor,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        // Botão Reiniciar Tempo da Questão
                        IconButton(
                            onClick = {
                                remainingSeconds = selectedPreset.seconds
                                timeTakenSeconds = 0
                                isRunning = true
                                isExpired = false
                            },
                            modifier = Modifier
                                .size(32.dp)
                                .testTag("time_attack_reset_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Reiniciar tempo da questão",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Barra de Progresso Regressiva
            LinearProgressIndicator(
                progress = { progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = timerColor,
                trackColor = TacticalBorder.copy(alpha = 0.4f),
            )

            // Painel Expansível de Presets e Dicas
            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                ) {
                    Text(
                        text = "Configurar tempo limite por questão:",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.SemiBold
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        TimeAttackPreset.entries.forEach { preset ->
                            val isSelected = selectedPreset == preset
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    selectedPreset = preset
                                    remainingSeconds = preset.seconds
                                    timeTakenSeconds = 0
                                    isExpired = false
                                    onLimitChanged?.invoke(preset.seconds)
                                },
                                label = {
                                    Text(
                                        text = preset.label,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                            fontSize = 11.sp
                                        )
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PoliceGold.copy(alpha = 0.25f),
                                    selectedLabelColor = PoliceGold,
                                    containerColor = Color.Transparent,
                                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isSelected,
                                    borderColor = if (isSelected) PoliceGold else TacticalBorder,
                                    borderWidth = 1.dp
                                ),
                                modifier = Modifier.testTag("time_attack_preset_${preset.seconds}")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "💡 O modo Ataque Contra o Tempo desenvolve seu raciocínio tático sob pressão, simulando o ritmo veloz exigido no dia da prova policial.",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                            fontSize = 11.sp
                        )
                    )
                }
            }
        }
    }
}

private fun vibrateDevicePulse(context: Context) {
    try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vibratorManager?.defaultVibrator?.vibrate(VibrationEffect.createOneShot(150, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createOneShot(150, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(150)
            }
        }
    } catch (_: Exception) {}
}

private fun vibrateDeviceTimeout(context: Context) {
    try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vibratorManager?.defaultVibrator?.vibrate(
                VibrationEffect.createWaveform(longArrayOf(0, 300, 150, 300), -1)
            )
        } else {
            @Suppress("DEPRECATION")
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 300, 150, 300), -1))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(longArrayOf(0, 300, 150, 300), -1)
            }
        }
    } catch (_: Exception) {}
}
