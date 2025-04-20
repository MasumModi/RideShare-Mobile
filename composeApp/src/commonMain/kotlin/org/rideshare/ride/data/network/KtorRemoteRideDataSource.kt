package org.rideshare.ride.data.network

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.rideshare.core.data.safeCall
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.ride.data.dto.GetAllRidesRequestDto
import org.rideshare.ride.data.dto.GetAllRidesResponseDto
import org.rideshare.ride.data.dto.RidePostRequestDto
import org.rideshare.ride.data.dto.RidePostResponseDto


private const val BASE_URL = "https://ride-share-web-nu.vercel.app/api"

class KtorRemoteRideDataSource(
    private val httpClient: HttpClient
): RemoteRideDataSource {

    override suspend fun postRide(
        ridePostRequestData: RidePostRequestDto
    ): Result<RidePostResponseDto, DataError.Remote> {
        return safeCall {
            httpClient.post(
                urlString = "$BASE_URL/rides/post-ride"
            ) {
                setBody(ridePostRequestData)
            }
        }
    }

    override suspend fun getAllRides(
        getAllRidesRequestData: GetAllRidesRequestDto
    ): Result<GetAllRidesResponseDto, DataError.Remote> {
        return safeCall {
            httpClient.get(
                urlString = "$BASE_URL/rideslist/get-all-rides"
            ) {
                setBody(getAllRidesRequestData)
            }
        }
    }

}