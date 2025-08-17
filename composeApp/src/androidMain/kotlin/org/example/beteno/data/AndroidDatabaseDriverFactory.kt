package org.example.beteno.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import org.example.beteno.data.database.BetenoDatabase
import org.example.beteno.data.database.DatabaseDriverFactory

class AndroidDatabaseDriverFactory(private val context: Context): DatabaseDriverFactory {
    override fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(BetenoDatabase.Schema,context,"beteno_db")
    }
}