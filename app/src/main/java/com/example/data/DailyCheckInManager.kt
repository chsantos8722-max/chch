package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.DailyCheckInHelper
import com.example.model.DailyCheckInState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Gerenciador persistente do Sistema de Check-in Diário e Sequência de Estudos.
 * Persiste dados em SharedPreferences para garantir durabilidade mesmo se o app for fechado.
 */
class DailyCheckInManager(context: Context) {

    private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    private val _checkInState = MutableStateFlow(loadInitialState())
    val checkInState: StateFlow<DailyCheckInState> = _checkInState.asStateFlow()

    private fun loadInitialState(): DailyCheckInState {
        val today = DailyCheckInHelper.getTodayDateString()
        val yesterday = DailyCheckInHelper.getYesterdayDateString()

        val lastCheckIn = prefs.getString(KEY_LAST_CHECK_IN_DATE, null)
        val lastStudyDate = prefs.getString(KEY_LAST_STUDY_DATE, null)
        val lastDismissedDate = prefs.getString(KEY_LAST_DISMISSED_DATE, null)
        val lastShownDate = prefs.getString(KEY_LAST_SHOWN_DATE, null)
        var streak = prefs.getInt(KEY_CONSECUTIVE_DAYS, 0)
        var todaySeconds = if (lastStudyDate == today) prefs.getInt(KEY_TODAY_STUDY_SECONDS, 0) else 0
        val totalXp = prefs.getInt(KEY_TOTAL_PATENTE_XP, 0)
        val isCheckedInToday = (lastCheckIn == today)

        // Só exibe na PRIMEIRA abertura do dia. Marca imediatamente como exibido para hoje!
        val shouldShowToday = (lastShownDate != today) && (lastDismissedDate != today) && !isCheckedInToday

        if (shouldShowToday) {
            prefs.edit().putString(KEY_LAST_SHOWN_DATE, today).apply()
        }

        // Se o último check-in não foi hoje nem ontem e streak > 0, a sequência foi quebrada
        if (lastCheckIn != null && lastCheckIn != today && lastCheckIn != yesterday && !isCheckedInToday) {
            streak = 0
            prefs.edit().putInt(KEY_CONSECUTIVE_DAYS, 0).apply()
        }

        val historySet = prefs.getStringSet(KEY_HISTORY_DATES, emptySet()) ?: emptySet()
        val weekDays = DailyCheckInHelper.buildWeekDaysStatus(historySet)
        val assiduidadeTotal = historySet.size.coerceAtLeast(if (isCheckedInToday) 1 else 0).coerceAtLeast(streak)

        return DailyCheckInState(
            consecutiveDays = streak,
            todayStudySeconds = todaySeconds,
            isCheckedInToday = isCheckedInToday,
            totalPatenteXp = totalXp,
            totalAssiduidadeDays = assiduidadeTotal,
            lastCheckInDate = lastCheckIn,
            lastDismissedDate = lastDismissedDate,
            lastShownDate = if (shouldShowToday) today else lastShownDate,
            shouldShowOnStartup = shouldShowToday,
            isTimerRunning = false,
            weekDays = weekDays
        )
    }

    fun addStudySeconds(seconds: Int) {
        val current = _checkInState.value
        val today = DailyCheckInHelper.getTodayDateString()
        val lastStudyDate = prefs.getString(KEY_LAST_STUDY_DATE, null)
        val baseSeconds = if (lastStudyDate == today) current.todayStudySeconds else 0
        val newSeconds = (baseSeconds + seconds).coerceAtLeast(0)

        // Throttle disk writes: persist every 10 seconds or on bulk increment to prevent I/O stutter
        if (newSeconds % 10 == 0 || seconds >= 10) {
            prefs.edit()
                .putString(KEY_LAST_STUDY_DATE, today)
                .putInt(KEY_TODAY_STUDY_SECONDS, newSeconds)
                .apply()
        }

        _checkInState.value = current.copy(
            todayStudySeconds = newSeconds
        )
    }

    fun complete15MinutesStudy() {
        val required = 15 * 60
        addStudySeconds(required)
    }

