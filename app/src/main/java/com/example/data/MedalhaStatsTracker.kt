package com.example.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Rastreador persistente de estatísticas de mérito militar/policial:
 * - Sequência máxima e atual de acertos consecutivos (Tiro Certeiro / Sniper)
 * - Contagem total de questões resolvidas e acertos
 * - Fases gabaritadas (100% de acerto)
 */
class MedalhaStatsTracker(context: Context) {

    private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    data class TrackerState(
        val currentStreakAcertos: Int = 0,
        val maxStreakAcertos: Int = 0,
        val totalQuestoesRespondidas: Int = 0,
        val totalQuestoesCorretas: Int = 0
    )

    private val _state = MutableStateFlow(loadState())
    val state: StateFlow<TrackerState> = _state.asStateFlow()

    private fun loadState(): TrackerState {
        val current = prefs.getInt(KEY_CURRENT_STREAK, 0)
        val max = prefs.getInt(KEY_MAX_STREAK, 0)
        val total = prefs.getInt(KEY_TOTAL_ANSWERED, 0)
        val correct = prefs.getInt(KEY_TOTAL_CORRECT, 0)
        return TrackerState(
            currentStreakAcertos = current,
            maxStreakAcertos = max,
            totalQuestoesRespondidas = total,
            totalQuestoesCorretas = correct
        )
    }

    @Synchronized
    fun onQuestionAnswered(isCorrect: Boolean) {
        val cur = _state.value
        val newTotal = cur.totalQuestoesRespondidas + 1
        val newCorrect = if (isCorrect) cur.totalQuestoesCorretas + 1 else cur.totalQuestoesCorretas
        val newCurrentStreak = if (isCorrect) cur.currentStreakAcertos + 1 else 0
        val newMaxStreak = maxOf(cur.maxStreakAcertos, newCurrentStreak)

        prefs.edit()
            .putInt(KEY_CURRENT_STREAK, newCurrentStreak)
            .putInt(KEY_MAX_STREAK, newMaxStreak)
            .putInt(KEY_TOTAL_ANSWERED, newTotal)
            .putInt(KEY_TOTAL_CORRECT, newCorrect)
            .apply()

        _state.value = TrackerState(
            currentStreakAcertos = newCurrentStreak,
            maxStreakAcertos = newMaxStreak,
            totalQuestoesRespondidas = newTotal,
            totalQuestoesCorretas = newCorrect
        )
    }

    companion object {
        private const val PREFS_NAME = "fase_policial_medalhas_prefs"
        private const val KEY_CURRENT_STREAK = "key_current_consecutive_correct"
        private const val KEY_MAX_STREAK = "key_max_consecutive_correct"
        private const val KEY_TOTAL_ANSWERED = "key_total_answered_questions"
        private const val KEY_TOTAL_CORRECT = "key_total_correct_questions"
    }
}
