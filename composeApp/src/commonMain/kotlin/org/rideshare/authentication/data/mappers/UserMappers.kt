package org.rideshare.authentication.data.mappers

import com.mmk.kmpauth.google.GoogleUser
import org.rideshare.authentication.data.database.UserEntity
import org.rideshare.authentication.data.dto.UserDataDto
import org.rideshare.authentication.data.dto.UserRequestBodyDto
import org.rideshare.authentication.domain.UserData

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

fun GoogleUser.toUserRequestBody(): UserRequestBodyDto {
    return UserRequestBodyDto(
        googleUserId = idToken,
        googleUsername = displayName,
        googleProfilePhotoUrl = profilePicUrl
    )
}