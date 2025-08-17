package org.example.beteno.di

import org.example.beteno.data.IOSDatabaseDriverFactory
import org.example.beteno.data.database.DatabaseDriverFactory
import org.koin.dsl.module

actual val platformModule = module {
    single<DatabaseDriverFactory> { IOSDatabaseDriverFactory() }
}