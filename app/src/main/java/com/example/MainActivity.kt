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
import com.example.ui.screens.LoginScreen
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
        val medalhaStatsTracker = com.example.data.MedalhaStatsTracker(applicationContext)
        val userManager = com.example.data.UserManager(applicationContext)

        setContent {
            val viewModel: QuizViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
                factory = QuizViewModelFactory(repository, checkInManager, medalhaStatsTracker, userManager)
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
                            is Screen.Login -> {
                                LoginScreen(
                                    isDarkMode = isDarkMode,
                                    presetAccounts = viewModel.getPresetTestAccounts(),
                                    onLogin = { email, password ->
                                        viewModel.login(email, password)
                                    },
                                    onRegister = { name, email, password, role ->
                                        viewModel.registerUser(name, email, password, role)
                                    },
                                    onToggleTheme = {
                                        viewModel.toggleTheme()
                                    }
                                )
                            }

                            is Screen.Home -> {
                                HomeScreen(
                                    disciplines = uiState.disciplines,
                                    editalStats = uiState.editalStats,
                                    regra70Stats = uiState.regra70Stats,
                                    allPhases = uiState.allPhases,
                                    editalProgresso = uiState.editalProgresso,
                                    medalhasStats = uiState.quadroMedalhasStats,
                                    wrongQuestionsCount = uiState.wrongQuestionsCount,
                                    currentUser = uiState.currentUser,
                                    allUsers = viewModel.getAllUsers(),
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
                                    onLogout = {
                                        viewModel.logout()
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
                                    }
                                )
                            }

                            is Screen.Playing -> {
                                androidx.compose.runtime.LaunchedEffect(targetScreen.disciplineId, targetScreen.phaseId) {
                                    simuladoViewModel.startSimulado(targetScreen.disciplineId, targetScreen.phaseId)
                                }

                                QuizPlayScreen(
                                    viewModel = simuladoViewModel,
                                    onBackClick = {
                                        viewModel.backToPhaseSelection()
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
                        }
                    }
                }
            }
        }
    }
}
