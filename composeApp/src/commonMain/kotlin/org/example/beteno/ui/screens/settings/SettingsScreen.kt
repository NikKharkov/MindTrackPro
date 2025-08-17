package org.example.beteno.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.beteno.settings.SettingsViewModel
import org.example.beteno.ui.screens.settings.components.ReminderItem
import org.koin.compose.koinInject

@Composable
fun SettingsScreen() {
    val viewModel: SettingsViewModel = koinInject()
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Settings",
            fontSize = 28.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.White.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Reminders",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            ReminderItem(
                title = "Morning Reminder:",
                subtitle = "Choose focus for today?",
                checked = uiState.morningReminderEnabled,
                onCheckedChange = { enabled ->
                    viewModel.updateMorningReminder(enabled)
                }
            )

            ReminderItem(
                title = "Evening Reminder",
                subtitle = "How did it go today?",
                checked = uiState.eveningReminderEnabled,
                onCheckedChange = { enabled ->
                    viewModel.updateEveningReminder(enabled)
                }
            )
        }
    }
}