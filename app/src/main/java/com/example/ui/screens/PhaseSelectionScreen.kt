package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FolderSpecial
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
import com.example.model.MateriaAproveitamento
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
    materiaAproveitamento: MateriaAproveitamento? = null,
    onSelectPhase: (String) -> Unit,
    onBackClick: () -> Unit,
    onOpenBancoQuestoes: (String?) -> Unit = {},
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
                            text = "Edital • Carreiras Policiais",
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
                actions = {
                    val completed = phases.count { it.completed }
                    val total = phases.size
                    val pct = if (total > 0) ((completed * 100) / total) else 0
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (pct >= 70) PoliceSuccess.copy(alpha = 0.2f) else PoliceGold.copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, if (pct >= 70) PoliceSuccess.copy(alpha = 0.5f) else PoliceGold.copy(alpha = 0.5f)),
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = if (pct >= 70) Icons.Default.CheckCircle else Icons.Default.Analytics,
                                contentDescription = null,
                                tint = if (pct >= 70) PoliceSuccess else PoliceGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "$pct% Concluído",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (pct >= 70) PoliceSuccess else PoliceGold
                                )
                            )
                        }
                    }

                    IconButton(
                        onClick = { onOpenBancoQuestoes(discipline?.disciplineId) },
                        modifier = Modifier.testTag("btn_open_folder_discipline")
                    ) {
                        Icon(
                            imageVector = Icons.Default.FolderSpecial,
                            contentDescription = "Pasta Geral de Questões",
                            tint = PoliceGold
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
            // 70% Rule Mastery Banner
            item {
                Rule70Banner(
                    disciplineTitle = discipline?.title,
                    phases = phases,
                    materiaAproveitamento = materiaAproveitamento
                )
            }

            // Banner Ataque Contra o Tempo
            item {
                TimeAttackModuleBanner(
                    phases = phases,
                    onStartHighPressure = { phaseId -> onSelectPhase(phaseId) }
                )
            }

            // Indicador de Persistência Local Room (Offline Ready)
            item {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = TacticalSurfaceVariant.copy(alpha = 0.6f),
                    border = BorderStroke(0.5.dp, PoliceSuccess.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = PoliceSuccess,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Questões salvas no Room Database",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                )
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceSuccess.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "OFFLINE OK",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    color = PoliceSuccess
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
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
                    isAdvancedPhase = phase.phaseNumber >= 4,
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
private fun Rule70Banner(
    disciplineTitle: String? = null,
    phases: List<PhaseEntity> = emptyList(),
    materiaAproveitamento: MateriaAproveitamento? = null
) {
    val totalPhases = phases.size
    val masteredPhases = phases.count { it.completed || it.bestScorePercent >= 70 }
    val phaseMasteryPercent = if (totalPhases > 0) {
        ((masteredPhases.toDouble() / totalPhases.toDouble()) * 100).toInt()
    } else 0

    // Porcentagem de acertos real e consolidada da matéria
    val subjectScorePercent = materiaAproveitamento?.aproveitamentoGeral ?: phaseMasteryPercent
    val isApprovedMastery = subjectScorePercent >= 70 || materiaAproveitamento?.atingeRegra70 == true
    val progressFraction = (subjectScorePercent / 100f).coerceIn(0f, 1f)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("rule_70_banner"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = TacticalSurface
        ),
        border = BorderStroke(
            1.dp,
            if (isApprovedMastery) PoliceSuccess.copy(alpha = 0.6f) else PoliceGold.copy(alpha = 0.5f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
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
                        modifier = Modifier.size(38.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = if (isApprovedMastery) PoliceSuccess.copy(alpha = 0.2f) else PoliceGold.copy(alpha = 0.2f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isApprovedMastery) Icons.Default.CheckCircle else Icons.Default.Info,
                                contentDescription = "Regra dos 70%",
                                tint = if (isApprovedMastery) PoliceSuccess else PoliceGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = "Regra dos 70% • Aproveitamento",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isApprovedMastery) PoliceSuccess else PoliceGold
                            )
                        )
                        Text(
                            text = if (isApprovedMastery) {
                                "Meta de 70% superada! Fases Avançadas liberadas."
                            } else {
                                "Necessário ≥ 70% de acertos para liberar Fases Avançadas."
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = TextSecondary,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isApprovedMastery) PoliceSuccess.copy(alpha = 0.15f) else PoliceGold.copy(alpha = 0.15f),
                    border = BorderStroke(
                        1.dp,
                        if (isApprovedMastery) PoliceSuccess.copy(alpha = 0.4f) else PoliceGold.copy(alpha = 0.4f)
                    )
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "$subjectScorePercent% Acertos",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isApprovedMastery) PoliceSuccess else PoliceGold
                            )
                        )
                        if (materiaAproveitamento != null && materiaAproveitamento.totalAnsweredQuestions > 0) {
                            Text(
                                text = "${materiaAproveitamento.totalCorrectAnswers}/${materiaAproveitamento.totalAnsweredQuestions} questões",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 9.sp,
                                    color = TextMuted
                                )
                            )
                        }
                    }
                }
            }

            // Barra com ponto de corte 70%
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(18.dp)
                ) {
                    val fullW = maxWidth
                    val cutoffX = fullW * 0.70f

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .align(Alignment.CenterStart)
                            .clip(RoundedCornerShape(4.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction = progressFraction.coerceAtLeast(0f))
                                .fillMaxSize()
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    if (isApprovedMastery) PoliceSuccess else PoliceGold
                                )
                        )
                    }

                    // Marcador de 70%
                    Box(
                        modifier = Modifier
                            .offset(x = cutoffX - 1.dp)
                            .width(2.dp)
                            .height(16.dp)
                            .align(Alignment.CenterStart)
                            .clip(RoundedCornerShape(1.dp))
                            .background(PoliceGold)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "$masteredPhases de $totalPhases fases com nota ≥ 70%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextSecondary,
                            fontSize = 10.sp
                        )
                    )
                    Text(
                        text = "Meta de Aprovação: 70%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceGold,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun PhaseLevelCard(
    phase: PhaseEntity,
    isAdvancedPhase: Boolean = false,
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
                isUnlocked && isAdvancedPhase -> PoliceGold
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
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

                    // Advanced Phase Badge
                    if (isAdvancedPhase) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isUnlocked) PoliceGold.copy(alpha = 0.25f) else Color(0xFF3B2515),
                            border = BorderStroke(0.5.dp, if (isUnlocked) PoliceGold else Color(0xFF784518))
                        ) {
                            Text(
                                text = "AVANÇADA",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 9.sp,
                                    color = if (isUnlocked) PoliceGold else Color(0xFFFFA726)
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                            )
                        }
                    }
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
                    text = if (isAdvancedPhase) {
                        "🔒 Fase Avançada Bloqueada: A Regra dos 70% exige no mínimo 70% de acertos para liberar o acesso ao estudo avançado."
                    } else {
                        "🔒 Requer 70% ou mais de acerto na fase anterior para desbloqueio."
                    },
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

