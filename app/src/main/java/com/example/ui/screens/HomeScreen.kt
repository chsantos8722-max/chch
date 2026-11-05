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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CheckCircle
import com.example.ui.components.TimeAttackConfigDialog
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
import androidx.compose.material.icons.filled.LocalFireDepartment
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.PhaseEntity
import com.example.model.EditalProgressStats
import com.example.model.EditalProgressoCompleto
import com.example.model.PatenteProgressoCalculator
import com.example.model.Regra70Calculator
import com.example.model.Regra70DominioStats
import com.example.data.OfflineStorageSummary
import com.example.ui.components.DailyCheckInCard
import com.example.ui.components.DominioRegra70Card
import com.example.ui.components.EditalOficialDialog
import com.example.ui.components.FasesAbertasCard
import com.example.ui.components.FasesVencidasCard
import com.example.ui.components.InsigniaMilitarPlatina
import com.example.ui.components.ModuleProgressTrackerCard
import com.example.ui.components.OfflinePersistenceStatusCard
import com.example.ui.components.PatenteCard
import com.example.ui.components.QuadroDeMedalhasDialog
import com.example.data.MedalhasManager
import com.example.model.MedalhaStats
import com.example.model.MedalhasCalculator
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceGold
import com.example.ui.theme.PoliceGoldDark
import com.example.ui.theme.PoliceGoldLight
import com.example.ui.theme.PoliceSuccess
import com.example.ui.theme.TacticalSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    disciplines: List<DisciplineEntity>,
    wrongQuestionsCount: Int,
    onSelectDiscipline: (String) -> Unit,
    onOpenErrorFlashcards: () -> Unit,
    onOpenCadernoDeErros: () -> Unit = {},
    onOpenVadeMecum: (Int) -> Unit = {},
    modifier: Modifier = Modifier,
    editalStats: EditalProgressStats = EditalProgressStats(),
    allPhases: List<PhaseEntity> = emptyList(),
    regra70Stats: Regra70DominioStats = Regra70Calculator.calculate(disciplines, allPhases),
    editalProgresso: EditalProgressoCompleto = PatenteProgressoCalculator.calcular(allPhases, disciplines),
    onSelectPhaseDirectly: (disciplineId: String, phaseId: String) -> Unit = { _, _ -> },
    onResetPhasesAdmin: () -> Unit = {},
    isDarkMode: Boolean = true,
    onToggleTheme: () -> Unit = {},
    onSetDarkMode: (Boolean) -> Unit = {},
    checkInState: com.example.model.DailyCheckInState = com.example.model.DailyCheckInState(),
    checkInMessage: String? = null,
    onToggleStudyTimer: () -> Unit = {},
    onComplete15MinutesStudy: () -> Unit = {},
    onPerformCheckIn: () -> Unit = {},
    onDismissCheckInMessage: () -> Unit = {},
    onDismissTodayCheckIn: () -> Unit = {},
    onOpenTimeAttack: (disciplineId: String?, secondsPerQuestion: Int, questionCount: Int) -> Unit = { _, _, _ -> },
    offlineSummary: OfflineStorageSummary = OfflineStorageSummary(),
    onSyncOrVerifyOffline: () -> Unit = {},
    offlineSyncMessage: String? = null,
    onDismissOfflineSyncMessage: () -> Unit = {},
    onOpenBancoQuestoes: () -> Unit = {},
    onOpenDesempenhoDashboard: () -> Unit = {}
) {
    var showThemeSelector by rememberSaveable { mutableStateOf(false) }
    var showPatenteCard by rememberSaveable { mutableStateOf(false) }
    var showFasesVencidasDialog by rememberSaveable { mutableStateOf(false) }
    var showFasesAbertasDialog by rememberSaveable { mutableStateOf(false) }
    var showRegra70Dialog by rememberSaveable { mutableStateOf(false) }
    var showCheckInDialog by rememberSaveable { mutableStateOf(false) }
    var showAdminResetDialog by rememberSaveable { mutableStateOf(false) }
    var showEditalOficialDialog by rememberSaveable { mutableStateOf(false) }
    var showQuadroMedalhasDialog by rememberSaveable { mutableStateOf(false) }
    var showModuleTrackerDialog by rememberSaveable { mutableStateOf(false) }
    var showTimeAttackConfigDialog by rememberSaveable { mutableStateOf(false) }
    var showOfflinePersistenceDialog by rememberSaveable { mutableStateOf(false) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val context = LocalContext.current
    val medalhasManager = remember { MedalhasManager.getInstance(context) }
    val medalhasStatsState by medalhasManager.stats.collectAsStateWithLifecycle()
    val fullMedalhasStats = remember(
        medalhasStatsState,
        checkInState.consecutiveDays,
        checkInState.totalAssiduidadeDays,
        checkInState.totalPatenteXp,
        editalProgresso,
        regra70Stats
    ) {
        medalhasManager.computeFullStats(checkInState, editalProgresso, regra70Stats)
    }
    val medalhasList = remember(fullMedalhasStats) {
        MedalhasCalculator.buildMedalhas(fullMedalhasStats)
    }

    val phasesByDiscipline = remember(allPhases) { allPhases.groupBy { it.disciplineId } }
    val sortedDisciplines = remember(disciplines) {
        disciplines.sortedWith(
            compareBy(
                { if (it.disciplineId == "lingua_portuguesa") 0 else 1 },
                { it.displayOrder }
            )
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        modifier = modifier.fillMaxSize(),
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = MaterialTheme.colorScheme.surface,
                modifier = Modifier
                    .width(320.dp)
                    .testTag("app_navigation_drawer")
            ) {
                // Drawer Tactical Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    if (isDarkMode) Color(0xFF1E293B) else Color(0xFFE2E8F0),
                                    MaterialTheme.colorScheme.surface
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(44.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = PoliceGold.copy(alpha = 0.2f),
                                border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.4f))
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Shield,
                                        contentDescription = null,
                                        tint = PoliceGold,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                            Column {
                                Text(
                                    text = "CARREIRAS POLICIAIS",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        letterSpacing = 1.sp
                                    )
                                )
                                Text(
                                    text = "Treinamento & Legislação Tática",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = PoliceGold.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "META: 70% DOMÍNIO • VADE MECUM ATIVO",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

                Spacer(modifier = Modifier.height(12.dp))

                // Navigation Items
                // Início & Disciplinas
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Início & Disciplinas", fontWeight = FontWeight.Bold) },
                    selected = true,
                    onClick = {
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_home_item"),
                    colors = NavigationDrawerItemDefaults.colors(
                        selectedContainerColor = PoliceGold.copy(alpha = 0.15f),
                        selectedTextColor = if (isDarkMode) PoliceGoldLight else PoliceGold
                    )
                )

                // Edital Oficial do Concurso (Escondido no menu lateral conforme solicitado)
                NavigationDrawerItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.ReceiptLong, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Edital Oficial do Concurso", fontWeight = FontWeight.Bold) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "${disciplines.size} Matérias",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showEditalOficialDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_edital_oficial_item")
                )

                // Tracker Visual de Progresso por Módulo no Menu Lateral
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Analytics, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Progresso dos Módulos", fontWeight = FontWeight.Bold) },
                    badge = {
                        val totalPh = allPhases.size
                        val compPh = allPhases.count { it.completed }
                        val overall = if (totalPh > 0) ((compPh * 100) / totalPh) else 0
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "$overall% Geral",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showModuleTrackerDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_module_tracker_item")
                )

                // Vade Mecum (Legislação - 809 Páginas)
                NavigationDrawerItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Vade Mecum (Legislação)", fontWeight = FontWeight.Bold) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "809 PÁGS",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = PoliceGold,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onOpenVadeMecum(1)
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_vade_mecum_item")
                )

                // Dashboard de Desempenho (Regra dos 70%)
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Analytics, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Dashboard de Desempenho", fontWeight = FontWeight.Bold) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceSuccess.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "Gráficos 70%",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onOpenDesempenhoDashboard()
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_desempenho_dashboard_item")
                )

                // Persistência Local (Offline) no Menu Lateral
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.CloudDone, contentDescription = null, tint = if (offlineSummary.isFullyOfflineReady) PoliceSuccess else PoliceGold) },
                    label = { Text("Persistência Local (Offline)", fontWeight = FontWeight.Bold) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = if (offlineSummary.isFullyOfflineReady) PoliceSuccess.copy(alpha = 0.2f) else PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = if (offlineSummary.isFullyOfflineReady) "100% Salvo" else "${offlineSummary.totalDownloadedQuestions} q.",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (offlineSummary.isFullyOfflineReady) PoliceSuccess else if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showOfflinePersistenceDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_persistencia_local_item")
                )

                // Pasta de Todas as Questões (Filtro por Assunto)
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.FolderSpecial, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Pasta de Todas as Questões", fontWeight = FontWeight.Bold) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "Banco Geral",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onOpenBancoQuestoes()
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_banco_questoes_item")
                )

                // Quadro de Medalhas & Patentes do Exército
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.MilitaryTech, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Quadro de Medalhas & Patentes", fontWeight = FontWeight.Bold) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = editalProgresso.patenteInfo.patenteAtual.titulo,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showQuadroMedalhasDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_patente_item")
                )

                // Fases Vencidas no Menu Lateral
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.CheckCircle, contentDescription = null, tint = PoliceSuccess) },
                    label = { Text("Fases Vencidas", fontWeight = FontWeight.Bold) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceSuccess.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "${editalProgresso.fasesVencidas.size} Concluídas",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = PoliceSuccess,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showFasesVencidasDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_fases_vencidas_item")
                )

                // Fases Abertas no Menu Lateral
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.LockOpen, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Fases Abertas", fontWeight = FontWeight.Bold) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "${editalProgresso.fasesAbertas.size} Abertas",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showFasesAbertasDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_fases_abertas_item")
                )

                // Domínio Regra dos 70% no Menu Lateral
                NavigationDrawerItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.TrendingUp, contentDescription = null, tint = PoliceGold) },
                    label = { Text("Domínio (Regra dos 70%)", fontWeight = FontWeight.Bold) },
                    badge = {
                        val stats70 = if (regra70Stats.totalPhases > 0) regra70Stats else Regra70Calculator.calculate(disciplines, allPhases)
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "${stats70.masteredPhases}/${stats70.totalPhases}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showRegra70Dialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_regra70_item")
                )

                // Check-in Diário no Menu Lateral
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color(0xFFF97316)) },
                    label = { Text("Check-in Diário", fontWeight = FontWeight.Bold) },
                    badge = {
                        val badgeColor = if (checkInState.isCheckedInToday) PoliceSuccess else Color(0xFFF97316)
                        val badgeText = if (checkInState.isCheckedInToday) "🔥 Feito (+XP)" else "🔥 ${checkInState.consecutiveDays}d"
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = badgeColor.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = badgeText,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = badgeColor,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showCheckInDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_checkin_item")
                )

                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Bookmark, contentDescription = null, tint = PoliceError) },
                    label = { Text("Caderno de Erros") },
                    badge = {
                        if (wrongQuestionsCount > 0) {
                            Surface(
                                shape = CircleShape,
                                color = PoliceError.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "$wrongQuestionsCount",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = PoliceError,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onOpenCadernoDeErros()
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_caderno_item")
                )

                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.AutoStories, contentDescription = null, tint = PoliceBlue) },
                    label = { Text("Flashcards de Revisão") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onOpenErrorFlashcards()
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_flashcards_item")
                )

                // Modo Time Attack (Tiro Rápido sob Pressão) - Escondido no menu lateral conforme solicitado
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Bolt, contentDescription = null, tint = Color(0xFFEF4444)) },
                    label = { Text("⚡ Modo Time Attack", fontWeight = FontWeight.Bold, color = if (isDarkMode) Color(0xFFFF8080) else Color(0xFFDC2626)) },
                    badge = {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFFEF4444).copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "PRESSÃO",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFFEF4444),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showTimeAttackConfigDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_time_attack_item")
                )

                // Reset Administrativo de Fases no Drawer
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.RestartAlt, contentDescription = null, tint = MaterialTheme.colorScheme.error) },
                    label = { Text("Reset Administrativo de Fases", color = MaterialTheme.colorScheme.error) },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        showAdminResetDialog = true
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_admin_reset_item")
                )

                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Tema do App no Drawer
                NavigationDrawerItem(
                    icon = {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Default.DarkMode else Icons.Default.LightMode,
                            contentDescription = null,
                            tint = if (isDarkMode) PoliceGoldLight else Color(0xFFD97706)
                        )
                    },
                    label = { Text(if (isDarkMode) "Modo Noturno (Tático)" else "Modo Claro (Diurno)") },
                    selected = false,
                    onClick = {
                        onToggleTheme()
                    },
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .testTag("drawer_theme_toggle_item")
                )

                Spacer(modifier = Modifier.weight(1f))

                // Drawer Footer
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Vade Mecum Oficial",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = "Senado Federal • 3ª Edição\nLegislação completa com leitura offline.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }
        }
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .testTag("home_screen"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // App Header Banner com botão do menu lateral, Recruta e no canto a patente
            item {
                HeaderCard(
                    isDarkMode = isDarkMode,
                    isSelectorVisible = showThemeSelector,
                    onToggleSelector = { showThemeSelector = !showThemeSelector },
                    onOpenDrawer = { scope.launch { drawerState.open() } },
                    patenteAtual = editalProgresso.patenteInfo.patenteAtual,
                    patenteInsignia = editalProgresso.patenteInfo.patenteAtual.insignia,
                    onOpenQuadroMedalhas = { showQuadroMedalhasDialog = true }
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

            // Card da Patente (Escondido por padrão: disciplinas na frente; aparece ao tocar em Recruta no topo)
            item {
                AnimatedVisibility(
                    visible = showPatenteCard,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Column(modifier = Modifier.padding(bottom = 6.dp)) {
                        PatenteCard(
                            patenteInfo = editalProgresso.patenteInfo,
                            isDarkMode = isDarkMode,
                            onClose = { showPatenteCard = false },
                            onOpenQuadroMedalhas = { showQuadroMedalhasDialog = true }
                        )
                    }
                }
            }

            // Sistema de Check-in Diário na Tela Principal (Aparece na primeira vez do dia e depois some)
            if (checkInState.isFirstOpenOfTheDay) {
                item {
                    DailyCheckInCard(
                        state = checkInState,
                        isDarkMode = isDarkMode,
                        onToggleTimer = onToggleStudyTimer,
                        onComplete15Minutes = onComplete15MinutesStudy,
                        onPerformCheckIn = onPerformCheckIn,
                        onClose = { onDismissTodayCheckIn() },
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }
            }

            // Visual Progress Tracker por Módulo de Estudo
            item {
                ModuleProgressTrackerCard(
                    disciplines = sortedDisciplines,
                    phasesByDiscipline = phasesByDiscipline,
                    isDarkMode = isDarkMode,
                    onSelectDiscipline = onSelectDiscipline
                )
            }

            // Pasta Geral de Todas as Questões (Filtro por Assunto Estudado no Dia)
            item {
                BancoQuestoesBanner(
                    onOpenBancoQuestoes = onOpenBancoQuestoes,
                    isDarkMode = isDarkMode
                )
            }

            // Banner do Caderno de Erros (Acesso rápido e direto ao registro de erros)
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
                        text = "${sortedDisciplines.size} Matérias",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = PoliceGold,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        if (sortedDisciplines.isEmpty()) {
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
            items(sortedDisciplines, key = { it.disciplineId }) { discipline ->
                val disciplinePhases = phasesByDiscipline[discipline.disciplineId] ?: emptyList()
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

    // =========================================================================
    // DIÁLOGOS MODAIS PARA FUNCIONALIDADES DO MENU LATERAL
    // =========================================================================

    // Diálogo: Fases Vencidas
    if (showFasesVencidasDialog) {
        Dialog(
            onDismissRequest = { showFasesVencidasDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.88f),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, PoliceSuccess.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = PoliceSuccess,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "Fases Vencidas do Edital",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        IconButton(onClick = { showFasesVencidasDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar")
                        }
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            FasesVencidasCard(
                                fasesVencidas = editalProgresso.fasesVencidas,
                                isDarkMode = isDarkMode,
                                onResetPhasesAdmin = {
                                    onResetPhasesAdmin()
                                    showFasesVencidasDialog = false
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // Diálogo: Fases Abertas
    if (showFasesAbertasDialog) {
        Dialog(
            onDismissRequest = { showFasesAbertasDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.88f),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LockOpen,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "Fases Abertas (Disponíveis)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        IconButton(onClick = { showFasesAbertasDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar")
                        }
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            FasesAbertasCard(
                                fasesAbertas = editalProgresso.fasesAbertas,
                                isDarkMode = isDarkMode,
                                onSelectPhase = { discId, phaseId ->
                                    showFasesAbertasDialog = false
                                    onSelectPhaseDirectly(discId, phaseId)
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // Diálogo: Domínio Regra dos 70%
    if (showRegra70Dialog) {
        Dialog(
            onDismissRequest = { showRegra70Dialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.88f),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, PoliceBlue.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "Domínio e Regra dos 70%",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        IconButton(onClick = { showRegra70Dialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar")
                        }
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            DominioRegra70Card(
                                stats = if (regra70Stats.totalPhases > 0) regra70Stats else Regra70Calculator.calculate(disciplines, allPhases),
                                isDarkMode = isDarkMode,
                                onSelectDiscipline = { discId ->
                                    showRegra70Dialog = false
                                    onSelectDiscipline(discId)
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // Diálogo: Confirmação de Reset Administrativo
    if (showAdminResetDialog) {
        AlertDialog(
            onDismissRequest = { showAdminResetDialog = false },
            title = { Text("Reset Administrativo de Fases") },
            text = {
                Text("Esta é uma ação administrativa. Deseja reiniciar todas as fases para o estado inicial? As fases vencidas voltarão para o início.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetPhasesAdmin()
                        showAdminResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Confirmar Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAdminResetDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    // Diálogo: Check-in Diário aberto via Menu Lateral
    if (showCheckInDialog) {
        Dialog(
            onDismissRequest = { showCheckInDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.88f),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, Color(0xFFF97316).copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = null,
                                tint = Color(0xFFF97316),
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                text = "Check-in Diário Tático",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        IconButton(onClick = { showCheckInDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar")
                        }
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            DailyCheckInCard(
                                state = checkInState,
                                isDarkMode = isDarkMode,
                                onToggleTimer = onToggleStudyTimer,
                                onComplete15Minutes = onComplete15MinutesStudy,
                                onPerformCheckIn = onPerformCheckIn,
                                onClose = { showCheckInDialog = false }
                            )
                        }
                    }
                }
            }
        }
    }

    // Feedback de Check-in (Mensagem de sucesso ou instrução)
    if (checkInMessage != null) {
        AlertDialog(
            onDismissRequest = onDismissCheckInMessage,
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = PoliceSuccess,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = "Status do Check-in",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            text = {
                Text(checkInMessage)
            },
            confirmButton = {
                Button(
                    onClick = onDismissCheckInMessage,
                    colors = ButtonDefaults.buttonColors(containerColor = PoliceGold)
                ) {
                    Text("OK", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    // Diálogo: Quadro de Medalhas & Postos do Exército
    if (showQuadroMedalhasDialog) {
        QuadroDeMedalhasDialog(
            patenteInfo = editalProgresso.patenteInfo,
            isDarkMode = isDarkMode,
            medalhasStats = fullMedalhasStats,
            medalhas = medalhasList,
            onDismiss = { showQuadroMedalhasDialog = false }
        )
    }

    // Diálogo: Edital Oficial do Concurso (Acessado via menu lateral)
    if (showEditalOficialDialog) {
        EditalOficialDialog(
            disciplines = disciplines,
            allPhases = allPhases,
            editalStats = editalStats,
            isDarkMode = isDarkMode,
            onOpenVadeMecum = {
                showEditalOficialDialog = false
                onOpenVadeMecum(1)
            },
            onSelectDiscipline = { discId ->
                showEditalOficialDialog = false
                onSelectDiscipline(discId)
            },
            onDismiss = { showEditalOficialDialog = false }
        )
    }

    // Diálogo Modal: Tracker Visual de Progresso por Módulo (Acessado via menu lateral)
    if (showModuleTrackerDialog) {
        Dialog(
            onDismissRequest = { showModuleTrackerDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.90f),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(14.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Painel de Conclusão dos Módulos",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        IconButton(
                            onClick = { showModuleTrackerDialog = false },
                            modifier = Modifier.testTag("close_module_tracker_dialog")
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar")
                        }
                    }

                    ModuleProgressTrackerCard(
                        disciplines = sortedDisciplines,
                        phasesByDiscipline = phasesByDiscipline,
                        isDarkMode = isDarkMode,
                        onSelectDiscipline = { discId ->
                            showModuleTrackerDialog = false
                            onSelectDiscipline(discId)
                        }
                    )
                }
            }
        }
    }

    if (showTimeAttackConfigDialog) {
        TimeAttackConfigDialog(
            disciplines = sortedDisciplines,
            isDarkMode = isDarkMode,
            onDismiss = { showTimeAttackConfigDialog = false },
            onStartChallenge = { discId, secs, count ->
                onOpenTimeAttack(discId, secs, count)
            }
        )
    }

    // Diálogo Modal: Persistência Local (Offline) no SQLite Room
    if (showOfflinePersistenceDialog) {
        androidx.compose.ui.window.Dialog(
            onDismissRequest = { showOfflinePersistenceDialog = false },
            properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .wrapContentHeight(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CloudDone,
                                contentDescription = null,
                                tint = PoliceGold,
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                text = "Persistência Local (Offline)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        IconButton(onClick = { showOfflinePersistenceDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OfflinePersistenceStatusCard(
                        summary = offlineSummary,
                        onSyncOrVerify = onSyncOrVerifyOffline
                    )
                }
            }
        }
    }
}

@Composable
private fun HeaderCard(
    isDarkMode: Boolean,
    isSelectorVisible: Boolean,
    onToggleSelector: () -> Unit,
    onOpenDrawer: () -> Unit = {},
    patenteAtual: com.example.model.PatenteExercitoBrasileiro = com.example.model.PatenteExercitoBrasileiro.RECRUTA,
    patenteInsignia: String = "🔰 RECRUTA",
    onOpenQuadroMedalhas: () -> Unit = {}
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
                .padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp)
            ) {
                // Botão do Menu Lateral (alinhado rigorosamente à esquerda)
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .size(38.dp)
                        .align(Alignment.CenterStart)
                        .clip(CircleShape)
                        .clickable { onOpenDrawer() }
                        .testTag("drawer_menu_button")
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Abrir menu lateral",
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                // Apenas RECRUTA (ou graduação atual) em destaque centralizado no cabeçalho
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = PoliceGold.copy(alpha = 0.20f),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .height(38.dp)
                        .align(Alignment.Center)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onOpenQuadroMedalhas() }
                        .testTag("header_patente_badge")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxHeight()
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = patenteInsignia,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isDarkMode) PoliceGoldLight else PoliceGold,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.sp,
                                letterSpacing = 0.5.sp
                            ),
                            maxLines = 1,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Grupo Direito: No canto a patente (platina militar do Exército) + Sol (tema)
                Row(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // No canto: A platina militar da patente (com divisas do Exército Brasileiro)
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color.Transparent,
                        modifier = Modifier
                            .size(width = 28.dp, height = 40.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { onOpenQuadroMedalhas() }
                            .testTag("header_canto_patente")
                    ) {
                        InsigniaMilitarPlatina(
                            patente = patenteAtual,
                            isConquistada = true,
                            isAtual = true,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    // Botão do Sol para alternar tema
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
                            .size(38.dp)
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
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                }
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
        stats.percentage == 100 -> "Aprovado"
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
                                imageVector = Icons.AutoMirrored.Filled.TrendingUp,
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
                            text = "Fases Concluídas do Edital",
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
private fun DesempenhoDashboardBanner(
    onOpenDashboard: () -> Unit,
    isDarkMode: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenDashboard)
            .testTag("banner_desempenho_dashboard"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDarkMode) TacticalSurface else Color.White
        ),
        border = BorderStroke(1.5.dp, PoliceSuccess.copy(alpha = 0.7f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    shape = CircleShape,
                    color = PoliceSuccess.copy(alpha = 0.2f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Analytics,
                            contentDescription = "Dashboard de Desempenho",
                            tint = PoliceSuccess,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Dashboard de Desempenho",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isDarkMode) TextPrimary else Color(0xFF1E293B)
                            )
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceSuccess.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "GRÁFICOS 70%",
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = PoliceSuccess,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "Gráficos de barras com linha de corte dos 70% por matéria",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = if (isDarkMode) TextSecondary else Color(0xFF64748B)
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                shape = CircleShape,
                color = PoliceSuccess,
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Abrir dashboard",
                        tint = Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun BancoQuestoesBanner(
    onOpenBancoQuestoes: () -> Unit,
    isDarkMode: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenBancoQuestoes)
            .testTag("banner_banco_questoes"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDarkMode) TacticalSurface else Color.White
        ),
        border = BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.6f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    shape = CircleShape,
                    color = PoliceGold.copy(alpha = 0.2f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.FolderSpecial,
                            contentDescription = "Pasta Geral de Questões",
                            tint = PoliceGold,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Pasta de Todas as Questões",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isDarkMode) TextPrimary else Color(0xFF1E293B)
                            )
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "NOVO",
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = PoliceGold,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "Filtre pelo assunto estudado no dia para treino focado",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = if (isDarkMode) TextSecondary else Color(0xFF64748B)
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                shape = CircleShape,
                color = PoliceGoldDark,
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Abrir pasta de questões",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun VadeMecumHomeCard(
    onOpenVadeMecum: (Int) -> Unit,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("vade_mecum_home_card")
            .clickable { onOpenVadeMecum(1) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDarkMode) Color(0xFF1E2638) else Color(0xFFF1F5F9)
        ),
        border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier.size(46.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = PoliceGold.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, PoliceGold.copy(alpha = 0.4f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = "Vade Mecum Oficial",
                            tint = PoliceGold,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Vade Mecum Policial",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PoliceGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "3ª ED.",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = PoliceGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Text(
                        text = "Senado Federal • 809 Páginas Offline",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }

                Button(
                    onClick = { onOpenVadeMecum(1) },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PoliceGold),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("open_vade_mecum_button")
                ) {
                    Text(
                        text = "Consultar",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    )
                }
            }

            Text(
                text = "Consulte a letra da lei completa para fundamentar suas respostas: Constituição Federal, Código Penal, CPP, Legislação Extravagante e Estatutos com índice sistemático e busca rápida.",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 17.sp
                )
            )

            // Quick Access Section Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                QuickLawChip(name = "CF/88 (p.11)", page = 11, onClick = onOpenVadeMecum)
                QuickLawChip(name = "CP (p.321)", page = 321, onClick = onOpenVadeMecum)
                QuickLawChip(name = "CPP (p.372)", page = 372, onClick = onOpenVadeMecum)
                QuickLawChip(name = "Drogas (p.690)", page = 690, onClick = onOpenVadeMecum)
            }
        }
    }
}

@Composable
private fun QuickLawChip(
    name: String,
    page: Int,
    onClick: (Int) -> Unit
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable { onClick(page) },
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            ),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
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
    val isPortuguês = discipline.disciplineId == "lingua_portuguesa"
    val (badgeText, badgeColor) = getDisciplineCategoryBadge(discipline.disciplineId)

    val containerColor = if (isPortuguês) {
        if (isDarkMode) Color(0xFF221A0E) else Color(0xFFFFFBEB)
    } else {
        MaterialTheme.colorScheme.surface
    }

    val cardBorder = when {
        isMastered -> BorderStroke(1.5.dp, PoliceSuccess.copy(alpha = 0.7f))
        isPortuguês -> BorderStroke(1.5.dp, PoliceGold.copy(alpha = 0.85f))
        else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 78.dp)
            .testTag("discipline_card_${discipline.disciplineId}")
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = cardBorder,
        elevation = CardDefaults.cardElevation(defaultElevation = if (isPortuguês) 4.dp else 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Tactical Category Badge row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = badgeColor.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = badgeColor,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                if (totalPhases > 0) {
                    Text(
                        text = "$totalPhases fases • ${totalPhases * 10} questões",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium,
                            fontSize = 11.sp
                        )
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Subject Icon
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = getDisciplineAccentColor(discipline.iconName).copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, getDisciplineAccentColor(discipline.iconName).copy(alpha = 0.3f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = getDisciplineIcon(discipline.iconName),
                            contentDescription = discipline.title,
                            tint = getDisciplineAccentColor(discipline.iconName),
                            modifier = Modifier.size(26.dp)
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
                    modifier = Modifier.size(38.dp),
                    shape = CircleShape,
                    color = if (isPortuguês) PoliceGold.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Abrir fases",
                            tint = if (isMastered) PoliceSuccess else if (isPortuguês) PoliceGold else MaterialTheme.colorScheme.onSurfaceVariant,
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
                                color = if (isMastered) PoliceSuccess else if (isPortuguês) PoliceGold else MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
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

private fun getDisciplineCategoryBadge(disciplineId: String): Pair<String, Color> {
    return when (disciplineId) {
        "lingua_portuguesa" -> Pair("⭐ #01 • PESO MÁXIMO (ELIMINATÓRIA)", PoliceGold)
        "direito_penal" -> Pair("#02 • NÚCLEO PENAL", Color(0xFFEF4444))
        "direito_processual_penal" -> Pair("#03 • PROCEDIMENTO OPERACIONAL", Color(0xFF3B82F6))
        "direito_constitucional" -> Pair("#04 • DIREITOS FUNDAMENTAIS", Color(0xFF10B981))
        "direito_administrativo" -> Pair("#05 • REGIME JURÍDICO", Color(0xFFF59E0B))
        "legislacao_extravagante" -> Pair("#06 • LEIS ESPECIAIS POLICIAIS", Color(0xFF8B5CF6))
        "informatica" -> Pair("#07 • TI & INTELIGÊNCIA POLICIAL", Color(0xFF38BDF8))
        "raciocinio_logico" -> Pair("#08 • RACIOCÍNIO ANALÍTICO", Color(0xFFEC4899))
        "estatistica" -> Pair("#09 • ANÁLISE DE DADOS", Color(0xFF14B8A6))
        "contabilidade" -> Pair("#10 • GESTÃO & INVESTIGAÇÃO", Color(0xFFA855F7))
        "atualidades" -> Pair("#11 • SEGURANÇA PÚBLICA & BRASIL", Color(0xFFF97316))
        else -> Pair("DISCIPLINA", PoliceGold)
    }
}

private fun getDisciplineIcon(iconName: String): ImageVector {
    return when (iconName) {
        "gavel" -> Icons.Default.Gavel
        "shield" -> Icons.Default.Shield
        "account_balance" -> Icons.Default.AccountBalance
        "business_center" -> Icons.Default.BusinessCenter
        "menu_book" -> Icons.AutoMirrored.Filled.MenuBook
        "auto_stories" -> Icons.Default.AutoStories
        "computer" -> Icons.Default.Computer
        "psychology" -> Icons.Default.Psychology
        "analytics" -> Icons.Default.Analytics
        "receipt_long" -> Icons.AutoMirrored.Filled.ReceiptLong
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
