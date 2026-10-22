package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.UserAccount
import com.example.model.UserRole
import org.json.JSONArray
import org.json.JSONObject

sealed interface UserAuthResult {
    data class Success(val user: UserAccount) : UserAuthResult
    data class Failure(val message: String) : UserAuthResult
}

class UserManager(context: Context) {

    private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    // Contas de teste oficiais pré-configuradas no sistema
    private val defaultAccounts = listOf(
        UserAccount(
            email = "admin@policia.gov.br",
            password = "admin123",
            name = "Comandante Silva",
            role = UserRole.ADMIN
        ),
        UserAccount(
            email = "recruta@policia.gov.br",
            password = "recruta123",
            name = "Agente Santos",
            role = UserRole.USUARIO
        ),
        UserAccount(
            email = "usuario@policia.gov.br",
            password = "123456",
            name = "Concurseiro Alfa",
            role = UserRole.USUARIO
        )
    )

    private val usersMap = mutableMapOf<String, UserAccount>()

    init {
        // Carrega contas padrão
        defaultAccounts.forEach { acc ->
            usersMap[acc.email.lowercase().trim()] = acc
        }
        // Carrega contas customizadas criadas pelo usuário
        loadCustomAccounts()
    }

    private fun loadCustomAccounts() {
        val jsonString = prefs.getString(KEY_CUSTOM_USERS, null) ?: return
        try {
            val array = JSONArray(jsonString)
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                val email = obj.optString("email", "").trim()
                val password = obj.optString("password", "")
                val name = obj.optString("name", "Usuário")
                val roleCode = obj.optString("role", "usuario")
                if (email.isNotEmpty() && password.isNotEmpty()) {
                    usersMap[email.lowercase()] = UserAccount(
                        email = email,
                        password = password,
                        name = name,
                        role = UserRole.fromCode(roleCode)
                    )
                }
            }
        } catch (_: Exception) {
            // Silently fall back to existing map
        }
    }

    private fun saveCustomAccounts() {
        try {
            val array = JSONArray()
            usersMap.values.forEach { user ->
                // Salva todos os usuários persistentes
                val obj = JSONObject().apply {
                    put("email", user.email)
                    put("password", user.password)
                    put("name", user.name)
                    put("role", user.role.code)
                }
                array.put(obj)
            }
            prefs.edit().putString(KEY_CUSTOM_USERS, array.toString()).apply()
        } catch (_: Exception) {
            // Ignora falha de serialização
        }
    }

    /**
     * Valida as credenciais digitadas.
     * Retorna Success(user) ou Failure("E-mail ou senha incorretos").
     */
    fun authenticate(email: String, password: String): UserAuthResult {
        val cleanEmail = email.trim().lowercase()
        val cleanPassword = password.trim()

        if (cleanEmail.isEmpty() || cleanPassword.isEmpty()) {
            return UserAuthResult.Failure("Preencha o e-mail e a senha para acessar.")
        }

        val account = usersMap[cleanEmail]
        if (account == null || account.password != cleanPassword) {
            return UserAuthResult.Failure("E-mail ou senha incorretos")
        }

        // Salva a sessão ativa
        saveCurrentSession(account)
        return UserAuthResult.Success(account)
    }

    /**
     * Cadastra um novo usuário no sistema.
     */
    fun registerUser(
        name: String,
        email: String,
        password: String,
        role: UserRole
    ): UserAuthResult {
        val cleanName = name.trim()
        val cleanEmail = email.trim().lowercase()
        val cleanPassword = password.trim()

        if (cleanName.isEmpty()) {
            return UserAuthResult.Failure("Informe o seu nome completo.")
        }
        if (cleanEmail.isEmpty()) {
            return UserAuthResult.Failure("Informe um e-mail válido.")
        }
        if (!cleanEmail.contains("@") || !cleanEmail.contains(".")) {
            return UserAuthResult.Failure("Formato de e-mail inválido.")
        }
        if (cleanPassword.length < 4) {
            return UserAuthResult.Failure("A senha deve ter no mínimo 4 caracteres.")
        }
        if (usersMap.containsKey(cleanEmail)) {
            return UserAuthResult.Failure("Este e-mail já está cadastrado no sistema.")
        }

        val newAccount = UserAccount(
            email = cleanEmail,
            password = cleanPassword,
            name = cleanName,
            role = role
        )
        usersMap[cleanEmail] = newAccount
        saveCustomAccounts()
        saveCurrentSession(newAccount)

        return UserAuthResult.Success(newAccount)
    }

    /**
     * Salva o perfil do usuário atualmente autenticado.
     */
    fun saveCurrentSession(user: UserAccount) {
        prefs.edit()
            .putString(KEY_SESSION_EMAIL, user.email)
            .putString(KEY_SESSION_NAME, user.name)
            .putString(KEY_SESSION_ROLE, user.role.code)
            .apply()
    }

    /**
     * Recupera o perfil do usuário logado na sessão anterior, se houver.
     */
    fun getCurrentUser(): UserAccount? {
        val email = prefs.getString(KEY_SESSION_EMAIL, null) ?: return null
        val account = usersMap[email.lowercase().trim()]
        if (account != null) return account

        val name = prefs.getString(KEY_SESSION_NAME, "Usuário") ?: "Usuário"
        val roleCode = prefs.getString(KEY_SESSION_ROLE, "usuario")
        return UserAccount(
            email = email,
            password = "",
            name = name,
            role = UserRole.fromCode(roleCode)
        )
    }

    /**
     * Encerra a sessão do usuário.
     */
    fun logout() {
        prefs.edit()
            .remove(KEY_SESSION_EMAIL)
            .remove(KEY_SESSION_NAME)
            .remove(KEY_SESSION_ROLE)
            .apply()
    }

    /**
     * Lista de contas de teste prontas para facilitar testes na UI.
     */
    fun getPresetTestAccounts(): List<UserAccount> = defaultAccounts

    /**
     * Retorna todos os usuários cadastrados (default + customizados) para o painel administrativo.
     */
    fun getAllUsers(): List<UserAccount> = usersMap.values.toList()

    companion object {
        private const val PREFS_NAME = "fase_policial_user_prefs"
        private const val KEY_CUSTOM_USERS = "custom_registered_users"
        private const val KEY_SESSION_EMAIL = "logged_user_email"
        private const val KEY_SESSION_NAME = "logged_user_name"
        private const val KEY_SESSION_ROLE = "logged_user_role"
    }
}
