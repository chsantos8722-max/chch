package com.example.model

enum class UserRole(
    val code: String,
    val title: String,
    val badgeLabel: String,
    val description: String
) {
    ADMIN(
        code = "admin",
        title = "Administrador (Perfil 1)",
        badgeLabel = "🛡️ ADMIN (Perfil 1)",
        description = "Acesso completo, reset de fases, auditoria e controle administrativo."
    ),
    USUARIO(
        code = "usuario",
        title = "Usuário Concurseiro (Perfil 2)",
        badgeLabel = "🎯 CONCURSEIRO (Perfil 2)",
        description = "Simulados táticos, resolução de questões, fases do edital e medalhas."
    );

    companion object {
        fun fromCode(code: String?): UserRole {
            return when (code?.lowercase()?.trim()) {
                "admin", "perfil_1", "perfil1", "administrador" -> ADMIN
                else -> USUARIO
            }
        }
    }
}

data class UserAccount(
    val email: String,
    val password: String,
    val name: String,
    val role: UserRole
)
