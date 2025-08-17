package org.example.beteno.domain

data class SettingsUiState(
    val morningReminderEnabled: Boolean = false,
    val eveningReminderEnabled: Boolean = false,
    val morningTime: String = "09:00",
    val eveningTime: String = "21:00"
)