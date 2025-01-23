package org.rideshare.authentication.data.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface AuthenticationDao {

    @Upsert
    suspend fun upsert(user: UserEntity)

    @Query("SELECT * FROM UserEntity ORDER BY googleUserId DESC LIMIT 1")
    suspend fun getUser(): UserEntity?

    @Query("DELETE FROM UserEntity")
    suspend fun deleteUser()
}