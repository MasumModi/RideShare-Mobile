package org.rideshare.authentication.domain

data class UserData(
    val tokenId: String?,
    val userId: String,
    val username: String?,
    val profilePictureUrl: String?
)