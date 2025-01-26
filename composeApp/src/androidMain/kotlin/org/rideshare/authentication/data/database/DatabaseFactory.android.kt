package org.rideshare.authentication.data.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import org.rideshare.authentication.data.database.UserDatabase.Companion.DATABASE_NAME

actual class DatabaseFactory(
    private val context: Context
) {
    actual fun create(): RoomDatabase.Builder<UserDatabase> {
        val appContext = context.applicationContext
        val dbFile = appContext.getDatabasePath(DATABASE_NAME)

        return Room.databaseBuilder(
            context = appContext,
            name = dbFile.absolutePath
        )
    }
}