package org.example.beteno.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import org.example.beteno.data.database.BetenoDatabase
import org.example.beteno.data.database.DatabaseDriverFactory

class IOSDatabaseDriverFactory : DatabaseDriverFactory {
    override fun createDriver(): SqlDriver {
        return NativeSqliteDriver(BetenoDatabase.Schema,"beteno_db")
    }
}