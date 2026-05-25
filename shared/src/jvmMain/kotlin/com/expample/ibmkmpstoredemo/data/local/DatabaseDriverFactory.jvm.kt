package com.expample.ibmkmpstoredemo.data.local

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.expample.ibmkmpstoredemo.database.StoreDatabase
import java.io.File

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val databaseFile = File("store.db")
        val driver = JdbcSqliteDriver("jdbc:sqlite:store.db")
        if(!databaseFile.exists()){
            StoreDatabase.Schema.create(driver)
        }
        return driver    }
}