@Composable
private fun TimeAttackModuleBanner(
    phases: List<PhaseEntity>,
    onStartHighPressure: (String) -> Unit
) {
    val targetPhase = phases.firstOrNull { it.isUnlocked && !it.completed }
        ?: phases.firstOrNull { it.isUnlocked }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("time_attack_module_banner"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = TacticalSurface),
        border = BorderStroke(1.2.dp, Color(0xFF38BDF8).copy(alpha = 0.6f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFF38BDF8).copy(alpha = 0.2f),
                        border = BorderStroke(0.8.dp, Color(0xFF38BDF8).copy(alpha = 0.5f)),
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = null,
                                tint = Color(0xFF38BDF8),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = "MODO ATAQUE CONTRA O TEMPO",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF38BDF8),
                                letterSpacing = 0.5.sp
                            )
                        )
                        Text(
                            text = "Simulador de Pressão de Prova",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = TextMuted
                            )
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFF38BDF8).copy(alpha = 0.15f),
                    border = BorderStroke(0.6.dp, Color(0xFF38BDF8).copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "30s a 90s/q",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF38BDF8),
                            fontSize = 11.sp
                        ),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Text(
                text = "Treine agilidade sob pressão com cronômetro regressivo para cada questão individual. Domine o tempo de resposta exigido nas provas de Carreiras Policiais (Cebraspe, FCC, FGV).",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 18.sp
                )
            )

            if (targetPhase != null) {
                Button(
                    onClick = { onStartHighPressure(targetPhase.id) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("start_time_attack_module_button"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0284C7),
                        contentColor = Color.White
                    )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bolt,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Treinar Fase em Ataque ao Tempo",
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }
    }
}
