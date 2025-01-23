package org.rideshare.authentication.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class UserEntity(
    @PrimaryKey(autoGenerate = false) val googleUserId: String,
    val googleUsername: String?,
    val googleProfilePhotoUrl: String?,
    val googleAccessToken: String?,
    val apiUserId: String,
    val apiAccessToken: String
)
