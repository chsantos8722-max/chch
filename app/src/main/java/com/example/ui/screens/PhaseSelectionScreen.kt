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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhaseSelectionScreen(
    discipline: DisciplineEntity?,
    phases: List<PhaseEntity>,
    onSelectPhase: (String) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackClick()
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("phase_selection_screen"),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = discipline?.title ?: "Mapa de Fases",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        )
                        Text(
                            text = "Futuro Policial • Carreiras Policiais",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PoliceGold
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("back_to_home_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar ao Menu Principal",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 70% Rule Explanation Banner
            item {
                Rule70Banner()
            }

            // Section Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Fases Disponíveis",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    )
                    Text(
                        text = "${phases.count { it.isUnlocked }} de ${phases.size} Liberadas",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = PoliceGold,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }

            // Phase cards
            items(
                items = phases,
                key = { it.id }
            ) { phase ->
                PhaseLevelCard(
                    phase = phase,
                    onStartClick = { onSelectPhase(phase.id) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun Rule70Banner() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("rule_70_banner"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = TacticalSurface
        ),
        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                modifier = Modifier.size(36.dp),
                shape = CircleShape,
                color = PoliceGold.copy(alpha = 0.2f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Regra dos 70%",
                        tint = PoliceGold,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Regra dos 70% de Aprovação",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = PoliceGold
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Para desbloquear o próximo nível nesta matéria, você deve atingir no mínimo 70% de acerto na fase atual. Cada questão conta!",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextSecondary,
                        lineHeight = 18.sp
                    )
                )
            }
        }
    }
}

@Composable
fun PhaseLevelCard(
    phase: PhaseEntity,
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isUnlocked = phase.isUnlocked
    val isPassed = phase.completed || phase.bestScorePercent >= 70

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("phase_card_${phase.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) TacticalSurface else TacticalSurfaceVariant.copy(alpha = 0.5f)
        ),
        border = BorderStroke(
            width = 1.dp,
            color = when {
                isPassed -> PoliceSuccess.copy(alpha = 0.7f)
                isUnlocked -> PoliceGold.copy(alpha = 0.7f)
                else -> TacticalBorder
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isUnlocked) 3.dp else 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Status Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Phase Badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (isUnlocked) PoliceBlue.copy(alpha = 0.2f) else Color(0xFF334155)
                ) {
                    Text(
                        text = "FASE ${String.format("%02d", phase.phaseNumber)}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isUnlocked) PoliceBlue else TextMuted
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                // Unlock/Lock Indicator Badge
                if (isUnlocked) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isPassed) PoliceSuccess.copy(alpha = 0.2f) else PoliceGold.copy(alpha = 0.2f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = if (isPassed) Icons.Default.CheckCircle else Icons.Default.PlayArrow,
                                contentDescription = null,
                                tint = if (isPassed) PoliceSuccess else PoliceGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (isPassed) "Aprovado (${phase.bestScorePercent}%)" else "Liberada",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (isPassed) PoliceSuccess else PoliceGold
                                )
                            )
                        }
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFF2D1818)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Bloqueada",
                                tint = PoliceError,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "Bloqueada",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PoliceError
                                )
                            )
                        }
                    }
                }
            }

            // Phase Title & Description
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = phase.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isUnlocked) TextPrimary else TextSecondary
                    )
                )

                Text(
                    text = phase.focusDescription,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = if (isUnlocked) TextSecondary else TextMuted,
                        lineHeight = 18.sp
                    )
                )
            }

            // Score Information or Lock Warning
            if (isUnlocked) {
                if (phase.bestScorePercent > 0) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Nota",
                            tint = PoliceGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Melhor desempenho: ${phase.bestScorePercent}% de acerto",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = PoliceGold,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                }
            } else {
                Text(
                    text = "🔒 Requer 70% ou mais de acerto na fase anterior para desbloqueio.",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PoliceError,
                        fontWeight = FontWeight.Medium
                    )
                )
            }

            // Big thumb-friendly button
            Button(
                onClick = onStartClick,
                enabled = isUnlocked,
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 52.dp)
                    .testTag(if (isUnlocked) "start_phase_button_${phase.id}" else "locked_phase_button_${phase.id}"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isPassed) PoliceSuccess else PoliceGold,
                    contentColor = Color.Black,
                    disabledContainerColor = Color(0xFF262C36),
                    disabledContentColor = Color(0xFF6B7280)
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = if (isUnlocked) Icons.Default.PlayArrow else Icons.Default.Lock,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = when {
                            !isUnlocked -> "Nível Bloqueado 🔒"
                            isPassed -> "Repetir Fase (Treinar Novamente)"
                            else -> "Iniciar Fase"
                        },
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    )
                }
            }
        }
    }
}
