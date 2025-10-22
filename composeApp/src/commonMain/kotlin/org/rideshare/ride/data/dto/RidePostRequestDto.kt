package org.rideshare.ride.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RidePostRequestDto(
    @SerialName("userId") val userId: String = "",
    @SerialName("isDriver") val isDriver: Boolean,
    @SerialName("pickupLocation") val pickupLocation: String,
    @SerialName("dropOffLocation") val dropOffLocation: String,
    @SerialName("date") val date: String,
    @SerialName("time") val time: String,
    @SerialName("isFlexibleTime") val isFlexibleTime: Boolean,
    @SerialName("bags") val bags: Int,
    @SerialName("seats") val seats: Int
)