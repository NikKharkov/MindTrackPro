package org.example.beteno

import androidx.compose.ui.window.ComposeUIViewController
import com.mmk.kmpnotifier.notification.NotifierManager
import com.mmk.kmpnotifier.notification.configuration.NotificationPlatformConfiguration
import org.example.beteno.di.appModule
import org.example.beteno.di.platformModule
import org.example.beteno.ui.navigation.App
import org.koin.core.context.startKoin

fun MainViewController() = ComposeUIViewController {
    try {
        NotifierManager.initialize(
            configuration = NotificationPlatformConfiguration.Ios(
                showPushNotification = true,
                askNotificationPermissionOnStart = false
            )
        )

        startKoin {
            modules(appModule, platformModule)
        }
    } catch (e: Exception) {
        println("Koin init error: ${e.message}")
    }
    App()
}