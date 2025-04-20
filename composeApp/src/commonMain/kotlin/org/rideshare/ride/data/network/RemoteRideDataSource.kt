package org.rideshare.ride.data.network

import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.ride.data.dto.RidePostRequestBodyDto
import org.rideshare.ride.data.dto.RidePostResponseDto

interface RemoteRideDataSource {

    suspend fun postRide(
        ridePostRequestData: RidePostRequestBodyDto
    ): Result<RidePostResponseDto, DataError.Remote>

}