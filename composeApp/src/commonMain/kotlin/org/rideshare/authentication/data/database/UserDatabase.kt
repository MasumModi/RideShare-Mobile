package org.rideshare.authentication.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [UserEntity::class],
    version = 1
)
abstract class UserDatabase: RoomDatabase() {
    abstract val authenticationDao: AuthenticationDao

    companion object {
        const val DATABASE_NAME = "user_db"
    }
}