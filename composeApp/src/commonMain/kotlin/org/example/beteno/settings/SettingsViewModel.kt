package org.example.beteno.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.beteno.notifications.NotificationManager
import org.example.beteno.domain.SettingsUiState

class SettingsViewModel(
    private val appSettings: AppSettings,
    private val notificationManager: NotificationManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        SettingsUiState(
            morningReminderEnabled = appSettings.morningReminderEnabled,
            eveningReminderEnabled = appSettings.eveningReminderEnabled,
            morningTime = appSettings.morningReminderTime,
            eveningTime = appSettings.eveningReminderTime
        )
    )
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    fun updateMorningReminder(enabled: Boolean) {
        viewModelScope.launch {
            appSettings.morningReminderEnabled = enabled
            _uiState.value = _uiState.value.copy(morningReminderEnabled = enabled)

            if (enabled) {
                notificationManager.scheduleMorningReminder()
            } else {
                notificationManager.cancelMorningReminder()
            }
        }
    }

    fun updateEveningReminder(enabled: Boolean) {
        viewModelScope.launch {
            appSettings.eveningReminderEnabled = enabled
            _uiState.value = _uiState.value.copy(eveningReminderEnabled = enabled)

            if (enabled) {
                notificationManager.scheduleEveningReminder()
            } else {
                notificationManager.cancelEveningReminder()
            }
        }
    }
}