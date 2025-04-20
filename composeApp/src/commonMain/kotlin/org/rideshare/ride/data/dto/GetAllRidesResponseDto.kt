package org.rideshare.ride.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetAllRidesResponseDto(
    @SerialName("data") val data: List<RideDataDto>,
    @SerialName("message") val message: String,
    @SerialName("pagination") val pagination: PaginationDto
)

@Serializable
data class PaginationDto(
    @SerialName("totalRides") val totalRides: Int,
    @SerialName("totalPages") val totalPages: Int,
    @SerialName("currentPage") val currentPage: Int,
    @SerialName("limit") val limit: Int
)