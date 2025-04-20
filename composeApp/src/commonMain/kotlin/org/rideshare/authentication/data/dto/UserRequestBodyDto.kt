package org.rideshare.authentication.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserRequestBodyDto(
    @SerialName("googleUserId") val googleUserId: String,
    @SerialName("googleUsername") val googleUsername: String?,
    @SerialName("googleProfilePhotoUrl") val googleProfilePhotoUrl: String?
)