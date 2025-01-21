package org.rideshare.authentication.data.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

actual class DatabaseFactory(
    private val context: Context
) {
    actual fun create(): RoomDatabase.Builder<UserDatabase> {
        val appContext = context.applicationContext
        val dbFile = appContext.getDatabasePath(UserDatabase.DATABASE_NAME)

        return Room.databaseBuilder(
            context = appContext,
            klass = UserDatabase::class.java,
            name = dbFile.name
        )
    }
}