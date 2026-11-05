package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.QuestionEntity
import com.example.model.MateriaAproveitamento
import com.example.model.Regra70DominioStats
import com.example.model.StatusRegra70
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldDark
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalDarkBg
import com.example.ui.theme.TacticalSurface
import com.example.ui.theme.TacticalSurfaceVariant
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.roundToInt

enum class ChartMetricType(val label: String, val shortLabel: String) {
    TAXA_ACERTOS("Taxa de Acertos nas Questões (%)", "Questões"),
    APROVEITAMENTO_GERAL("Aproveitamento Geral da Matéria (%)", "Geral")
}

enum class StatusFilter(val label: String) {
    TODAS("Todas (11)"),
    APROVADAS("Aprovadas ≥ 70%"),
    EM_EVOLUCAO("Em Evolução (50-69%)"),
    ABAIXO("Abaixo do Corte (<50%)")
}

/**
 * Dashboard de Desempenho e Monitoramento da Regra dos 70%.
 * Visualiza graficamente a porcentagem de acertos por disciplina com linha de corte referencial nos 70%.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DesempenhoDashboardScreen(
    disciplines: List<DisciplineEntity>,
    materiasAproveitamento: Map<String, MateriaAproveitamento>,
    regra70Stats: Regra70DominioStats,
    allPhases: List<PhaseEntity>,
    allQuestions: List<QuestionEntity>,
    isDarkMode: Boolean = true,
    onSelectDiscipline: (String) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackClick()
    }

    var selectedMetric by rememberSaveable { mutableStateOf(ChartMetricType.TAXA_ACERTOS) }
    var statusFilter by rememberSaveable { mutableStateOf(StatusFilter.TODAS) }
    var highlightedDisciplineId by rememberSaveable { mutableStateOf<String?>(null) }

    // Mapeamento consolidado das 11 disciplinas ordenadas por displayOrder
    val orderedDisciplines = remember(disciplines) {
        disciplines.sortedBy { it.displayOrder }
    }

    // Lista de dados de cada disciplina combinando entidade e aproveitamento
    val disciplinesData = remember(orderedDisciplines, materiasAproveitamento) {
        orderedDisciplines.map { disc ->
            materiasAproveitamento[disc.disciplineId] ?: MateriaAproveitamento(
                disciplineId = disc.disciplineId,
                disciplineTitle = disc.title,
                iconName = disc.iconName
            )
        }
    }

    // Filtragem para os cards
    val filteredData = remember(disciplinesData, statusFilter) {
        when (statusFilter) {
            StatusFilter.TODAS -> disciplinesData
            StatusFilter.APROVADAS -> disciplinesData.filter { it.statusRegra70 == StatusRegra70.APROVADO_70_MAIS }
            StatusFilter.EM_EVOLUCAO -> disciplinesData.filter { it.statusRegra70 == StatusRegra70.EM_EVOLUCAO }
            StatusFilter.ABAIXO -> disciplinesData.filter {
                it.statusRegra70 == StatusRegra70.ABAIXO_DO_CORTE ||
                    (it.statusRegra70 == StatusRegra70.NAO_INICIADO && it.totalAnsweredQuestions > 0)
            }
        }
    }

    // Métricas gerais calculadas
    val totalQuestionsAnswered = remember(disciplinesData) {
        disciplinesData.sumOf { it.totalAnsweredQuestions }
    }
    val totalCorrectAnswers = remember(disciplinesData) {
        disciplinesData.sumOf { it.totalCorrectAnswers }
    }
    val globalAccuracyPercent = remember(totalQuestionsAnswered, totalCorrectAnswers) {
        if (totalQuestionsAnswered > 0) {
            ((totalCorrectAnswers.toDouble() / totalQuestionsAnswered.toDouble()) * 100).roundToInt().coerceIn(0, 100)
        } else 0
    }
    val approvedDisciplinesCount = remember(disciplinesData) {
        disciplinesData.count { it.atingeRegra70 || it.aproveitamentoGeral >= 70 }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("desempenho_dashboard_screen"),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Dashboard de Desempenho",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        )
                        Text(
                            text = "Monitoramento da Regra dos 70% • 11 Disciplinas",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PoliceGold
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("dashboard_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Resumo Executivo da Regra dos 70% (KPIs)
            item {
                ExecutiveSummaryCard(
                    globalAccuracyPercent = globalAccuracyPercent,
                    approvedDisciplinesCount = approvedDisciplinesCount,
                    totalDisciplinesCount = orderedDisciplines.size,
                    totalQuestionsAnswered = totalQuestionsAnswered,
                    totalCorrectAnswers = totalCorrectAnswers,
                    masteredPhases = regra70Stats.masteredPhases,
                    totalPhases = regra70Stats.totalPhases,
                    isDarkMode = isDarkMode
                )
            }

            // 2. Gráfico de Barras por Disciplina com Linha de Corte nos 70%
            item {
                BarChart70Card(
                    disciplines = orderedDisciplines,
                    disciplinesData = disciplinesData,
                    selectedMetric = selectedMetric,
                    onMetricChange = { selectedMetric = it },
                    highlightedDisciplineId = highlightedDisciplineId,
                    onBarClick = { discId ->
                        highlightedDisciplineId = if (highlightedDisciplineId == discId) null else discId
                    },
                    isDarkMode = isDarkMode
                )
            }

            // 3. Gráfico Horizontal de Comparação e Nível de Domínio
            item {
                HorizontalComparisonChartCard(
                    disciplinesData = disciplinesData,
                    selectedMetric = selectedMetric,
                    highlightedDisciplineId = highlightedDisciplineId,
                    onDisciplineClick = { discId ->
                        onSelectDiscipline(discId)
                    },
                    isDarkMode = isDarkMode
                )
            }

            // 4. Filtro por Situação da Disciplina
            item {
                Column {
                    Text(
                        text = "Detalhamento por Disciplina:",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        ),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatusFilter.entries.forEach { filter ->
                            val isSelected = statusFilter == filter
                            FilterChip(
                                selected = isSelected,
                                onClick = { statusFilter = filter },
                                label = { Text(filter.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = when (filter) {
                                        StatusFilter.APROVADAS -> PoliceSuccess
                                        StatusFilter.EM_EVOLUCAO -> PoliceGold
                                        StatusFilter.ABAIXO -> PoliceError
                                        StatusFilter.TODAS -> PoliceBlue
                                    },
                                    selectedLabelColor = if (filter == StatusFilter.EM_EVOLUCAO) Color.Black else Color.White
                                )
                            )
                        }
                    }
                }
            }

            // 5. Lista de Cards Individuais de Cada Matéria
            if (filteredData.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = TacticalSurface),
                        border = BorderStroke(1.dp, TacticalBorder)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.FilterAlt,
                                contentDescription = null,
                                tint = TextMuted,
                                modifier = Modifier.size(36.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Nenhuma disciplina nesta classificação",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Selecione o filtro 'Todas' para ver todas as 11 matérias do edital.",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                            )
                        }
                    }
                }
            } else {
                items(
                    items = filteredData,
                    key = { it.disciplineId }
                ) { materia ->
                    val isHighlighted = highlightedDisciplineId == materia.disciplineId
                    DisciplinePerformanceDetailCard(
                        materia = materia,
                        isHighlighted = isHighlighted,
                        onOpenDiscipline = { onSelectDiscipline(materia.disciplineId) },
                        isDarkMode = isDarkMode
                    )
                }
            }
        }
    }
}

/**
 * Card de Resumo Executivo com os 4 principais indicadores táticos.
 */
