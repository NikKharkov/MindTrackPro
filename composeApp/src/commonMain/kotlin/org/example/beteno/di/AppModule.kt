package org.example.beteno.di

import org.example.beteno.data.database.Database
import org.example.beteno.data.database.NotesViewModel
import org.example.beteno.settings.AppSettings
import org.example.beteno.settings.SettingsViewModel
import org.example.beteno.notifications.NotificationManager
import org.koin.dsl.module

val appModule = module {

    single { Database(get()) }

    single { NotesViewModel(get()) }

    single { AppSettings.instance }

    single { NotificationManager() }

    single { SettingsViewModel(get(),get()) }
}