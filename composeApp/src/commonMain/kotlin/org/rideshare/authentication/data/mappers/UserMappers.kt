package org.rideshare.authentication.data.mappers

import org.rideshare.authentication.data.database.UserEntity
import org.rideshare.authentication.domain.UserData

fun UserData.toUserEntity(): UserEntity {
    return UserEntity(
        googleUserId = googleUserId,
        googleUsername = googleUsername,
        googleProfilePhotoUrl = googleProfilePhotoUrl,
        googleAccessToken = googleAccessToken,
        apiUserId = apiUserId,
        apiAccessToken = apiAccessToken,
    )
}

fun UserEntity.toUserData(): UserData {
    return UserData(
        googleUserId = googleUserId,
        googleUsername = googleUsername,
        googleProfilePhotoUrl = googleProfilePhotoUrl,
        googleAccessToken = googleAccessToken,
        apiUserId = apiUserId,
        apiAccessToken = apiAccessToken,
    )
}