package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.DailyCheckInManager
import com.example.data.QuestionRepository
import com.example.data.db.AppDatabase
import com.example.model.Screen
import com.example.ui.screens.CadernoDeErrosScreen
import com.example.ui.screens.ErrorFlashcardsScreen
import com.example.ui.screens.ErrorReviewCompletedScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PhaseResultScreen
import com.example.ui.screens.PhaseSelectionScreen
import com.example.ui.screens.QuizPlayScreen
import com.example.ui.screens.VadeMecumScreen
import com.example.ui.theme.FasePolicialTheme
import com.example.ui.theme.TacticalDarkBg
import com.example.viewmodel.QuizViewModel
import com.example.viewmodel.QuizViewModelFactory
import com.example.viewmodel.SimuladoViewModel
import com.example.viewmodel.SimuladoViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = (application as? FasePolicialApplication)?.repository
            ?: QuestionRepository(AppDatabase.buildDatabase(applicationContext), applicationContext)
        val checkInManager = DailyCheckInManager(applicationContext)

        setContent {
            val viewModel: QuizViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
                factory = QuizViewModelFactory(repository, checkInManager)
            )
            val simuladoViewModel: SimuladoViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
                factory = SimuladoViewModelFactory(repository, checkInManager)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            val isDarkMode = uiState.isDarkMode

            FasePolicialTheme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.material3.MaterialTheme.colorScheme.background
                ) {
                    AnimatedContent(
                        targetState = uiState.screen,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "screen_transition"
                    ) { targetScreen ->
                        when (targetScreen) {
                            is Screen.Home -> {
                                HomeScreen(
                                    disciplines = uiState.disciplines,
                                    editalStats = uiState.editalStats,
                                    regra70Stats = uiState.regra70Stats,
                                    allPhases = uiState.allPhases,
                                    editalProgresso = uiState.editalProgresso,
                                    wrongQuestionsCount = uiState.wrongQuestionsCount,
                                    isDarkMode = isDarkMode,
                                    checkInState = uiState.checkInState,
                                    checkInMessage = uiState.checkInMessage,
                                    onToggleStudyTimer = { viewModel.toggleStudyTimer() },
                                    onComplete15MinutesStudy = { viewModel.complete15MinutesStudy() },
                                    onPerformCheckIn = { viewModel.performCheckIn() },
                                    onDismissCheckInMessage = { viewModel.dismissCheckInMessage() },
                                    onDismissTodayCheckIn = { viewModel.dismissTodayCheckIn() },
                                    onToggleTheme = { viewModel.toggleTheme() },
                                    onSetDarkMode = { isDark -> viewModel.setDarkMode(isDark) },
                                    onSelectDiscipline = { disciplineId ->
                                        viewModel.selectDiscipline(disciplineId)
                                    },
                                    onSelectPhaseDirectly = { disciplineId, phaseId ->
                                        viewModel.startPhaseDirectly(disciplineId, phaseId)
                                    },
                                    onResetPhasesAdmin = {
                                        viewModel.resetPhasesAdmin()
                                    },
                                    onOpenErrorFlashcards = {
                                        viewModel.startErrorFlashcards()
                                    },
                                    onOpenCadernoDeErros = {
                                        viewModel.openCadernoDeErros()
                                    },
                                    onOpenVadeMecum = { page ->
                                        viewModel.openVadeMecum(page)
                                    },
                                    onOpenTimeAttack = { discId, secs, count ->
                                        viewModel.openTimeAttack(discId, secs, count)
                                    },
                                    offlineSummary = uiState.offlineSummary,
                                    onSyncOrVerifyOffline = {
                                        viewModel.syncAndVerifyOfflineStorage()
                                    },
                                    offlineSyncMessage = uiState.offlineSyncMessage,
                                    onDismissOfflineSyncMessage = {
                                        viewModel.dismissOfflineSyncMessage()
                                    },
                                    onOpenBancoQuestoes = {
                                        viewModel.openBancoQuestoes()
                                    },
                                    onOpenDesempenhoDashboard = {
                                        viewModel.openDesempenhoDashboard()
                                    }
                                )
                            }

                            is Screen.PhaseSelection -> {
                                PhaseSelectionScreen(
                                    discipline = uiState.selectedDiscipline,
                                    phases = uiState.phases,
                                    materiaAproveitamento = uiState.selectedMateriaAproveitamento,
                                    onSelectPhase = { phaseId ->
                                        viewModel.startPhase(phaseId)
                                    },
                                    onBackClick = {
                                        viewModel.backToHome()
                                    },
                                    onOpenBancoQuestoes = { discId ->
                                        viewModel.openBancoQuestoes(discId)
                                    }
                                )
                            }

                            is Screen.Playing -> {
                                androidx.compose.runtime.LaunchedEffect(targetScreen.disciplineId, targetScreen.phaseId, targetScreen.customQuestions) {
                                    if (targetScreen.customQuestions != null && targetScreen.customQuestions.isNotEmpty()) {
                                        simuladoViewModel.startSimuladoCustomTopic(
                                            disciplineId = targetScreen.disciplineId,
                                            topicTitle = targetScreen.customTitle ?: "Estudo do Dia",
                                            questions = targetScreen.customQuestions
                                        )
                                    } else {
                                        simuladoViewModel.startSimulado(targetScreen.disciplineId, targetScreen.phaseId)
                                    }
                                }

                                QuizPlayScreen(
                                    viewModel = simuladoViewModel,
                                    onBackClick = {
                                        if (targetScreen.customQuestions != null) {
                                            viewModel.openBancoQuestoes(targetScreen.disciplineId)
                                        } else {
                                            viewModel.backToPhaseSelection()
                                        }
                                    },
                                    onPhaseFinished = { summary ->
                                        viewModel.showPhaseResult(summary)
                                    }
                                )
                            }

                            is Screen.PhaseResult -> {
                                PhaseResultScreen(
                                    summary = targetScreen.summary,
                                    onNextPhase = { nextPhaseId ->
                                        viewModel.startNextPhase(nextPhaseId)
                                    },
                                    onRetry = {
                                        viewModel.retryCurrentPhase()
                                    },
                                    onBackToPhaseMap = {
                                        viewModel.backToPhaseSelection()
                                    },
                                    onBackToHome = {
                                        viewModel.backToHome()
                                    },
                                    onOpenCadernoDeErros = {
                                        viewModel.openCadernoDeErros()
                                    }
                                )
                            }

                            is Screen.ErrorFlashcards -> {
                                ErrorFlashcardsScreen(
                                    currentQuestion = uiState.currentWrongQuestion,
                                    currentIndex = uiState.currentWrongQuestionIndex,
                                    totalErrors = uiState.wrongQuestions.size,
                                    isFlipped = uiState.isFlashcardFlipped,
                                    onFlip = {
                                        viewModel.flipFlashcard()
                                    },
                                    onMastered = { questionId ->
                                        viewModel.markErrorAsMastered(questionId)
                                    },
                                    onKeepForReview = {
                                        viewModel.keepErrorForReview()
                                    },
                                    onBackToHome = {
                                        viewModel.backToHome()
                                    }
                                )
                            }

                            is Screen.ErrorReviewCompleted -> {
                                ErrorReviewCompletedScreen(
                                    totalReviewed = targetScreen.totalReviewed,
                                    masteredCount = targetScreen.masteredCount,
                                    remainingErrors = targetScreen.remainingErrors,
                                    onBackToHome = {
                                        viewModel.backToHome()
                                    }
                                )
                            }

                            is Screen.CadernoDeErros -> {
                                CadernoDeErrosScreen(
                                    mistakes = uiState.cadernoDeErrosList,
                                    disciplines = uiState.disciplines,
                                    isDarkMode = isDarkMode,
                                    onDeleteMistake = { item ->
                                        viewModel.deleteCadernoErro(item)
                                    },
                                    onClearAll = {
                                        viewModel.clearAllCadernoDeErros()
                                    },
                                    onStartFlashcards = {
                                        viewModel.startErrorFlashcards()
                                    },
                                    onToggleResolveMistake = { item ->
                                        viewModel.toggleMistakeResolved(item)
                                    },
                                    onBackToHome = {
                                        viewModel.backToHome()
                                    }
                                )
                            }

                            is Screen.VadeMecum -> {
                                VadeMecumScreen(
                                    initialPage = targetScreen.initialPage,
                                    isAppDarkMode = isDarkMode,
                                    onBackClick = {
                                        viewModel.backToHome()
                                    }
                                )
                            }

                            is Screen.TimeAttack -> {
                                val targetDiscipline = targetScreen.disciplineId ?: uiState.selectedDiscipline?.disciplineId ?: "contabilidade"
                                val targetPhase = uiState.phases.firstOrNull()?.id ?: "${targetDiscipline}_fase_1"
                                androidx.compose.runtime.LaunchedEffect(targetDiscipline, targetPhase) {
                                    simuladoViewModel.setQuestionTimeLimit(targetScreen.secondsPerQuestion)
                                    simuladoViewModel.startSimulado(targetDiscipline, targetPhase)
                                }

                                QuizPlayScreen(
                                    viewModel = simuladoViewModel,
                                    onBackClick = {
                                        viewModel.backToHome()
                                    },
                                    onPhaseFinished = { summary ->
                                        viewModel.showPhaseResult(summary)
                                    }
                                )
                            }

                            is Screen.BancoQuestoes -> {
                                com.example.ui.screens.BancoQuestoesScreen(
                                    allQuestions = uiState.allQuestions,
                                    disciplines = uiState.disciplines,
                                    allPhases = uiState.allPhases,
                                    initialDisciplineId = targetScreen.initialDisciplineId,
                                    initialPhaseId = targetScreen.initialPhaseId,
                                    isDarkMode = isDarkMode,
                                    onStartTopicStudy = { topicTitle, questions ->
                                        viewModel.startCustomTopicStudy(
                                            disciplineId = targetScreen.initialDisciplineId,
                                            topicTitle = topicTitle,
                                            questions = questions
                                        )
                                    },
                                    onToggleBookmarkError = { question ->
                                        viewModel.toggleQuestionBookmark(question)
                                    },
                                    onBackClick = {
                                        viewModel.backToHome()
                                    }
                                )
                            }

                            is Screen.DesempenhoDashboard -> {
                                com.example.ui.screens.DesempenhoDashboardScreen(
                                    disciplines = uiState.disciplines,
                                    materiasAproveitamento = uiState.materiasAproveitamento,
                                    regra70Stats = uiState.regra70Stats,
                                    allPhases = uiState.allPhases,
                                    allQuestions = uiState.allQuestions,
                                    isDarkMode = isDarkMode,
                                    onSelectDiscipline = { discId ->
                                        viewModel.selectDiscipline(discId)
                                    },
                                    onBackClick = {
                                        viewModel.backToHome()
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
