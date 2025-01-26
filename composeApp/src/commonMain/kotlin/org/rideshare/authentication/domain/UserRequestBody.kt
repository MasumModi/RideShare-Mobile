package org.rideshare.authentication.domain

data class UserRequestBody(
    val googleUserId: String,
    val googleUsername: String?,
    val googleProfilePhotoUrl: String?
)