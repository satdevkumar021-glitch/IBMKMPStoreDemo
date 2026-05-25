package com.expample.ibmkmpstoredemo.data.local

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.expample.ibmkmpstoredemo.database.StoreDatabase

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(
            schema = StoreDatabase.Schema,
            name = "store.db"
        )
    }
}
