package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.DailyCheckInState
import com.example.model.EditalProgressoCompleto
import com.example.model.MedalhaStats
import com.example.model.Regra70DominioStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Gerenciador unificado e persistente das estatísticas e condecorações do Quadro de Medalhas.
 * Rastreia com precisão:
 * - Sequência máxima e atual de acertos consecutivos (Tiro Certeiro / Sniper)
 * - Blocos Pomodoro concluídos (Foco Operacional)
 * - Simulados finalizados com bloqueio de tempo
 * - Questões do Caderno de Erros superadas
 */
class MedalhasManager(context: Context) {

    private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    private val _stats = MutableStateFlow(loadStats())
    val stats: StateFlow<MedalhaStats> = _stats.asStateFlow()

    private fun loadStats(): MedalhaStats {
        return MedalhaStats(
            maxConsecutiveCorrectAnswers = prefs.getInt(KEY_MAX_CONSECUTIVE_CORRECT, 0),
            currentConsecutiveCorrectAnswers = prefs.getInt(KEY_CURRENT_CONSECUTIVE_CORRECT, 0),
            pomodoroBlocksCompleted = prefs.getInt(KEY_POMODORO_BLOCKS, 0),
            simuladosCompleted = prefs.getInt(KEY_SIMULADOS_COMPLETED, 0),
            mistakesResolvedCount = prefs.getInt(KEY_MISTAKES_RESOLVED, 0)
        )
    }

    /**
     * Registra se uma resposta foi correta ou errada, atualizando instantaneamente
     * a sequência consecutiva e a marca histórica máxima (Sniper).
     */
    fun recordAnswer(isCorrect: Boolean) {
        val current = _stats.value
        val newCurrent = if (isCorrect) current.currentConsecutiveCorrectAnswers + 1 else 0
        val newMax = maxOf(current.maxConsecutiveCorrectAnswers, newCurrent)

        prefs.edit()
            .putInt(KEY_CURRENT_CONSECUTIVE_CORRECT, newCurrent)
            .putInt(KEY_MAX_CONSECUTIVE_CORRECT, newMax)
            .apply()

        _stats.update {
            it.copy(
                currentConsecutiveCorrectAnswers = newCurrent,
                maxConsecutiveCorrectAnswers = newMax
            )
        }
    }

    /**
     * Registra a conclusão de um bloco Pomodoro focado (25 min de estudo).
     */
    fun recordPomodoroBlockCompleted() {
        val count = _stats.value.pomodoroBlocksCompleted + 1
        prefs.edit().putInt(KEY_POMODORO_BLOCKS, count).apply()
        _stats.update { it.copy(pomodoroBlocksCompleted = count) }
    }

    /**
     * Registra a conclusão de um Simulado com cronômetro sob pressão.
     */
    fun recordSimuladoCompleted() {
        val count = _stats.value.simuladosCompleted + 1
        prefs.edit().putInt(KEY_SIMULADOS_COMPLETED, count).apply()
        _stats.update { it.copy(simuladosCompleted = count) }
    }

    /**
     * Registra que o usuário acertou/superou uma questão previamente errada.
     */
    fun recordMistakeResolved() {
        val count = _stats.value.mistakesResolvedCount + 1
        prefs.edit().putInt(KEY_MISTAKES_RESOLVED, count).apply()
        _stats.update { it.copy(mistakesResolvedCount = count) }
    }

    /**
     * Agrega todas as métricas em tempo real para exibir no Quadro de Medalhas.
     */
    fun computeFullStats(
        checkInState: DailyCheckInState,
        editalProgresso: EditalProgressoCompleto?,
        regra70Stats: Regra70DominioStats?
    ): MedalhaStats {
        val base = _stats.value
        val assiduidade = checkInState.totalAssiduidadeDays.coerceAtLeast(
            if (checkInState.isCheckedInToday) 1 else 0
        ).coerceAtLeast(checkInState.consecutiveDays)

        val masteredPhases = regra70Stats?.masteredPhases
            ?: editalProgresso?.fasesVencidas?.size
            ?: 0

        val completedDisciplines = editalProgresso?.fasesVencidas
            ?.map { it.disciplineId }
            ?.distinct()
            ?.size ?: 0

        return base.copy(
            totalAssiduidadeDays = assiduidade,
            consecutiveDays = checkInState.consecutiveDays,
            masteredPhasesCount = masteredPhases,
            completedDisciplinesCount = completedDisciplines
        )
    }

    companion object {
        private const val PREFS_NAME = "medalhas_taticas_prefs"
        private const val KEY_MAX_CONSECUTIVE_CORRECT = "key_max_consecutive_correct"
        private const val KEY_CURRENT_CONSECUTIVE_CORRECT = "key_current_consecutive_correct"
        private const val KEY_POMODORO_BLOCKS = "key_pomodoro_blocks"
        private const val KEY_SIMULADOS_COMPLETED = "key_simulados_completed"
        private const val KEY_MISTAKES_RESOLVED = "key_mistakes_resolved"

        @Volatile
        private var instance: MedalhasManager? = null

        fun getInstance(context: Context): MedalhasManager {
            return instance ?: synchronized(this) {
                instance ?: MedalhasManager(context.applicationContext).also { instance = it }
            }
        }
    }
}
