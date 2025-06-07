package org.rideshare.authentication.data.database

import androidx.room.RoomDatabase

actual class DatabaseFactory {
    actual fun create(): RoomDatabase.Builder<UserDatabase> {
        error("Not implemented for JVM tests")
    }
}
