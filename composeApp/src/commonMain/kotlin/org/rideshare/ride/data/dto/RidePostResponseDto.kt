package org.rideshare.ride.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RidePostResponseDto(
    @SerialName("data") val data: RideDataDto,
    @SerialName("message") val message: String
)

@Serializable
data class RideDataDto(
    @SerialName("postId") val postId: String,
    @SerialName("userId") val userId: String,
    @SerialName("isDriver") val isDriver: Boolean,
    @SerialName("date") val date: String,
    @SerialName("time") val time: String,
    @SerialName("pickupLocation") val pickupLocation: String,
    @SerialName("dropOffLocation") val dropOffLocation: String,
    @SerialName("bags") val bags: Int,
    @SerialName("seats") val seats: Int,
    @SerialName("isFlexibleTime") val isFlexibleTime: Boolean
)