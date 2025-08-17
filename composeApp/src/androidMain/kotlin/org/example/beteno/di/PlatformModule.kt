package org.example.beteno.di

import org.example.beteno.data.AndroidDatabaseDriverFactory
import org.example.beteno.data.database.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platformModule = module {
    single<DatabaseDriverFactory> { AndroidDatabaseDriverFactory(androidContext()) }
}