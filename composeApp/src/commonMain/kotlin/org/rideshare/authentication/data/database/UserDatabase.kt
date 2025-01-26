package org.rideshare.authentication.data.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [UserEntity::class],
    version = 1
)
@ConstructedBy(
    UserDatabaseConstructor::class
)
abstract class UserDatabase: RoomDatabase() {
    abstract val authenticationDao: AuthenticationDao

    companion object {
        const val DATABASE_NAME = "ride_share_user.db"
    }
}