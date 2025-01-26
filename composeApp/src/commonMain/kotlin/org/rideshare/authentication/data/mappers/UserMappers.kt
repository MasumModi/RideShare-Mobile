package org.rideshare.authentication.data.mappers

import com.mmk.kmpauth.google.GoogleUser
import org.rideshare.authentication.data.database.UserEntity
import org.rideshare.authentication.data.dto.UserDataDto
import org.rideshare.authentication.domain.UserData
import org.rideshare.authentication.domain.UserRequestBody

fun UserDataDto.toUserData(): UserData {
    return UserData(
        googleUserId = googleUserId,
        googleUsername = googleUsername,
        googleProfilePhotoUrl = googleProfilePhotoUrl,
        apiUserId = apiUserId,
        apiAccessToken = apiAccessToken
    )
}

fun UserData.toUserEntity(): UserEntity {
    return UserEntity(
        googleUserId = googleUserId,
        googleUsername = googleUsername,
        googleProfilePhotoUrl = googleProfilePhotoUrl,
        apiUserId = apiUserId,
        apiAccessToken = apiAccessToken,
    )
}

fun UserEntity.toUserData(): UserData {
    return UserData(
        googleUserId = googleUserId,
        googleUsername = googleUsername,
        googleProfilePhotoUrl = googleProfilePhotoUrl,
        apiUserId = apiUserId,
        apiAccessToken = apiAccessToken,
    )
}

fun GoogleUser.toUserRequestBody(): UserRequestBody {
    return UserRequestBody(
        googleUserId = idToken,
        googleUsername = displayName,
        googleProfilePhotoUrl = profilePicUrl
    )
}