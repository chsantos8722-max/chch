package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.model.EditalProgressStats
import com.example.model.Regra70Calculator
import com.example.model.Regra70DominioStats
import com.example.ui.components.DominioRegra70Card
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess

@Composable
fun HomeScreen(
    disciplines: List<DisciplineEntity>,
    wrongQuestionsCount: Int,
    onSelectDiscipline: (String) -> Unit,
    onOpenErrorFlashcards: () -> Unit,
    onOpenCadernoDeErros: () -> Unit = {},
    modifier: Modifier = Modifier,
    editalStats: EditalProgressStats = EditalProgressStats(),
    allPhases: List<PhaseEntity> = emptyList(),
    regra70Stats: Regra70DominioStats = Regra70Calculator.calculate(disciplines, allPhases),
    isDarkMode: Boolean = true,
    onToggleTheme: () -> Unit = {},
    onSetDarkMode: (Boolean) -> Unit = {}
) {
    var showThemeSelector by rememberSaveable { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("home_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // App Header Banner com botão do Sol para abrir/fechar as opções de tema
        item {
            HeaderCard(
                isDarkMode = isDarkMode,
                isSelectorVisible = showThemeSelector,
                onToggleSelector = { showThemeSelector = !showThemeSelector }
            )
        }

        // Seletor de Tema (Fica escondido e só aparece ao tocar no Sol lá em cima)
        item {
            AnimatedVisibility(
                visible = showThemeSelector,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                ThemeModeSelectorCard(
                    isDarkMode = isDarkMode,
                    onSetDarkMode = onSetDarkMode,
                    onClose = { showThemeSelector = false }
                )
            }
        }

        // Componente de Acompanhamento de Progresso e Domínio Atual (Regra dos 70%)
        item {
            DominioRegra70Card(
                stats = if (regra70Stats.totalPhases > 0) regra70Stats else Regra70Calculator.calculate(disciplines, allPhases),
                isDarkMode = isDarkMode,
                onSelectDiscipline = onSelectDiscipline
            )
        }

        // Error Flashcard Notebook Banner (Caderno de Erros)
        item {
            ErrorNotebookBanner(
                wrongCount = wrongQuestionsCount,
                onOpenCaderno = onOpenCadernoDeErros,
                onOpenFlashcards = onOpenErrorFlashcards,
                isDarkMode = isDarkMode
            )
        }

        // Section Title
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Disciplinas do Concurso Policial",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )
                    Text(
                        text = "Selecione a matéria para entrar no mapa de fases",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = "${disciplines.size} Matérias",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = PoliceGold,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        if (disciplines.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Carregando conteúdo programático...",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        } else {
            items(disciplines, key = { it.disciplineId }) { discipline ->
                val disciplinePhases = allPhases.filter { it.disciplineId == discipline.disciplineId }
                DisciplineLargeCard(
                    discipline = discipline,
                    phases = disciplinePhases,
                    isDarkMode = isDarkMode,
                    onClick = { onSelectDiscipline(discipline.disciplineId) }
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun HeaderCard(
    isDarkMode: Boolean,
    isSelectorVisible: Boolean,
    onToggleSelector: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("header_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            if (isDarkMode) Color(0xFF1E293B).copy(alpha = 0.6f) else Color(0xFFE2E8F0).copy(alpha = 0.6f),
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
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
                            shape = RoundedCornerShape(6.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "EDITAL OFICIAL",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = PoliceBlue.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "CARREIRAS POLICIAIS",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = PoliceBlue,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    // Botão do Sol lá no topo para abrir / recolher o seletor de tema
                    Surface(
                        shape = CircleShape,
                        color = if (isSelectorVisible) {
                            PoliceGold.copy(alpha = 0.25f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                        border = BorderStroke(
                            width = if (isSelectorVisible) 1.5.dp else 1.dp,
                            color = if (isSelectorVisible) PoliceGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                        ),
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .clickable { onToggleSelector() }
                            .testTag("header_theme_toggle")
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.WbSunny,
                                contentDescription = if (isSelectorVisible) "Fechar seletor de tema" else "Abrir seletor de tema de estudo",
                                tint = if (isSelectorVisible) PoliceGoldLight else (if (isDarkMode) PoliceGold else Color(0xFFD97706)),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }

                Text(
                    text = "Futuro Policial",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.ExtraBold
                    )
                )

                Text(
                    text = "Treinamento tático por fases para Carreiras Policiais. Acerte 70% ou mais em cada nível para desbloquear a próxima fase e dominar as bancas examinadoras.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 20.sp
                    )
                )
            }
        }
    }
}

/**
 * Seletor de Tema dedicado na tela principal.
 * Fica escondido e aparece ao clicar no Sol no cabeçalho, permitindo a escolha.
 */
@Composable
fun ThemeModeSelectorCard(
    isDarkMode: Boolean,
    onSetDarkMode: (Boolean) -> Unit,
    onClose: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("theme_selector_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Linha de cabeçalho do seletor com botão fechar (X)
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
                        color = if (isDarkMode) PoliceGold.copy(alpha = 0.2f) else PoliceBlue.copy(alpha = 0.15f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isDarkMode) Icons.Default.DarkMode else Icons.Default.WbSunny,
                                contentDescription = if (isDarkMode) "Ícone Modo Noturno" else "Ícone Modo Claro",
                                tint = if (isDarkMode) PoliceGoldLight else PoliceBlue,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = "AMBIENTE DE ESTUDO",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isDarkMode) PoliceGoldLight else PoliceBlue,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                        )
                        Text(
                            text = if (isDarkMode) "🌙 Modo Noturno (Tático)" else "☀️ Modo Claro (Diurno)",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    }
                }

                // Botão de fechar (X)
                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .size(36.dp)
                        .testTag("close_theme_selector")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Fechar seletor de tema",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Text(
                text = if (isDarkMode)
                    "O tema tático noturno reduz a emissão de luz azul e a fadiga ocular em estudos prolongados à noite."
                else
                    "O tema diurno oferece alta nitidez e contraste para ambientes abertos ou com claridade solar.",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 16.sp
                )
            )

            // Seletor segmentado com 2 botões de fácil toque (mínimo 48dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("theme_selector_options"),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Opção Modo Noturno
                val darkSelected = isDarkMode
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onSetDarkMode(true) }
                        .testTag("theme_dark_button"),
                    shape = RoundedCornerShape(12.dp),
                    color = if (darkSelected) {
                        PoliceGold.copy(alpha = 0.22f)
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    },
                    border = BorderStroke(
                        width = if (darkSelected) 1.5.dp else 1.dp,
                        color = if (darkSelected) PoliceGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.DarkMode,
                            contentDescription = "Modo Noturno",
                            tint = if (darkSelected) PoliceGoldLight else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = "Modo Noturno",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (darkSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (darkSelected) {
                                    if (isDarkMode) PoliceGoldLight else PoliceGold
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        )
                    }
                }

                // Opção Modo Claro
                val lightSelected = !isDarkMode
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onSetDarkMode(false) }
                        .testTag("theme_light_button"),
                    shape = RoundedCornerShape(12.dp),
                    color = if (lightSelected) {
                        PoliceBlue.copy(alpha = 0.18f)
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    },
                    border = BorderStroke(
                        width = if (lightSelected) 1.5.dp else 1.dp,
                        color = if (lightSelected) PoliceBlue else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.LightMode,
                            contentDescription = "Modo Claro",
                            tint = if (lightSelected) PoliceBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = "Modo Claro",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (lightSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (lightSelected) PoliceBlue else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EditalProgressBarCard(
    stats: EditalProgressStats,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = stats.progressFraction.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 800),
        label = "edital_progress_anim"
    )

    val rankTitle = when {
        stats.percentage == 100 -> "Futuro Policial Aprovado"
        stats.percentage >= 75 -> "Agente Tático"
        stats.percentage >= 50 -> "Investigador"
        stats.percentage >= 25 -> "Aspirante"
        else -> "Cadete / Recruta"
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("edital_progress_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Row: Title + Percentage Chip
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
                        color = PoliceGold.copy(alpha = 0.15f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.TrendingUp,
                                contentDescription = "Progresso Geral",
                                tint = PoliceGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = "PROGRESSÃO DO EDITAL",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                        )
                        Text(
                            text = "Fases Concluídas (Futuro Policial)",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                // Percentage Badge
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (stats.percentage >= 70) PoliceSuccess.copy(alpha = 0.15f) else PoliceBlue.copy(alpha = 0.15f),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (stats.percentage >= 70) PoliceSuccess.copy(alpha = 0.4f) else PoliceBlue.copy(alpha = 0.4f)
                    )
                ) {
                    Text(
                        text = "${stats.percentage}%",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = if (stats.percentage >= 70) PoliceSuccess else PoliceBlue,
                            fontWeight = FontWeight.ExtraBold
                        ),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            // Visual Progress Bar
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .testTag("edital_progress_bar")
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = animatedProgress.coerceAtLeast(0.01f))
                            .fillMaxSize()
                            .clip(RoundedCornerShape(7.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        PoliceBlue,
                                        Color(0xFF2563EB),
                                        PoliceGold,
                                        PoliceSuccess
                                    )
                                )
                            )
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "0% Início",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    Text(
                        text = "Meta: 70% por fase",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceGold,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                    Text(
                        text = "100% Edital Completo",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }

            // 3 Stat Metric Badges Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Metric 1: Completed Phases
                ProgressMetricItem(
                    icon = Icons.Default.CheckCircle,
                    iconTint = PoliceSuccess,
                    title = "${stats.completedPhases} / ${stats.totalPhases}",
                    subtitle = "Fases Vencidas",
                    modifier = Modifier.weight(1f)
                )

                // Metric 2: Unlocked Phases
                ProgressMetricItem(
                    icon = Icons.Default.LockOpen,
                    iconTint = PoliceGold,
                    title = "${stats.unlockedPhases}",
                    subtitle = "Fases Abertas",
                    modifier = Modifier.weight(1f)
                )

                // Metric 3: Tactical Rank
                ProgressMetricItem(
                    icon = Icons.Default.MilitaryTech,
                    iconTint = Color(0xFF60A5FA),
                    title = rankTitle,
                    subtitle = "Patente Atual",
                    modifier = Modifier.weight(1.2f)
                )
            }
        }
    }
}

