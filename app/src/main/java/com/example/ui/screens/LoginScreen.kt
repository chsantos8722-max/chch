package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.UserAccount
import com.example.model.UserRole
import com.example.ui.theme.LightBg
import com.example.ui.theme.LightBorder
import com.example.ui.theme.LightSurface
import com.example.ui.theme.LightSurfaceVariant
import com.example.ui.theme.LightTextMuted
import com.example.ui.theme.LightTextPrimary
import com.example.ui.theme.LightTextSecondary
import com.example.ui.theme.PoliceBlue
import com.example.ui.theme.PoliceBlueDark
import com.example.ui.theme.PoliceError
import com.example.ui.theme.PoliceErrorContainer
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

@Composable
fun LoginScreen(
    isDarkMode: Boolean,
    presetAccounts: List<UserAccount>,
    onLogin: (email: String, password: String) -> String?,
    onRegister: (name: String, email: String, password: String, role: UserRole) -> String?,
    onToggleTheme: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    // 0 = Login, 1 = Cadastro
    var selectedTab by remember { mutableIntStateOf(0) }

    // Campos de Login
    var loginEmail by remember { mutableStateOf("") }
    var loginPassword by remember { mutableStateOf("") }
    var loginPasswordVisible by remember { mutableStateOf(false) }
    var loginErrorMessage by remember { mutableStateOf<String?>(null) }

    // Campos de Cadastro
    var registerName by remember { mutableStateOf("") }
    var registerEmail by remember { mutableStateOf("") }
    var registerPassword by remember { mutableStateOf("") }
    var registerPasswordVisible by remember { mutableStateOf(false) }
    var registerRole by remember { mutableStateOf(UserRole.USUARIO) }
    var registerErrorMessage by remember { mutableStateOf<String?>(null) }

    val focusManager = LocalFocusManager.current

    // Resolução de cores por tema
    val bgColor = if (isDarkMode) TacticalDarkBg else LightBg
    val cardBgColor = if (isDarkMode) TacticalSurface else LightSurface
    val cardBorderColor = if (isDarkMode) TacticalBorder else LightBorder
    val primaryTextColor = if (isDarkMode) TextPrimary else LightTextPrimary
    val secondaryTextColor = if (isDarkMode) TextSecondary else LightTextSecondary
    val mutedTextColor = if (isDarkMode) TextMuted else LightTextMuted
    val fieldBgColor = if (isDarkMode) TacticalSurfaceVariant else LightSurfaceVariant

    fun executeLogin() {
        val trimmedEmail = loginEmail.trim()
        val trimmedPassword = loginPassword.trim()

        if (trimmedEmail.isEmpty() || trimmedPassword.isEmpty()) {
            loginErrorMessage = "Preencha o e-mail e a senha para acessar."
            return
        }

        // Valida as credenciais com o UserManager
        val error = onLogin(trimmedEmail, trimmedPassword)
        if (error != null) {
            loginErrorMessage = error
        } else {
            loginErrorMessage = null
            focusManager.clearFocus()
        }
    }

    fun executeRegister() {
        val trimmedName = registerName.trim()
        val trimmedEmail = registerEmail.trim()
        val trimmedPassword = registerPassword.trim()

        if (trimmedName.isEmpty()) {
            registerErrorMessage = "Informe seu nome completo."
            return
        }
        if (trimmedEmail.isEmpty() || !trimmedEmail.contains("@")) {
            registerErrorMessage = "Informe um e-mail válido."
            return
        }
        if (trimmedPassword.length < 4) {
            registerErrorMessage = "A senha deve ter no mínimo 4 caracteres."
            return
        }

        val error = onRegister(trimmedName, trimmedEmail, trimmedPassword, registerRole)
        if (error != null) {
            registerErrorMessage = error
        } else {
            registerErrorMessage = null
            focusManager.clearFocus()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
            .imePadding()
            .verticalScroll(rememberScrollState()),
        contentAlignment = Alignment.Center
    ) {
        // Alternador de tema no canto superior direito
        if (onToggleTheme != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.TopEnd
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (isDarkMode) TacticalSurfaceVariant else LightSurfaceVariant,
                    border = BorderStroke(1.dp, cardBorderColor)
                ) {
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier
                            .size(42.dp)
                            .testTag("login_theme_toggle")
                    ) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = if (isDarkMode) "Ativar Modo Claro" else "Ativar Modo Noturno",
                            tint = if (isDarkMode) PoliceGold else PoliceBlueDark,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        // Card Principal
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 460.dp)
                .padding(horizontal = 20.dp, vertical = 28.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = cardBgColor),
            border = BorderStroke(1.dp, cardBorderColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Emblema e Distintivo do App
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    PoliceGold.copy(alpha = 0.25f),
                                    Color.Transparent
                                )
                            ),
                            shape = CircleShape
                        )
                        .background(
                            color = if (isDarkMode) TacticalSurfaceVariant else LightSurfaceVariant,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.Transparent,
                        border = BorderStroke(2.dp, PoliceGold)
                    ) {
                        Box(
                            modifier = Modifier.size(56.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = "Distintivo Policial",
                                tint = PoliceGold,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }

                // Cabeçalho institucional
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "FASE POLICIAL",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.2.sp
                        ),
                        color = primaryTextColor,
                        textAlign = TextAlign.Center
                    )

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isDarkMode) PoliceGoldDark.copy(alpha = 0.25f) else PoliceGoldLight.copy(alpha = 0.35f),
                        border = BorderStroke(0.5.dp, PoliceGold.copy(alpha = 0.6f))
                    ) {
                        Text(
                            text = "PORTAL TÁTICO • GESTÃO DE PERFIS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.8.sp
                            ),
                            color = if (isDarkMode) PoliceGoldLight else PoliceGoldDark,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                // Abas de Acesso: "Entrar" e "Cadastrar Novo Usuário"
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = fieldBgColor,
                    contentColor = PoliceGold,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = PoliceGold,
                            height = 3.dp
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    divider = {}
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = {
                            selectedTab = 0
                            loginErrorMessage = null
                        },
                        text = {
                            Text(
                                text = "Entrar",
                                fontWeight = if (selectedTab == 0) FontWeight.Bold else FontWeight.Normal,
                                color = if (selectedTab == 0) PoliceGold else secondaryTextColor
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Login,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        modifier = Modifier.testTag("tab_login")
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = {
                            selectedTab = 1
                            registerErrorMessage = null
                        },
                        text = {
                            Text(
                                text = "Cadastrar Novo",
                                fontWeight = if (selectedTab == 1) FontWeight.Bold else FontWeight.Normal,
                                color = if (selectedTab == 1) PoliceGold else secondaryTextColor
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.PersonAdd,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        modifier = Modifier.testTag("tab_register")
                    )
                }

                // CONTEÚDO DA ABA 0: ENTRAR (LOGIN)
                if (selectedTab == 0) {
                    // Feedback de Erro de Login (Requirement 3: "E-mail ou senha incorretos")
                    AnimatedVisibility(
                        visible = loginErrorMessage != null,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("login_error_message"),
                            shape = RoundedCornerShape(12.dp),
                            color = if (isDarkMode) PoliceErrorContainer.copy(alpha = 0.45f) else Color(0xFFFEE2E2),
                            border = BorderStroke(1.dp, PoliceError)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ErrorOutline,
                                    contentDescription = "Erro de autenticação",
                                    tint = PoliceError,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = loginErrorMessage.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = if (isDarkMode) Color(0xFFFCA5A5) else PoliceError,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }

                    // Campo E-mail
                    OutlinedTextField(
                        value = loginEmail,
                        onValueChange = {
                            loginEmail = it
                            if (loginErrorMessage != null) loginErrorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_email_input"),
                        label = { Text("E-mail") },
                        placeholder = { Text("exemplo@policia.gov.br") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = "Ícone de e-mail",
                                tint = if (loginEmail.isNotEmpty()) PoliceGold else mutedTextColor
                            )
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = fieldBgColor,
                            unfocusedContainerColor = fieldBgColor,
                            focusedBorderColor = PoliceGold,
                            unfocusedBorderColor = cardBorderColor,
                            focusedLabelColor = PoliceGold,
                            unfocusedLabelColor = secondaryTextColor,
                            focusedTextColor = primaryTextColor,
                            unfocusedTextColor = primaryTextColor
                        )
                    )

                    // Campo Senha (ocultando caracteres)
                    OutlinedTextField(
                        value = loginPassword,
                        onValueChange = {
                            loginPassword = it
                            if (loginErrorMessage != null) loginErrorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_password_input"),
                        label = { Text("Senha") },
                        placeholder = { Text("Digite sua senha") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Ícone de senha",
                                tint = if (loginPassword.isNotEmpty()) PoliceGold else mutedTextColor
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = { loginPasswordVisible = !loginPasswordVisible },
                                modifier = Modifier.testTag("login_password_visibility_toggle")
                            ) {
                                Icon(
                                    imageVector = if (loginPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                    contentDescription = if (loginPasswordVisible) "Ocultar senha" else "Exibir senha",
                                    tint = mutedTextColor
                                )
                            }
                        },
                        visualTransformation = if (loginPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { executeLogin() }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = fieldBgColor,
                            unfocusedContainerColor = fieldBgColor,
                            focusedBorderColor = PoliceGold,
                            unfocusedBorderColor = cardBorderColor,
                            focusedLabelColor = PoliceGold,
                            unfocusedLabelColor = secondaryTextColor,
                            focusedTextColor = primaryTextColor,
                            unfocusedTextColor = primaryTextColor
                        )
                    )

                    // Botão Entrar
                    Button(
                        onClick = { executeLogin() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("login_submit_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PoliceGold,
                            contentColor = Color(0xFF0F172A)
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Login,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Entrar",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 0.5.sp
                                )
                            )
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = cardBorderColor.copy(alpha = 0.6f)
                    )

                    // SEÇÃO DE CONTAS DE TESTE PRONTAS (Requirement 1: contas de teste prontas no código)
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "⚡ Contas de Teste Prontas (Toque para preencher):",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            ),
                            color = primaryTextColor
                        )

                        presetAccounts.forEach { account ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = fieldBgColor,
                                border = BorderStroke(
                                    1.dp,
                                    if (account.role == UserRole.ADMIN) PoliceGold.copy(alpha = 0.5f) else cardBorderColor
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        loginEmail = account.email
                                        loginPassword = account.password
                                        loginErrorMessage = null
                                    }
                                    .testTag("preset_account_${account.role.code}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = account.name,
                                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                                color = primaryTextColor
                                            )
                                            Surface(
                                                shape = RoundedCornerShape(4.dp),
                                                color = if (account.role == UserRole.ADMIN) PoliceGold.copy(alpha = 0.2f) else PoliceBlue.copy(alpha = 0.2f)
                                            ) {
                                                Text(
                                                    text = account.role.badgeLabel,
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        fontSize = 10.sp,
                                                        fontWeight = FontWeight.Bold
                                                    ),
                                                    color = if (account.role == UserRole.ADMIN) PoliceGold else PoliceBlueDark,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        Text(
                                            text = "${account.email} • Senha: ${account.password}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = mutedTextColor
                                        )
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = PoliceGold.copy(alpha = 0.15f),
                                        border = BorderStroke(0.5.dp, PoliceGold.copy(alpha = 0.4f))
                                    ) {
                                        Text(
                                            text = "Usar",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = if (isDarkMode) PoliceGoldLight else PoliceGoldDark,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // CONTEÚDO DA ABA 1: CADASTRAR NOVO USUÁRIO (Requirement 1: opção de cadastrar novos usuários)
                    AnimatedVisibility(
                        visible = registerErrorMessage != null,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("register_error_message"),
                            shape = RoundedCornerShape(12.dp),
                            color = if (isDarkMode) PoliceErrorContainer.copy(alpha = 0.45f) else Color(0xFFFEE2E2),
                            border = BorderStroke(1.dp, PoliceError)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ErrorOutline,
                                    contentDescription = "Erro de cadastro",
                                    tint = PoliceError,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = registerErrorMessage.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = if (isDarkMode) Color(0xFFFCA5A5) else PoliceError,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }

                    // Nome
                    OutlinedTextField(
                        value = registerName,
                        onValueChange = {
                            registerName = it
                            if (registerErrorMessage != null) registerErrorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("register_name_input"),
                        label = { Text("Nome Completo") },
                        placeholder = { Text("Ex: Agente Carlos Oliveira") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = if (registerName.isNotEmpty()) PoliceGold else mutedTextColor
                            )
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        ),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = fieldBgColor,
                            unfocusedContainerColor = fieldBgColor,
                            focusedBorderColor = PoliceGold,
                            unfocusedBorderColor = cardBorderColor,
                            focusedLabelColor = PoliceGold,
                            unfocusedLabelColor = secondaryTextColor,
                            focusedTextColor = primaryTextColor,
                            unfocusedTextColor = primaryTextColor
                        )
                    )

                    // E-mail
                    OutlinedTextField(
                        value = registerEmail,
                        onValueChange = {
                            registerEmail = it
                            if (registerErrorMessage != null) registerErrorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("register_email_input"),
                        label = { Text("E-mail de Acesso") },
                        placeholder = { Text("seu.email@exemplo.com") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = null,
                                tint = if (registerEmail.isNotEmpty()) PoliceGold else mutedTextColor
                            )
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = fieldBgColor,
                            unfocusedContainerColor = fieldBgColor,
                            focusedBorderColor = PoliceGold,
                            unfocusedBorderColor = cardBorderColor,
                            focusedLabelColor = PoliceGold,
                            unfocusedLabelColor = secondaryTextColor,
                            focusedTextColor = primaryTextColor,
                            unfocusedTextColor = primaryTextColor
                        )
                    )

                    // Senha
                    OutlinedTextField(
                        value = registerPassword,
                        onValueChange = {
                            registerPassword = it
                            if (registerErrorMessage != null) registerErrorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("register_password_input"),
                        label = { Text("Criar Senha") },
                        placeholder = { Text("Mínimo 4 caracteres") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = if (registerPassword.isNotEmpty()) PoliceGold else mutedTextColor
                            )
                        },
                        trailingIcon = {
                            IconButton(onClick = { registerPasswordVisible = !registerPasswordVisible }) {
                                Icon(
                                    imageVector = if (registerPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                    contentDescription = null,
                                    tint = mutedTextColor
                                )
                            }
                        },
                        visualTransformation = if (registerPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { executeRegister() }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = fieldBgColor,
                            unfocusedContainerColor = fieldBgColor,
                            focusedBorderColor = PoliceGold,
                            unfocusedBorderColor = cardBorderColor,
                            focusedLabelColor = PoliceGold,
                            unfocusedLabelColor = secondaryTextColor,
                            focusedTextColor = primaryTextColor,
                            unfocusedTextColor = primaryTextColor
                        )
                    )

                    // Seleção do Tipo de Perfil (admin ou usuario)
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Selecione o Tipo de Perfil:",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = primaryTextColor
                        )

                        // Perfil 2: Usuário Concurseiro
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (registerRole == UserRole.USUARIO) PoliceGold.copy(alpha = 0.12f) else fieldBgColor,
                            border = BorderStroke(
                                if (registerRole == UserRole.USUARIO) 1.5.dp else 1.dp,
                                if (registerRole == UserRole.USUARIO) PoliceGold else cardBorderColor
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { registerRole = UserRole.USUARIO }
                                .testTag("register_role_usuario")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = if (registerRole == UserRole.USUARIO) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                                    contentDescription = null,
                                    tint = if (registerRole == UserRole.USUARIO) PoliceGold else mutedTextColor
                                )
                                Column {
                                    Text(
                                        text = UserRole.USUARIO.title,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                        color = primaryTextColor
                                    )
                                    Text(
                                        text = UserRole.USUARIO.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = secondaryTextColor
                                    )
                                }
                            }
                        }

                        // Perfil 1: Administrador
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (registerRole == UserRole.ADMIN) PoliceGold.copy(alpha = 0.12f) else fieldBgColor,
                            border = BorderStroke(
                                if (registerRole == UserRole.ADMIN) 1.5.dp else 1.dp,
                                if (registerRole == UserRole.ADMIN) PoliceGold else cardBorderColor
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { registerRole = UserRole.ADMIN }
                                .testTag("register_role_admin")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = if (registerRole == UserRole.ADMIN) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                                    contentDescription = null,
                                    tint = if (registerRole == UserRole.ADMIN) PoliceGold else mutedTextColor
                                )
                                Column {
                                    Text(
                                        text = UserRole.ADMIN.title,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                        color = primaryTextColor
                                    )
                                    Text(
                                        text = UserRole.ADMIN.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = secondaryTextColor
                                    )
                                }
                            }
                        }
                    }

                    // Botão Cadastrar
                    Button(
                        onClick = { executeRegister() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("register_submit_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PoliceGold,
                            contentColor = Color(0xFF0F172A)
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Cadastrar e Entrar",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 0.5.sp
                                )
                            )
                        }
                    }

                    TextButton(
                        onClick = { selectedTab = 0 }
                    ) {
                        Text(
                            text = "Já possui uma conta? Fazer login",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = PoliceGold
                        )
                    }
                }

                // Rodapé de segurança
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Security,
                        contentDescription = null,
                        tint = mutedTextColor,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Ambiente Seguro • Autenticação Institucional",
                        style = MaterialTheme.typography.labelSmall,
                        color = mutedTextColor
                    )
                }
            }
        }
    }
}
