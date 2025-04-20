package org.rideshare.ride.domain

import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.ride.data.dto.RidePostRequestBodyDto

interface RideRepository {
    suspend fun ridePost(
        ridePostRequestData: RidePostRequestBodyDto
    ): Result<RideData, DataError.Remote>
}