@Composable
private fun ProgressMetricItem(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = subtitle,
                tint = iconTint,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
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

@Composable
private fun ErrorNotebookBanner(
    wrongCount: Int,
    onOpenCaderno: () -> Unit,
    onOpenFlashcards: () -> Unit,
    isDarkMode: Boolean
) {
    val containerColor = if (wrongCount > 0) {
        if (isDarkMode) Color(0xFF2D1818) else Color(0xFFFEE2E2)
    } else {
        MaterialTheme.colorScheme.surface
    }

    val borderColor = if (wrongCount > 0) {
        PoliceError.copy(alpha = 0.6f)
    } else {
        MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenCaderno)
            .testTag("error_notebook_banner"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(width = 1.dp, color = borderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                modifier = Modifier.size(44.dp),
                shape = CircleShape,
                color = if (wrongCount > 0) PoliceError.copy(alpha = 0.2f) else PoliceGold.copy(alpha = 0.2f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (wrongCount > 0) Icons.Default.Warning else Icons.Default.Bookmark,
                        contentDescription = "Caderno de Erros",
                        tint = if (wrongCount > 0) PoliceError else PoliceGold,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Caderno de Erros",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Text(
                    text = if (wrongCount > 0) {
                        "$wrongCount questão(ões) registradas"
                    } else {
                        "Ver histórico e fundamentações"
                    },
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = if (wrongCount > 0) {
                            if (isDarkMode) Color(0xFFFCA5A5) else Color(0xFFB91C1C)
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onOpenCaderno,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (wrongCount > 0) PoliceError else PoliceGold
                    ),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("open_caderno_button")
                ) {
                    Text(
                        text = "Ver Caderno",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (wrongCount > 0) Color.White else Color.Black
                        )
                    )
                }

                if (wrongCount > 0) {
                    OutlinedButton(
                        onClick = onOpenFlashcards,
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("error_flashcards_button")
                    ) {
                        Text(
                            text = "Flashcards",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DisciplineLargeCard(
    discipline: DisciplineEntity,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    phases: List<PhaseEntity> = emptyList(),
    isDarkMode: Boolean = true
) {
    val totalPhases = phases.size
    val completedPhases = phases.count { it.completed }
    val progressFraction = if (totalPhases > 0) completedPhases.toFloat() / totalPhases.toFloat() else 0f
    val isMastered = totalPhases > 0 && completedPhases == totalPhases

    Card(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 72.dp)
            .testTag("discipline_card_${discipline.disciplineId}")
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isMastered) PoliceSuccess.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Subject Icon
                Surface(
                    modifier = Modifier.size(46.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = getDisciplineAccentColor(discipline.iconName).copy(alpha = 0.15f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = getDisciplineIcon(discipline.iconName),
                            contentDescription = discipline.title,
                            tint = getDisciplineAccentColor(discipline.iconName),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Subject Info
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = discipline.title,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )

                        if (isMastered) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = PoliceSuccess.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    text = "100% DOMINADO",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = PoliceSuccess,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = discipline.description,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 16.sp
                        ),
                        maxLines = 2
                    )
                }

                // Arrow indicator
                Surface(
                    modifier = Modifier.size(36.dp),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Abrir fases",
                            tint = if (isMastered) PoliceSuccess else PoliceGold,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Discipline Phase Progress Indicator (when phases are loaded)
            if (totalPhases > 0) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "$completedPhases de $totalPhases fases concluídas (70%+)",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isMastered) PoliceSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        )

                        Text(
                            text = "${(progressFraction * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isMastered) PoliceSuccess else PoliceGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction = progressFraction.coerceAtLeast(0f))
                                .fillMaxSize()
                                .clip(RoundedCornerShape(3.dp))
                                .background(
                                    if (isMastered) PoliceSuccess else getDisciplineAccentColor(discipline.iconName)
                                )
                        )
                    }
                }
            }
        }
    }
}

private fun getDisciplineIcon(iconName: String): ImageVector {
    return when (iconName) {
        "gavel" -> Icons.Default.Gavel
        "shield" -> Icons.Default.Shield
        "account_balance" -> Icons.Default.AccountBalance
        "business_center" -> Icons.Default.BusinessCenter
        "menu_book" -> Icons.Default.MenuBook
        "auto_stories" -> Icons.Default.AutoStories
        "computer" -> Icons.Default.Computer
        "psychology" -> Icons.Default.Psychology
        "analytics" -> Icons.Default.Analytics
        "receipt_long" -> Icons.Default.ReceiptLong
        "public" -> Icons.Default.Public
        else -> Icons.Default.Security
    }
}

private fun getDisciplineAccentColor(iconName: String): Color {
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
