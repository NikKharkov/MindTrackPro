package org.example.beteno.settings

import com.russhwolf.settings.Settings

class AppSettings {
    private val settings = Settings()

    var isFirstLaunch: Boolean
        get() = settings.getBoolean("is_first_launch", true)
        set(value) = settings.putBoolean("is_first_launch", value)

    var lastVisitDate: String
        get() = settings.getString("last_visit_date", "")
        set(value) = settings.putString("last_visit_date", value)

    var todayVisitCount: Int
        get() = settings.getInt("today_visit_count", 0)
        set(value) = settings.putInt("today_visit_count", value)

    var selectedFocusForToday: String
        get() = settings.getString("selected_focus_today", "")
        set(value) = settings.putString("selected_focus_today", value)

    var focusSelectedDate: String
        get() = settings.getString("focus_selected_date", "")
        set(value) = settings.putString("focus_selected_date", value)

    var morningReminderEnabled: Boolean
        get() = settings.getBoolean("morning_reminder_enabled", false)
        set(value) = settings.putBoolean("morning_reminder_enabled", value)

    var eveningReminderEnabled: Boolean
        get() = settings.getBoolean("evening_reminder_enabled", false)
        set(value) = settings.putBoolean("evening_reminder_enabled", value)

    var morningReminderTime: String
        get() = settings.getString("morning_reminder_time", "09:00")
        set(value) = settings.putString("morning_reminder_time", value)

    var eveningReminderTime: String
        get() = settings.getString("evening_reminder_time", "21:00")
        set(value) = settings.putString("evening_reminder_time", value)

    companion object {
        val instance = AppSettings()
    }
}