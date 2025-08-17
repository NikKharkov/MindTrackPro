package org.example.beteno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.graphics.toColorInt
import androidx.core.view.WindowInsetsControllerCompat
import com.mmk.kmpnotifier.notification.NotifierManager
import com.mmk.kmpnotifier.notification.configuration.NotificationPlatformConfiguration
import org.example.beteno.di.appModule
import org.example.beteno.di.platformModule
import org.example.beteno.ui.navigation.App
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

@Suppress("DEPRECATION")
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        NotifierManager.initialize(
            configuration = NotificationPlatformConfiguration.Android(
                notificationIconResId = R.drawable.ic_notification,
                showPushNotification = true,
            )
        )

        startKoin {
            androidContext(this@MainActivity)
            modules(appModule, platformModule)
        }

        super.onCreate(savedInstanceState)

        window.statusBarColor = "#80EE99CE".toColorInt()
        window.navigationBarColor = "#80EE99CE".toColorInt()

        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.isAppearanceLightStatusBars = true
        controller.isAppearanceLightNavigationBars = true

        setContent {
            App()
        }
    }
}
