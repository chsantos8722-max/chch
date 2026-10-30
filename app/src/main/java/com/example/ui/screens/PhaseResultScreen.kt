package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PhaseSummary
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalDarkBg
import com.example.ui.theme.TacticalSurface
import com.example.ui.theme.TacticalSurfaceVariant
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun PhaseResultScreen(
    summary: PhaseSummary,
    onNextPhase: (String) -> Unit,
    onRetry: () -> Unit,
    onBackToPhaseMap: () -> Unit,
    onBackToHome: () -> Unit,
    onOpenCadernoDeErros: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackToPhaseMap()
    }

    val isApproved = summary.isApproved
    val minutes = summary.durationSeconds / 60
    val seconds = summary.durationSeconds % 60
    val formattedDuration = String.format("%02d:%02d", minutes, seconds)
    val avgPerQuestion = if (summary.totalQuestions > 0) {
        summary.durationSeconds / summary.totalQuestions
    } else 0L

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("phase_result_screen"),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Result Status Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("result_status_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = TacticalSurface
                ),
                border = BorderStroke(
                    width = 2.dp,
                    color = if (isApproved) PoliceSuccess else PoliceError
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Result Ring Icon
                    Surface(
                        modifier = Modifier.size(90.dp),
                        shape = CircleShape,
                        color = if (isApproved) PoliceSuccess.copy(alpha = 0.15f) else PoliceError.copy(alpha = 0.15f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isApproved) Icons.Default.CheckCircle else Icons.Default.Close,
                                contentDescription = if (isApproved) "Aprovado" else "Reprovado",
                                tint = if (isApproved) PoliceSuccess else PoliceError,
                                modifier = Modifier.size(52.dp)
                            )
                        }
                    }

                    // Score Percentage
                    Text(
                        text = "${summary.scorePercent}%",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontSize = 44.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isApproved) PoliceSuccess else PoliceError
                        )
                    )

                    // Approval Text
                    Text(
                        text = if (isApproved) "APROVADO NA FASE!" else "REPROVADO - TENTE NOVAMENTE",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isApproved) PoliceSuccess else PoliceError,
                            letterSpacing = 0.5.sp
                        )
                    )

                    Text(
                        text = if (isApproved) {
                            "Parabéns! Você superou a meta de 70% e destravou a próxima etapa desta matéria."
                        } else {
                            "A regra dos 70% exige pelo menos 70% de acerto para liberar a próxima fase tática. Revise os erros e tente de novo."
                        },
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = TextSecondary,
                            lineHeight = 20.sp
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }
            }
        }

        // Metrics Grid (Acertos & Tempo de Estudo)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Score Box
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = TacticalSurfaceVariant),
                    border = BorderStroke(1.dp, TacticalBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Acertos",
                            style = MaterialTheme.typography.labelMedium.copy(color = TextMuted)
                        )
                        Text(
                            text = "${summary.correctCount} de ${summary.totalQuestions}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        )
                    }
                }

                // Time Box
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = TacticalSurfaceVariant),
                    border = BorderStroke(1.dp, TacticalBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Timer,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "Tempo Total",
                                style = MaterialTheme.typography.labelMedium.copy(color = TextMuted)
                            )
                        }
                        Text(
                            text = formattedDuration,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = PoliceGold
                            )
                        )
                    }
                }
            }
        }

        // Average Pace Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = TacticalSurfaceVariant),
                border = BorderStroke(1.dp, TacticalBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Speed,
                        contentDescription = "Velocidade",
                        tint = PoliceBlue,
                        modifier = Modifier.size(24.dp)
                    )
                    Column {
                        Text(
                            text = "Ritmo de Resolução (Pacing)",
                            style = MaterialTheme.typography.labelMedium.copy(color = TextMuted)
                        )
                        Text(
                            text = "${avgPerQuestion}s por questão em média",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        )
                    }
                }
            }
        }

        // Regra dos 70% & Fases Avançadas Status
        item {
            val minPassingQuestions = if (summary.totalQuestions > 0) {
                ((summary.totalQuestions * 70) + 99) / 100
            } else 0

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("regra_70_result_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (summary.unlockedAdvancedPhases) PoliceGold.copy(alpha = 0.12f)
                    else if (isApproved) PoliceSuccess.copy(alpha = 0.08f)
                    else PoliceError.copy(alpha = 0.08f)
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (summary.unlockedAdvancedPhases) PoliceGold.copy(alpha = 0.5f)
                    else if (isApproved) PoliceSuccess.copy(alpha = 0.3f)
                    else PoliceError.copy(alpha = 0.3f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(44.dp),
                        shape = CircleShape,
                        color = if (summary.unlockedAdvancedPhases) PoliceGold.copy(alpha = 0.2f)
                        else if (isApproved) PoliceSuccess.copy(alpha = 0.15f)
                        else PoliceError.copy(alpha = 0.15f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (summary.unlockedAdvancedPhases) Icons.Default.LockOpen
                                else if (isApproved) Icons.Default.CheckCircle
                                else Icons.Default.Lock,
                                contentDescription = "Status Regra 70%",
                                tint = if (summary.unlockedAdvancedPhases) PoliceGold
                                else if (isApproved) PoliceSuccess
                                else PoliceError,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (summary.unlockedAdvancedPhases) "FASES AVANÇADAS LIBERADAS!"
                            else if (isApproved) "REGRA DOS 70% SUPERADA"
                            else "REGRA DOS 70% NÃO ATINGIDA",
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (summary.unlockedAdvancedPhases) PoliceGold
                                else if (isApproved) PoliceSuccess
                                else PoliceError
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (summary.unlockedAdvancedPhases) {
                                "Excelente! Seu aproveitamento liberou o acesso a ${summary.advancedPhasesCount} fase(s) avançada(s) de aprofundamento e simulados de elite."
                            } else if (isApproved) {
                                "Aproveitamento de ${summary.scorePercent}%. Mantenha a média ≥ 70% para garantir o desbloqueio contínuo das etapas avançadas."
                            } else {
                                "Aproveitamento de ${summary.scorePercent}%. São necessários pelo menos $minPassingQuestions acertos de ${summary.totalQuestions} (70%) para destravar as fases avançadas."
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = TextSecondary,
                                lineHeight = 16.sp
                            )
                        )
                    }
                }
            }
        }

        // Card do Caderno de Erros (Se houve erros nesta fase)
        val wrongCount = summary.totalQuestions - summary.correctCount
        if (wrongCount > 0) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("caderno_de_erros_result_card"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2D1818)),
                    border = BorderStroke(1.dp, PoliceError.copy(alpha = 0.6f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(44.dp),
                            shape = CircleShape,
                            color = PoliceError.copy(alpha = 0.25f)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Bookmark,
                                    contentDescription = null,
                                    tint = PoliceError,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "CADERNO DE ERROS ATUALIZADO",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFFCA5A5),
                                    letterSpacing = 0.5.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "$wrongCount questão(ões) desta fase foram salvas para revisão com fundamentação jurídica completa.",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = Color.White.copy(alpha = 0.9f),
                                    lineHeight = 16.sp
                                )
                            )
                        }

                        Button(
                            onClick = onOpenCadernoDeErros,
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PoliceError),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier.testTag("open_caderno_from_result_button")
                        ) {
                            Text(
                                text = "Revisar",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }

        // Card de Evolução no Quadro de Medalhas & Promoção de Divisas
        if (isApproved) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quadro_medalha_promocao_card"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PoliceGold.copy(alpha = 0.12f)),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(44.dp),
                            shape = CircleShape,
                            color = PoliceGold.copy(alpha = 0.25f)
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

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "QUADRO DE MEDALHAS & DIVISAS",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = PoliceGold,
                                    letterSpacing = 0.5.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Com esta fase vencida, você acumula mais uma vitória para ser promovido e conquistar a próxima divisa militar do Exército Brasileiro!",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 16.sp
                                )
                            )
                        }
                    }
                }
            }
        }

        // Action Buttons
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Next Phase button (if approved and next phase exists)
                if (isApproved && summary.nextPhaseId != null) {
                    Button(
                        onClick = { onNextPhase(summary.nextPhaseId) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 56.dp)
                            .testTag("next_phase_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PoliceSuccess,
                            contentColor = Color.Black
                        )
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(imageVector = Icons.Default.LockOpen, contentDescription = null)
                            Text(
                                text = "Avançar para a Próxima Fase",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }

                // Retry Button
                Button(
                    onClick = onRetry,
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 52.dp)
                        .testTag("retry_phase_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isApproved) TacticalSurfaceVariant else PoliceGold,
                        contentColor = if (isApproved) TextPrimary else Color.Black
                    ),
                    border = BorderStroke(1.dp, TacticalBorder)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Refresh, contentDescription = null)
                        Text(
                            text = "Tentar Novamente",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                // Back to Phase Map Button
                OutlinedButton(
                    onClick = onBackToPhaseMap,
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("back_to_phase_map_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = PoliceGold
                    ),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.6f))
                ) {
                    Text(
                        text = "Voltar ao Mapa de Fases",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }

                // Back to Home Button
                OutlinedButton(
                    onClick = onBackToHome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("back_to_home_button_result"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = TextSecondary
                    ),
                    border = BorderStroke(1.dp, TacticalBorder)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Home, contentDescription = null, modifier = Modifier.size(16.dp))
                        Text(
                            text = "Voltar ao Menu Principal",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Normal
                            )
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
