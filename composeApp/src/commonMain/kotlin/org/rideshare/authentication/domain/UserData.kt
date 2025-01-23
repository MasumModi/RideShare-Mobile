package org.rideshare.authentication.domain

data class UserData(
    val googleUserId: String,
    val googleUsername: String?,
    val googleProfilePhotoUrl: String?,
    val googleAccessToken: String?,
    val apiUserId: String,
    val apiAccessToken: String
)