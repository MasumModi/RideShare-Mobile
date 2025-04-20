package org.rideshare.ride.data.network

import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.ride.data.dto.GetAllRidesRequestDto
import org.rideshare.ride.data.dto.GetAllRidesResponseDto
import org.rideshare.ride.data.dto.RidePostRequestDto
import org.rideshare.ride.data.dto.RidePostResponseDto

interface RemoteRideDataSource {

    suspend fun postRide(
        ridePostRequestData: RidePostRequestDto
    ): Result<RidePostResponseDto, DataError.Remote>

    suspend fun getAllRides(
        getAllRidesRequestData: GetAllRidesRequestDto
    ): Result<GetAllRidesResponseDto, DataError.Remote>
}