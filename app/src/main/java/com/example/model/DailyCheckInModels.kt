package com.example.model

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Status individual de cada dia da semana para o calendário do Check-in.
 */
data class CheckInDayStatus(
    val dayName: String, // Seg, Ter, Qua, etc.
    val dayNumber: Int,  // Dia do mês
    val isCompleted: Boolean,
    val isToday: Boolean,
    val isFuture: Boolean
)

/**
 * Estado completo do Sistema de Check-in Diário.
 */
data class DailyCheckInState(
    val consecutiveDays: Int = 0,
    val todayStudySeconds: Int = 0,
    val isCheckedInToday: Boolean = false,
    val totalPatenteXp: Int = 0,
    val totalAssiduidadeDays: Int = 0,
    val lastCheckInDate: String? = null,
    val lastDismissedDate: String? = null,
    val lastShownDate: String? = null,
    val shouldShowOnStartup: Boolean = false,
    val isTimerRunning: Boolean = false,
    val weekDays: List<CheckInDayStatus> = emptyList()
) {
    val isFirstOpenOfTheDay: Boolean
        get() = shouldShowOnStartup && (lastDismissedDate != DailyCheckInHelper.getTodayDateString()) && !isCheckedInToday

    val requiredSeconds: Int = 15 * 60 // 15 minutos = 900 segundos

    val isGoalCompleted: Boolean
        get() = todayStudySeconds >= requiredSeconds

    val progressFraction: Float
        get() = (todayStudySeconds.toFloat() / requiredSeconds.toFloat()).coerceIn(0f, 1f)

    val progressPercent: Int
        get() = (progressFraction * 100).toInt()

    val remainingSeconds: Int
        get() = (requiredSeconds - todayStudySeconds).coerceAtLeast(0)

    val formattedRemainingTime: String
        get() {
            val mins = remainingSeconds / 60
            val secs = remainingSeconds % 60
            return String.format(Locale.ROOT, "%02d:%02d", mins, secs)
        }

    val formattedTodayStudyTime: String
        get() {
            val mins = todayStudySeconds / 60
            val secs = todayStudySeconds % 60
            return String.format(Locale.ROOT, "%02d:%02d", mins, secs)
        }

    /**
     * Bônus de XP diário: 100 XP base + 25 XP por dia consecutivo adicional.
     */
    val nextXpReward: Int
        get() = 100 + ((consecutiveDays) * 25).coerceAtMost(250)
}

object DailyCheckInHelper {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.ROOT)

    fun getTodayDateString(): String = dateFormat.format(Date())

    fun getYesterdayDateString(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return dateFormat.format(cal.time)
    }

    fun buildWeekDaysStatus(historyDates: Set<String>): List<CheckInDayStatus> {
        val cal = Calendar.getInstance()
        val today = cal.get(Calendar.DAY_OF_YEAR)
        val todayYear = cal.get(Calendar.YEAR)

        // Ajusta para o início da semana (Segunda-feira)
        cal.firstDayOfWeek = Calendar.MONDAY
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)

        val dayNames = listOf("Seg", "Ter", "Qua", "Qui", "Sex", "Sáb", "Dom")
        val result = mutableListOf<CheckInDayStatus>()

        for (i in 0 until 7) {
            val dateStr = dateFormat.format(cal.time)
            val calDay = cal.get(Calendar.DAY_OF_YEAR)
            val calYear = cal.get(Calendar.YEAR)

            val isToday = (calDay == today && calYear == todayYear)
            val isFuture = (calYear > todayYear) || (calYear == todayYear && calDay > today)
            val isCompleted = historyDates.contains(dateStr)

            result.add(
                CheckInDayStatus(
                    dayName = dayNames[i],
                    dayNumber = cal.get(Calendar.DAY_OF_MONTH),
                    isCompleted = isCompleted,
                    isToday = isToday,
                    isFuture = isFuture
                )
            )
            cal.add(Calendar.DAY_OF_WEEK, 1)
        }
        return result
    }
}
