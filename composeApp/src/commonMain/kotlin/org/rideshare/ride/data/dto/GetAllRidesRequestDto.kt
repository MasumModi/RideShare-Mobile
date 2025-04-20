package org.rideshare.ride.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetAllRidesRequestDto(
    @SerialName("city") val city: String = "",
    @SerialName("time") val time: String = "",
    @SerialName("seats") val seats: Int = 0,
    @SerialName("startDate") val startDate: String = "",
    @SerialName("endDate") val endDate: String = "",
    @SerialName("page") val page: Int = 1,
    @SerialName("limit") val limit: Int = 10
)