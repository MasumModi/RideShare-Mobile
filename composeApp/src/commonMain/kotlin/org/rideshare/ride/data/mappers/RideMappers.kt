package org.rideshare.ride.data.mappers

import org.rideshare.ride.data.dto.RidePostResponseDto
import org.rideshare.ride.domain.RideData

fun RidePostResponseDto.toRideData(): RideData {
    return RideData(
        postId = data.postId,
        userId = data.userId,
        isDriver = data.isDriver,
        pickupLocation = data.pickupLocation,
        dropOffLocation = data.dropOffLocation,
        date = data.date,
        time = data.time,
        bags = data.bags,
        seats = data.seats,
        isFlexibleTime = data.isFlexibleTime
    )
}