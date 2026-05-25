package com.expample.ibmkmpstoredemo.data.local

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.expample.ibmkmpstoredemo.AndroidPlatform
import com.expample.ibmkmpstoredemo.database.StoreDatabase

actual class DatabaseDriverFactory(
    private val context: Context
) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(
            schema = StoreDatabase.Schema,
            context = context,
            name = "store.db"
        )
    }
}