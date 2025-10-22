package org.rideshare.ride.data.network

import kotlinx.coroutines.delay
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.ride.data.dto.GetAllRidesRequestDto
import org.rideshare.ride.data.dto.GetAllRidesResponseDto
import org.rideshare.ride.data.dto.PaginationDto
import org.rideshare.ride.data.dto.RideDataDto
import org.rideshare.ride.data.dto.RidePostRequestDto
import org.rideshare.ride.data.dto.RidePostResponseDto

class LocalRideDataSource : RemoteRideDataSource {

    private val mockRides = mutableListOf(
        RideDataDto(
            postId = "1",
            userId = "driver1",
            isDriver = true,
            date = "2024-10-23",
            time = "09:00 AM",
            pickupLocation = "Downtown",
            dropOffLocation = "Airport",
            bags = 2,
            seats = 3,
            isFlexibleTime = false
        ),
        RideDataDto(
            postId = "2",
            userId = "driver2",
            isDriver = true,
            date = "2024-10-23",
            time = "02:00 PM",
            pickupLocation = "University",
            dropOffLocation = "Mall",
            bags = 1,
            seats = 2,
            isFlexibleTime = true
        ),
        RideDataDto(
            postId = "3",
            userId = "driver3",
            isDriver = true,
            date = "2024-10-24",
            time = "07:30 AM",
            pickupLocation = "Suburbs",
            dropOffLocation = "City Center",
            bags = 1,
            seats = 4,
            isFlexibleTime = false
        ),
        RideDataDto(
            postId = "4",
            userId = "passenger1",
            isDriver = false,
            date = "2024-10-23",
            time = "10:30 AM",
            pickupLocation = "Central Station",
            dropOffLocation = "Business District",
            bags = 1,
            seats = 1,
            isFlexibleTime = false
        ),
        RideDataDto(
            postId = "5",
            userId = "passenger2",
            isDriver = false,
            date = "2024-10-23",
            time = "05:00 PM",
            pickupLocation = "Shopping Center",
            dropOffLocation = "Residential Area",
            bags = 0,
            seats = 1,
            isFlexibleTime = true
        ),
        RideDataDto(
            postId = "6",
            userId = "passenger3",
            isDriver = false,
            date = "2024-10-24",
            time = "06:00 PM",
            pickupLocation = "Office Complex",
            dropOffLocation = "Train Station",
            bags = 2,
            seats = 1,
            isFlexibleTime = true
        ),
        RideDataDto(
            postId = "7",
            userId = "driver4",
            isDriver = true,
            date = "2024-10-25",
            time = "08:00 AM",
            pickupLocation = "North Side",
            dropOffLocation = "South Side",
            bags = 3,
            seats = 2,
            isFlexibleTime = false
        ),
        RideDataDto(
            postId = "8",
            userId = "passenger4",
            isDriver = false,
            date = "2024-10-25",
            time = "03:30 PM",
            pickupLocation = "Beach Area",
            dropOffLocation = "Mountain View",
            bags = 1,
            seats = 2,
            isFlexibleTime = true
        )
    )

    override suspend fun postRide(
        ridePostRequestData: RidePostRequestDto
    ): Result<RidePostResponseDto, DataError.Remote> {
        // Simulate network delay
        delay(500)
        
        val newRide = RideDataDto(
            postId = (mockRides.size + 1).toString(),
            userId = ridePostRequestData.userId,
            isDriver = ridePostRequestData.isDriver,
            date = ridePostRequestData.date,
            time = ridePostRequestData.time,
            pickupLocation = ridePostRequestData.pickupLocation,
            dropOffLocation = ridePostRequestData.dropOffLocation,
            bags = ridePostRequestData.bags,
            seats = ridePostRequestData.seats,
            isFlexibleTime = ridePostRequestData.isFlexibleTime
        )
        
        mockRides.add(newRide)
        
        return Result.Success(
            RidePostResponseDto(
                data = newRide,
                message = "Ride posted successfully"
            )
        )
    }

    override suspend fun getAllRides(
        getAllRidesRequestData: GetAllRidesRequestDto
    ): Result<GetAllRidesResponseDto, DataError.Remote> {
        // Simulate network delay
        delay(300)
        
        val filteredRides = if (getAllRidesRequestData.city.isBlank()) {
            mockRides
        } else {
            mockRides.filter { ride ->
                ride.pickupLocation.contains(getAllRidesRequestData.city, ignoreCase = true) ||
                ride.dropOffLocation.contains(getAllRidesRequestData.city, ignoreCase = true)
            }
        }
        
        return Result.Success(
            GetAllRidesResponseDto(
                data = filteredRides,
                message = "Rides retrieved successfully",
                pagination = PaginationDto(
                    totalRides = filteredRides.size,
                    totalPages = 1,
                    currentPage = 1,
                    limit = filteredRides.size
                )
            )
        )
    }
}