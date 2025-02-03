package org.rideshare.authentication.domain

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserRequestBody(
    @SerialName("googleUserId") val googleUserId: String,
    @SerialName("googleUsername") val googleUsername: String?,
    @SerialName("googleProfilePhotoUrl") val googleProfilePhotoUrl: String?
)