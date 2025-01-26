package org.rideshare.authentication.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserRegisterResponseDto(
    @SerialName("user") val data: UserDataDto
)