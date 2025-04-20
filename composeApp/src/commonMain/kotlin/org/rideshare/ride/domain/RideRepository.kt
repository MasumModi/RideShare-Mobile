package org.rideshare.ride.domain

import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.ride.data.dto.GetAllRidesRequestDto
import org.rideshare.ride.data.dto.RidePostRequestDto

interface RideRepository {
    suspend fun ridePost(
        ridePostRequestData: RidePostRequestDto
    ): Result<RideData, DataError.Remote>

    suspend fun getAllRides(
        getAllRidesRequestData: GetAllRidesRequestDto
    ): Result<List<RideData>, DataError.Remote>
}