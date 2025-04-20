package org.rideshare.ride.data.repository

import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.core.domain.map
import org.rideshare.ride.data.dto.RidePostRequestBodyDto
import org.rideshare.ride.data.mappers.toRideData
import org.rideshare.ride.data.network.RemoteRideDataSource
import org.rideshare.ride.domain.RideData
import org.rideshare.ride.domain.RideRepository

class DefaultRideRepository(
    private val remoteRideDataSource: RemoteRideDataSource
): RideRepository {

    override suspend fun ridePost(
        ridePostRequestData: RidePostRequestBodyDto
    ): Result<RideData, DataError.Remote> {
        return remoteRideDataSource
            .postRide(ridePostRequestData)
            .map { dto ->
                dto.toRideData()
            }
    }

}