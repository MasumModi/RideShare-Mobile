package org.rideshare.authentication.`data`.database

import androidx.room.RoomDatabaseConstructor

public actual object UserDatabaseConstructor : RoomDatabaseConstructor<UserDatabase> {
  actual override fun initialize(): UserDatabase =
      org.rideshare.authentication.`data`.database.UserDatabase_Impl()
}