@Composable
private fun ExecutiveSummaryCard(
    globalAccuracyPercent: Int,
    approvedDisciplinesCount: Int,
    totalDisciplinesCount: Int,
    totalQuestionsAnswered: Int,
    totalCorrectAnswers: Int,
    masteredPhases: Int,
    totalPhases: Int,
    isDarkMode: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("executive_summary_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = TacticalSurface
        ),
        border = BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(PoliceGold.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Analytics,
                            contentDescription = null,
                            tint = PoliceGold,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "STATUS GERAL DO EDITAL",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PoliceGold,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                        )
                        Text(
                            text = if (globalAccuracyPercent >= 70) "Desempenho no Padrão de Aprovação" else "Em Busca da Regra dos 70%",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (globalAccuracyPercent >= 70) PoliceSuccess.copy(alpha = 0.2f) else PoliceGold.copy(alpha = 0.2f),
                    border = BorderStroke(
                        1.dp,
                        if (globalAccuracyPercent >= 70) PoliceSuccess else PoliceGold
                    )
                ) {
                    Text(
                        text = "$globalAccuracyPercent% Acertos",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = if (globalAccuracyPercent >= 70) PoliceSuccess else PoliceGold
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Grid 2x2 com métricas táticas
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                KpiMetricItem(
                    title = "Meta dos 70%",
                    value = "$approvedDisciplinesCount / $totalDisciplinesCount",
                    subtitle = "Disciplinas Aprovadas",
                    accentColor = if (approvedDisciplinesCount >= 8) PoliceSuccess else PoliceGold,
                    modifier = Modifier.weight(1f)
                )

                KpiMetricItem(
                    title = "Questões Feitas",
                    value = "$totalQuestionsAnswered",
                    subtitle = "$totalCorrectAnswers acertos",
                    accentColor = PoliceBlue,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                KpiMetricItem(
                    title = "Fases Dominadas",
                    value = "$masteredPhases / $totalPhases",
                    subtitle = "Com nota ≥ 70%",
                    accentColor = if (masteredPhases > 0) PoliceSuccess else TextSecondary,
                    modifier = Modifier.weight(1f)
                )

                KpiMetricItem(
                    title = "Linha de Corte",
                    value = "70.0%",
                    subtitle = "Padrão Carreiras Policiais",
                    accentColor = PoliceGold,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun KpiMetricItem(
    title: String,
    value: String,
    subtitle: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = TacticalSurfaceVariant.copy(alpha = 0.6f),
        border = BorderStroke(0.5.dp, TacticalBorder),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = TextMuted,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = accentColor,
                    fontSize = 17.sp
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = TextSecondary,
                    fontSize = 10.sp
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Card contendo o Gráfico de Barras nativo (Canvas) com a linha de corte dos 70%.
 * Inspirado visualmente na biblioteca Recharts (BarChart + ReferenceLine y=70).
 */
@Composable
private fun BarChart70Card(
    disciplines: List<DisciplineEntity>,
    disciplinesData: List<MateriaAproveitamento>,
    selectedMetric: ChartMetricType,
    onMetricChange: (ChartMetricType) -> Unit,
    highlightedDisciplineId: String?,
    onBarClick: (String) -> Unit,
    isDarkMode: Boolean
) {
    val animationProgress = remember { Animatable(0f) }
    LaunchedEffect(selectedMetric) {
        animationProgress.snapTo(0f)
        animationProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 800)
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("bar_chart_70_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = TacticalSurface),
        border = BorderStroke(1.dp, TacticalBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Cabeçalho do Gráfico e Seletor de Métrica
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "GRÁFICO DE BARRAS POR DISCIPLINA",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PoliceGold,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "CORTE 70%",
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = PoliceGold,
                                    fontSize = 9.sp
                                )
                            )
                        }
                    }
                    Text(
                        text = selectedMetric.label,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = TextSecondary,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }

                // Alternador de Métrica
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(TacticalSurfaceVariant)
                        .padding(2.dp)
                ) {
                    ChartMetricType.entries.forEach { metric ->
                        val isSelected = selectedMetric == metric
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (isSelected) PoliceGoldDark else Color.Transparent)
                                .clickable { onMetricChange(metric) }
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = metric.shortLabel,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) Color.White else TextSecondary,
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Legenda das Cores do Gráfico
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ChartLegendItem(color = PoliceSuccess, label = "≥ 70% Aprovado")
                ChartLegendItem(color = PoliceGold, label = "50-69% Evolução")
                ChartLegendItem(color = PoliceError, label = "< 50% Alerta")
                ChartLegendItem(color = TextMuted, label = "Sem Dados")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Área de Desenho do Gráfico com Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(TacticalDarkBg)
                    .padding(horizontal = 8.dp, vertical = 10.dp)
            ) {
                Canvas(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val canvasWidth = size.width
                    val canvasHeight = size.height

                    // Espaçamento e margens dos eixos
                    val leftPadding = 42.dp.toPx()
                    val bottomPadding = 30.dp.toPx()
                    val topPadding = 16.dp.toPx()
                    val rightPadding = 12.dp.toPx()

                    val chartWidth = canvasWidth - leftPadding - rightPadding
                    val chartHeight = canvasHeight - topPadding - bottomPadding

                    // 1. Linhas de grade horizontais (0%, 25%, 50%, 75%, 100%)
                    val gridSteps = listOf(0, 25, 50, 75, 100)
                    gridSteps.forEach { stepPercent ->
                        val y = topPadding + chartHeight * (1f - (stepPercent / 100f))

                        drawLine(
                            color = TacticalBorder.copy(alpha = 0.4f),
                            start = Offset(leftPadding, y),
                            end = Offset(canvasWidth - rightPadding, y),
                            strokeWidth = 1.dp.toPx()
                        )

                        // Rótulos do eixo Y
                        drawContext.canvas.nativeCanvas.apply {
                            val paint = android.graphics.Paint().apply {
                                color = android.graphics.Color.parseColor("#94A3B8")
                                textSize = 9.sp.toPx()
                                textAlign = android.graphics.Paint.Align.RIGHT
                                isAntiAlias = true
                            }
                            drawText("$stepPercent%", leftPadding - 6.dp.toPx(), y + 3.dp.toPx(), paint)
                        }
                    }

                    // 2. Linha de Corte Referencial dos 70% (Dashed Golden Line estilo ReferenceLine do Recharts)
                    val y70 = topPadding + chartHeight * (1f - 0.70f)
                    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)

                    drawLine(
                        color = PoliceGold,
                        start = Offset(leftPadding, y70),
                        end = Offset(canvasWidth - rightPadding, y70),
                        strokeWidth = 2.dp.toPx(),
                        pathEffect = pathEffect
                    )

                    // Rótulo da linha de corte 70%
                    drawContext.canvas.nativeCanvas.apply {
                        val paint = android.graphics.Paint().apply {
                            color = android.graphics.Color.parseColor("#D4AF37")
                            textSize = 9.sp.toPx()
                            typeface = android.graphics.Typeface.DEFAULT_BOLD
                            textAlign = android.graphics.Paint.Align.RIGHT
                            isAntiAlias = true
                        }
                        drawText("META 70%", canvasWidth - rightPadding - 4.dp.toPx(), y70 - 4.dp.toPx(), paint)
                    }

                    // 3. Desenho das 11 Barras por Disciplina
                    val totalBars = disciplines.size
                    if (totalBars > 0) {
                        val barSpacing = chartWidth / totalBars
                        val barWidth = (barSpacing * 0.65f).coerceAtLeast(10.dp.toPx())

                        disciplines.forEachIndexed { index, disc ->
                            val materia = disciplinesData.find { it.disciplineId == disc.disciplineId }
                            val rawValue = when (selectedMetric) {
                                ChartMetricType.TAXA_ACERTOS -> materia?.taxaAcertoQuestoes ?: 0
                                ChartMetricType.APROVEITAMENTO_GERAL -> materia?.aproveitamentoGeral ?: 0
                            }

                            val animatedValue = rawValue * animationProgress.value
                            val barHeightFraction = (animatedValue / 100f).coerceIn(0f, 1f)
                            val barHeight = chartHeight * barHeightFraction

                            val barLeft = leftPadding + (index * barSpacing) + ((barSpacing - barWidth) / 2f)
                            val barTop = topPadding + chartHeight - barHeight

                            val isHighlighted = highlightedDisciplineId == disc.disciplineId

                            // Cor da barra com base no patamar da Regra dos 70%
                            val barColor = when {
                                rawValue >= 70 -> PoliceSuccess
                                rawValue >= 50 -> PoliceGold
                                rawValue > 0 -> PoliceError
                                else -> TacticalBorder.copy(alpha = 0.5f)
                            }

                            val finalBarColor = if (isHighlighted) Color.White else barColor

                            // Fundo cinza translúcido da barra (track)
                            drawRoundRect(
                                color = TacticalSurfaceVariant.copy(alpha = 0.3f),
                                topLeft = Offset(barLeft, topPadding),
                                size = Size(barWidth, chartHeight),
                                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                            )

                            // Barra preenchida
                            if (barHeight > 0) {
                                drawRoundRect(
                                    color = finalBarColor,
                                    topLeft = Offset(barLeft, barTop),
                                    size = Size(barWidth, barHeight),
                                    cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                                )
                            }

                            // Rótulo da porcentagem acima da barra (se houver valor)
                            if (rawValue > 0) {
                                drawContext.canvas.nativeCanvas.apply {
                                    val paint = android.graphics.Paint().apply {
                                        color = if (rawValue >= 70) android.graphics.Color.parseColor("#4CAF50") else android.graphics.Color.WHITE
                                        textSize = 8.5f.sp.toPx()
                                        typeface = android.graphics.Typeface.DEFAULT_BOLD
                                        textAlign = android.graphics.Paint.Align.CENTER
                                        isAntiAlias = true
                                    }
                                    drawText("${rawValue}%", barLeft + (barWidth / 2f), (barTop - 4.dp.toPx()).coerceAtLeast(topPadding), paint)
                                }
                            }

                            // Sigla da Matéria no Eixo X
                            val shortLabel = disc.shortName.take(4).uppercase()
                            drawContext.canvas.nativeCanvas.apply {
                                val paint = android.graphics.Paint().apply {
                                    color = if (isHighlighted) android.graphics.Color.parseColor("#D4AF37") else android.graphics.Color.parseColor("#94A3B8")
                                    textSize = 8.5f.sp.toPx()
                                    typeface = if (isHighlighted) android.graphics.Typeface.DEFAULT_BOLD else android.graphics.Typeface.DEFAULT
                                    textAlign = android.graphics.Paint.Align.CENTER
                                    isAntiAlias = true
                                }
                                drawText(shortLabel, barLeft + (barWidth / 2f), canvasHeight - 8.dp.toPx(), paint)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Dica: Toque em qualquer disciplina abaixo para abrir seus tópicos e praticar as questões até atingir a margem de 70%.",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = TextMuted,
                    fontSize = 11.sp
                )
            )
        }
    }
}

@Composable
private fun ChartLegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = TextSecondary,
                fontSize = 10.sp
            )
        )
    }
}

