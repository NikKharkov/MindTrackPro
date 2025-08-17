package org.example.beteno.settings

import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import org.example.beteno.domain.FocusCategory
import org.example.beteno.domain.VisitType

class DailyVisitTracker {
    private val appSettings = AppSettings.instance

    fun recordVisit(): VisitType {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault()).toString()
        val lastVisitDate = appSettings.lastVisitDate
        val currentVisitCount = appSettings.todayVisitCount

        return if (lastVisitDate != today) {
            appSettings.lastVisitDate = today
            appSettings.todayVisitCount = 1
            clearTodayFocus()
            VisitType.FIRST_TODAY
        } else {
            val newCount = currentVisitCount + 1
            appSettings.todayVisitCount = newCount

            when (newCount) {
                2 -> VisitType.SECOND_TODAY
                else -> VisitType.OTHER_TODAY
            }
        }
    }

    fun isFocusSelectedToday(): Boolean {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault()).toString()
        return appSettings.focusSelectedDate == today && appSettings.selectedFocusForToday.isNotEmpty()
    }

    fun saveFocusForToday(focusCategory: FocusCategory) {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault()).toString()
        appSettings.selectedFocusForToday = focusCategory.name
        appSettings.focusSelectedDate = today
    }

    fun getTodayFocus(): FocusCategory? {
        return if (isFocusSelectedToday()) {
            try {
                FocusCategory.valueOf(appSettings.selectedFocusForToday)
            } catch (e: IllegalArgumentException) {
                null
            }
        } else null
    }

    private fun clearTodayFocus() {
        appSettings.selectedFocusForToday = ""
        appSettings.focusSelectedDate = ""
    }
}