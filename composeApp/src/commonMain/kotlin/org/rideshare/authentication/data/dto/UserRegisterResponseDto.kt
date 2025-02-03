package org.rideshare.authentication.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserRegisterResponseDto(
    @SerialName("data") val data: UserRegisterDto,
    @SerialName("message") val message: String,
)

@Serializable
data class UserRegisterDto(
    @SerialName("user") val user: UserDataDto
)

@Serializable
data class UserDataDto(
    @SerialName("googleUserId") val googleUserId: String,
    @SerialName("googleUsername") val googleUsername: String,
    @SerialName("googleProfilePhotoUrl") val googleProfilePhotoUrl: String,
    @SerialName("userId") val apiUserId: String,
    @SerialName("apiAccessToken") val apiAccessToken: String,
)