package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Timer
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.QuestionEntity
import com.example.ui.components.AlternativeItem
import com.example.ui.components.LegalJustificationPanel
import com.example.ui.components.PomodoroTimerWidget
import com.example.ui.components.QuestionProgressBar
import com.example.ui.components.SimuladoModeTimerWidget
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalBorder
import com.example.ui.theme.TacticalDarkBg
import com.example.ui.theme.TacticalSurface
import com.example.ui.theme.TacticalSurfaceVariant
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.PhaseSummary
import com.example.viewmodel.SimuladoNavigationEvent
import com.example.viewmodel.SimuladoViewModel
import kotlinx.coroutines.flow.collectLatest

import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Warning
import com.example.ui.components.TimeAttackTimerWidget

enum class StudyTimerMode {
    POMODORO,
    SIMULADO,
    TIME_ATTACK
}

/**
 * Sobrecarga reativa que consome o SimuladoViewModel via StateFlow.
 * Permite que a tela reaja diretamente e em tempo real às alterações de progresso, pontuação e cronômetro.
 */
@Composable
fun QuizPlayScreen(
    viewModel: SimuladoViewModel,
    onBackClick: () -> Unit,
    onPhaseFinished: (PhaseSummary) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.navigationEvents.collectLatest { event ->
            when (event) {
                is SimuladoNavigationEvent.PhaseCompleted -> onPhaseFinished(event.summary)
                is SimuladoNavigationEvent.ExitSimulado -> onBackClick()
            }
        }
    }

    if (uiState.isLoading) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = PoliceGold)
        }
        return
    }

    val currentQ = uiState.currentQuestion
    if (currentQ == null) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = uiState.errorMessage ?: "Carregando questões do simulado...",
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                style = MaterialTheme.typography.bodyLarge
            )
        }
        return
    }

    QuizPlayScreen(
        discipline = uiState.discipline,
        phase = uiState.phase,
        question = currentQ,
        currentIndex = uiState.progress.currentIndex,
        totalQuestions = uiState.progress.totalQuestions,
        selectedAlternative = uiState.selectedAlternative,
        hasAnswered = uiState.hasAnswered,
        correctCount = uiState.score.correctCount,
        wrongCount = uiState.score.wrongCount,
        scorePercentage = uiState.score.scorePercentage,
        cespeNetScore = uiState.score.pontosLiquidosCespe,
        elapsedSeconds = uiState.timer.elapsedSeconds,
        onSelectAlternative = { letter -> viewModel.selectAlternative(letter) },
        onNextQuestion = { viewModel.nextQuestion() },
        onBackClick = onBackClick,
        onForceSubmit = { viewModel.forceSubmit() },
        onQuestionTimedOut = { viewModel.onQuestionTimedOut() },
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizPlayScreen(
    discipline: DisciplineEntity?,
    phase: PhaseEntity?,
    question: QuestionEntity?,
    currentIndex: Int,
    totalQuestions: Int,
    selectedAlternative: String?,
    hasAnswered: Boolean,
    correctCount: Int,
    elapsedSeconds: Long,
    onSelectAlternative: (String) -> Unit,
    onNextQuestion: () -> Unit,
    onBackClick: () -> Unit,
    onForceSubmit: () -> Unit = {},
    onQuestionTimedOut: () -> Unit = {},
    initialTimerMode: StudyTimerMode = StudyTimerMode.POMODORO,
    wrongCount: Int = 0,
    scorePercentage: Int? = null,
    cespeNetScore: Int? = null,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackClick()
    }

    if (question == null) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Carregando questões...",
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                style = MaterialTheme.typography.bodyLarge
            )
        }
        return
    }

    val isCorrect = selectedAlternative?.equals(question.correctLetter, ignoreCase = true) == true
    val isLastQuestion = currentIndex >= totalQuestions - 1
    var activeTimerMode by rememberSaveable { mutableStateOf(initialTimerMode) }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("quiz_play_screen"),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = phase?.title ?: "Resolução de Questões",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            ),
                            maxLines = 1
                        )
                        Text(
                            text = discipline?.title ?: "Carreiras Policiais",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PoliceGold
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("quiz_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar ao Mapa de Fases",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            // Sticky Bottom Button (Próxima Questão)
            AnimatedVisibility(
                visible = hasAnswered,
                enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 })
            ) {
                Surface(
                    color = TacticalSurfaceVariant,
                    tonalElevation = 8.dp,
                    border = BorderStroke(1.dp, TacticalBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Button(
                            onClick = onNextQuestion,
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 56.dp)
                                .testTag("next_question_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isCorrect) PoliceSuccess else PoliceGold,
                                contentColor = Color.Black
                            )
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = if (isLastQuestion) "Finalizar Fase e Ver Resultado" else "Próxima Questão",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Thin horizontal progress bar at top + pacing timer + reactive score
            QuestionProgressBar(
                currentIndex = currentIndex,
                totalQuestions = totalQuestions,
                elapsedSeconds = elapsedSeconds,
                correctCount = correctCount,
                wrongCount = wrongCount,
                scorePercentage = scorePercentage,
                cespeNetScore = cespeNetScore
            )

            // Seletor de Modo: Foco Pomodoro vs Simulado Geral vs Ataque Contra o Tempo
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Tab 1: Pomodoro
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { activeTimerMode = StudyTimerMode.POMODORO }
                        .testTag("mode_pomodoro_tab"),
                    shape = RoundedCornerShape(8.dp),
                    color = if (activeTimerMode == StudyTimerMode.POMODORO) PoliceGold.copy(alpha = 0.2f) else TacticalSurfaceVariant.copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, if (activeTimerMode == StudyTimerMode.POMODORO) PoliceGold else TacticalBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = null,
                            tint = if (activeTimerMode == StudyTimerMode.POMODORO) PoliceGold else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = "Pomodoro",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (activeTimerMode == StudyTimerMode.POMODORO) FontWeight.Bold else FontWeight.Normal,
                                color = if (activeTimerMode == StudyTimerMode.POMODORO) PoliceGold else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            ),
                            maxLines = 1
                        )
                    }
                }

                // Tab 2: Simulado Oficial
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { activeTimerMode = StudyTimerMode.SIMULADO }
                        .testTag("mode_simulado_tab"),
                    shape = RoundedCornerShape(8.dp),
                    color = if (activeTimerMode == StudyTimerMode.SIMULADO) Color(0xFFEF4444).copy(alpha = 0.2f) else TacticalSurfaceVariant.copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, if (activeTimerMode == StudyTimerMode.SIMULADO) Color(0xFFEF4444) else TacticalBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = if (activeTimerMode == StudyTimerMode.SIMULADO) Color(0xFFEF4444) else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = "Simulado",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (activeTimerMode == StudyTimerMode.SIMULADO) FontWeight.Bold else FontWeight.Normal,
                                color = if (activeTimerMode == StudyTimerMode.SIMULADO) Color(0xFFEF4444) else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            ),
                            maxLines = 1
                        )
                    }
                }

                // Tab 3: Ataque Contra o Tempo
                Surface(
                    modifier = Modifier
                        .weight(1.2f)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { activeTimerMode = StudyTimerMode.TIME_ATTACK }
                        .testTag("mode_time_attack_tab"),
                    shape = RoundedCornerShape(8.dp),
                    color = if (activeTimerMode == StudyTimerMode.TIME_ATTACK) Color(0xFF38BDF8).copy(alpha = 0.25f) else TacticalSurfaceVariant.copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, if (activeTimerMode == StudyTimerMode.TIME_ATTACK) Color(0xFF38BDF8) else TacticalBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bolt,
                            contentDescription = null,
                            tint = if (activeTimerMode == StudyTimerMode.TIME_ATTACK) Color(0xFF38BDF8) else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = "Contra o Tempo ⚡",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (activeTimerMode == StudyTimerMode.TIME_ATTACK) FontWeight.ExtraBold else FontWeight.Normal,
                                color = if (activeTimerMode == StudyTimerMode.TIME_ATTACK) Color(0xFF38BDF8) else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            ),
                            maxLines = 1
                        )
                    }
                }
            }

            AnimatedVisibility(visible = activeTimerMode == StudyTimerMode.POMODORO) {
                PomodoroTimerWidget(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
                )
            }

            AnimatedVisibility(visible = activeTimerMode == StudyTimerMode.SIMULADO) {
                SimuladoModeTimerWidget(
                    totalQuestions = totalQuestions,
                    onTimeExpiredForceSubmit = onForceSubmit,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
                )
            }

            AnimatedVisibility(visible = activeTimerMode == StudyTimerMode.TIME_ATTACK) {
                TimeAttackTimerWidget(
                    questionIndex = currentIndex,
                    hasAnswered = hasAnswered,
                    onTimeExpired = onQuestionTimedOut,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Statement Card
                item {
                    QuestionStatementCard(
                        statement = question.statement,
                        disciplineTitle = discipline?.title ?: "Direito"
                    )
                }

                // Banner de Alerta quando o Tempo Esgotar no Modo Contra o Tempo
                if (selectedAlternative == "TEMPO_ESGOTADO") {
                    item {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFEF4444).copy(alpha = 0.15f),
                            border = BorderStroke(1.dp, Color(0xFFEF4444).copy(alpha = 0.6f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("question_timeout_banner")
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFEF4444).copy(alpha = 0.25f),
                                    modifier = Modifier.size(34.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.Warning,
                                            contentDescription = null,
                                            tint = Color(0xFFEF4444),
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Column {
                                    Text(
                                        text = "⏰ Tempo Esgotado Nesta Questão!",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFFEF4444)
                                        )
                                    )
                                    Text(
                                        text = "O cronômetro da questão zerou antes da sua marcação. A fundamentação e o gabarito foram desbloqueados para seu estudo tático.",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                // Alternatives (A to E)
                items(
                    items = question.alternatives,
                    key = { it.letter }
                ) { alt ->
                    AlternativeItem(
                        alternative = alt,
                        isSelected = selectedAlternative == alt.letter,
                        isCorrect = alt.letter.equals(question.correctLetter, ignoreCase = true),
                        hasAnswered = hasAnswered,
                        onSelect = { onSelectAlternative(alt.letter) }
                    )
                }

                // Legal Justification Flashcard Panel
                item {
                    LegalJustificationPanel(
                        visible = hasAnswered,
                        isCorrectAnswer = isCorrect,
                        correctLetter = question.correctLetter,
                        legalBasis = question.legalBasis,
                        legalArticleOrPrecedent = question.legalArticleOrPrecedent,
                        wrongAlternativesReasons = question.wrongAlternativesReasons
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(30.dp))
                }
            }
        }
    }
}

@Composable
private fun QuestionStatementCard(
    statement: String,
    disciplineTitle: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("question_statement_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = TacticalSurface),
        border = BorderStroke(1.dp, TacticalBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = PoliceGold.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = "PADRÃO POLICIAL",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = PoliceGold,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Text(
                    text = "• $disciplineTitle",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextSecondary
                    )
                )
            }

            Text(
                text = statement,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = TextPrimary,
                    fontSize = 17.sp,
                    lineHeight = 25.sp,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}
