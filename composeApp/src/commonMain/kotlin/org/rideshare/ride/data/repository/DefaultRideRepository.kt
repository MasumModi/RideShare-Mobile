package org.rideshare.ride.data.repository

import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.core.domain.map
import org.rideshare.ride.data.dto.GetAllRidesRequestDto
import org.rideshare.ride.data.dto.RidePostRequestDto
import org.rideshare.ride.data.mappers.toRideData
import org.rideshare.ride.data.mappers.toRideDataList
import org.rideshare.ride.data.network.RemoteRideDataSource
import org.rideshare.ride.domain.RideData
import org.rideshare.ride.domain.RideRepository

class DefaultRideRepository(
    private val remoteRideDataSource: RemoteRideDataSource
): RideRepository {

    override suspend fun ridePost(
        ridePostRequestData: RidePostRequestDto
    ): Result<RideData, DataError.Remote> {
        return remoteRideDataSource
            .postRide(ridePostRequestData)
            .map { dto ->
                dto.toRideData()
            }
    }

    override suspend fun getAllRides(
        getAllRidesRequestData: GetAllRidesRequestDto
    ): Result<List<RideData>, DataError.Remote> {
        return remoteRideDataSource
            .getAllRides(getAllRidesRequestData)
            .map { dto ->
                dto.toRideDataList()
            }
    }

}