/**
 * Card com barras horizontais detalhadas para facilitar a leitura no smartphone.
 */
@Composable
private fun HorizontalComparisonChartCard(
    disciplinesData: List<MateriaAproveitamento>,
    selectedMetric: ChartMetricType,
    highlightedDisciplineId: String?,
    onDisciplineClick: (String) -> Unit,
    isDarkMode: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("horizontal_comparison_chart_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = TacticalSurface),
        border = BorderStroke(1.dp, TacticalBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "VISUALIZAÇÃO COMPARATIVA COMPLETA",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PoliceGold,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                )

                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = TacticalSurfaceVariant
                ) {
                    Text(
                        text = "11 MATÉRIAS",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextSecondary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        ),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            disciplinesData.forEach { materia ->
                val value = when (selectedMetric) {
                    ChartMetricType.TAXA_ACERTOS -> materia.taxaAcertoQuestoes
                    ChartMetricType.APROVEITAMENTO_GERAL -> materia.aproveitamentoGeral
                }
                val isApproved = value >= 70
                val barFraction = (value / 100f).coerceIn(0f, 1f)

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onDisciplineClick(materia.disciplineId) }
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (isApproved) Icons.Default.CheckCircle else Icons.Default.Security,
                                contentDescription = null,
                                tint = if (isApproved) PoliceSuccess else if (value >= 50) PoliceGold else TextMuted,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = materia.disciplineTitle,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "$value%",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (isApproved) PoliceSuccess else if (value >= 50) PoliceGold else PoliceError
                                )
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (isApproved) "(+${value - 70}%)" else if (value > 0) "(-${70 - value}%)" else "(--)",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 9.sp,
                                    color = if (isApproved) PoliceSuccess.copy(alpha = 0.8f) else TextMuted
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Barra horizontal customizada com marcador referencial de 70%
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(TacticalDarkBg)
                    ) {
                        // Barra preenchida
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(barFraction)
                                .height(10.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(
                                    when {
                                        value >= 70 -> PoliceSuccess
                                        value >= 50 -> PoliceGold
                                        value > 0 -> PoliceError
                                        else -> Color.Transparent
                                    }
                                )
                        )

                        // Marcador da Linha dos 70%
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.70f)
                                .height(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .width(2.dp)
                                    .height(10.dp)
                                    .background(PoliceGold)
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Card individual com métricas ricas de uma matéria específica.
 */
@Composable
private fun DisciplinePerformanceDetailCard(
    materia: MateriaAproveitamento,
    isHighlighted: Boolean,
    onOpenDiscipline: () -> Unit,
    isDarkMode: Boolean
) {
    val isApproved = materia.statusRegra70 == StatusRegra70.APROVADO_70_MAIS || materia.aproveitamentoGeral >= 70
    val statusColor = when (materia.statusRegra70) {
        StatusRegra70.APROVADO_70_MAIS -> PoliceSuccess
        StatusRegra70.EM_EVOLUCAO -> PoliceGold
        StatusRegra70.ABAIXO_DO_CORTE -> PoliceError
        StatusRegra70.NAO_INICIADO -> TextMuted
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("discipline_perf_card_${materia.disciplineId}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = TacticalSurface),
        border = BorderStroke(
            if (isHighlighted || isApproved) 1.5.dp else 1.dp,
            if (isApproved) PoliceSuccess.copy(alpha = 0.6f) else if (isHighlighted) PoliceGold else TacticalBorder
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = statusColor.copy(alpha = 0.15f),
                        modifier = Modifier.size(34.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isApproved) Icons.Default.CheckCircle else Icons.Default.Security,
                                contentDescription = null,
                                tint = statusColor,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = materia.disciplineTitle,
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        )
                        Text(
                            text = materia.statusRegra70.rotulo,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = statusColor,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = statusColor.copy(alpha = 0.15f),
                    border = BorderStroke(1.dp, statusColor.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "${materia.taxaAcertoQuestoes}%",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = statusColor
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Barra de progresso linear
            LinearProgressIndicator(
                progress = { (materia.taxaAcertoQuestoes / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = statusColor,
                trackColor = TacticalDarkBg
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Detalhamento de Questões
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${materia.totalAnsweredQuestions} questões respondidas (${materia.totalCorrectAnswers} acertos / ${materia.totalWrongAnswers} erros)",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                )

                if (materia.distanceTo70 > 0 && materia.totalAnsweredQuestions > 0) {
                    Text(
                        text = "Faltam ${materia.distanceTo70}% p/ 70%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceGold,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    )
                } else if (materia.marginAbove70 > 0) {
                    Text(
                        text = "+${materia.marginAbove70}% acima do corte",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceSuccess,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    )
                }
            }

            // Diagnóstico e Botão de Ação
            if (materia.statusDiagnostico.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = materia.statusDiagnostico,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextMuted,
                        fontSize = 11.sp,
                        lineHeight = 16.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Button(
                    onClick = onOpenDiscipline,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isApproved) PoliceSuccess else PoliceGoldDark,
                        contentColor = if (isApproved) Color.Black else Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = if (isApproved) "Revisar Matéria" else "Praticar Matéria",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}
