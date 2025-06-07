package org.rideshare.authentication.data.database

import androidx.room.RoomDatabaseConstructor

actual object UserDatabaseConstructor : RoomDatabaseConstructor<UserDatabase> {
    override fun initialize(): UserDatabase {
        error("Not implemented for JVM tests")
    }
}