    fun performCheckIn(): String {
        val current = _checkInState.value
        val today = DailyCheckInHelper.getTodayDateString()
        val yesterday = DailyCheckInHelper.getYesterdayDateString()

        if (current.isCheckedInToday) {
            return "Check-in de hoje já foi realizado! Volte amanhã para continuar sua sequência."
        }

        if (current.todayStudySeconds < current.requiredSeconds) {
            val remainingMins = (current.requiredSeconds - current.todayStudySeconds + 59) / 60
            return "Meta não atingida. Estude mais $remainingMins minuto(s) para liberar o Check-in!"
        }

        // Determina nova sequência de dias consecutivos
        val newStreak = when (current.lastCheckInDate) {
            yesterday -> current.consecutiveDays + 1
            today -> current.consecutiveDays
            else -> 1 // Primeira vez ou reinício de sequência
        }

        val xpEarned = 100 + ((newStreak - 1) * 25).coerceAtMost(150)
        val newTotalXp = current.totalPatenteXp + xpEarned

        val historySet = prefs.getStringSet(KEY_HISTORY_DATES, emptySet())?.toMutableSet() ?: mutableSetOf()
        historySet.add(today)

        prefs.edit()
            .putString(KEY_LAST_CHECK_IN_DATE, today)
            .putString(KEY_LAST_DISMISSED_DATE, today)
            .putString(KEY_LAST_SHOWN_DATE, today)
            .putInt(KEY_CONSECUTIVE_DAYS, newStreak)
            .putInt(KEY_TOTAL_PATENTE_XP, newTotalXp)
            .putStringSet(KEY_HISTORY_DATES, historySet)
            .apply()

        val updatedWeekDays = DailyCheckInHelper.buildWeekDaysStatus(historySet)

        _checkInState.value = current.copy(
            consecutiveDays = newStreak,
            isCheckedInToday = true,
            totalPatenteXp = newTotalXp,
            totalAssiduidadeDays = historySet.size.coerceAtLeast(newStreak),
            lastCheckInDate = today,
            lastDismissedDate = today,
            lastShownDate = today,
            shouldShowOnStartup = false,
            weekDays = updatedWeekDays
        )

        return "🎖️ Check-in confirmado! Você ganhou +$xpEarned XP para sua Patente! Sequência atual: $newStreak dia(s) consecutivo(s)."
    }

    fun dismissToday() {
        val today = DailyCheckInHelper.getTodayDateString()
        prefs.edit()
            .putString(KEY_LAST_DISMISSED_DATE, today)
            .putString(KEY_LAST_SHOWN_DATE, today)
            .apply()
        _checkInState.value = _checkInState.value.copy(
            lastDismissedDate = today,
            lastShownDate = today,
            shouldShowOnStartup = false
        )
    }

    fun checkDateRollover() {
        _checkInState.value = loadInitialState()
    }

    fun setTimerRunning(isRunning: Boolean) {
        if (!isRunning) {
            val today = DailyCheckInHelper.getTodayDateString()
            prefs.edit()
                .putString(KEY_LAST_STUDY_DATE, today)
                .putInt(KEY_TODAY_STUDY_SECONDS, _checkInState.value.todayStudySeconds)
                .apply()
        }
        _checkInState.value = _checkInState.value.copy(isTimerRunning = isRunning)
    }

    companion object {
        private const val PREFS_NAME = "daily_checkin_prefs"
        private const val KEY_LAST_CHECK_IN_DATE = "key_last_check_in_date"
        private const val KEY_LAST_STUDY_DATE = "key_last_study_date"
        private const val KEY_LAST_DISMISSED_DATE = "key_last_dismissed_date"
        private const val KEY_LAST_SHOWN_DATE = "key_last_shown_date"
        private const val KEY_TODAY_STUDY_SECONDS = "key_today_study_seconds"
        private const val KEY_CONSECUTIVE_DAYS = "key_consecutive_days"
        private const val KEY_TOTAL_PATENTE_XP = "key_total_patente_xp"
        private const val KEY_HISTORY_DATES = "key_history_dates"
    }
}
