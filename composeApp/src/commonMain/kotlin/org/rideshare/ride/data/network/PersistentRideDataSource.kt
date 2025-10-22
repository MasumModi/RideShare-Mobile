package org.rideshare.ride.data.network

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.ride.data.dto.GetAllRidesRequestDto
import org.rideshare.ride.data.dto.GetAllRidesResponseDto
import org.rideshare.ride.data.dto.PaginationDto
import org.rideshare.ride.data.dto.RideDataDto
import org.rideshare.ride.data.dto.RidePostRequestDto
import org.rideshare.ride.data.dto.RidePostResponseDto

class PersistentRideDataSource : RemoteRideDataSource {

    companion object {
        // This simulates a persistent database that survives app restarts
        private val _ridesFlow = MutableStateFlow<List<RideDataDto>>(getInitialRides())
        val ridesFlow: StateFlow<List<RideDataDto>> = _ridesFlow.asStateFlow()
        
        private var nextId = 100 // Start with ID 100 for new rides
        
        private fun getInitialRides(): List<RideDataDto> {
            return listOf(
                RideDataDto(
                    postId = "1",
                    userId = "user1",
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
                    userId = "user2",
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
                    userId = "user3",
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
                    postId = "4",
                    userId = "user4",
                    isDriver = false,
                    date = "2024-10-23",
                    time = "05:00 PM",
                    pickupLocation = "Shopping Center",
                    dropOffLocation = "Residential Area",
                    bags = 0,
                    seats = 1,
                    isFlexibleTime = true
                )
            )
        }
    }

    override suspend fun postRide(
        ridePostRequestData: RidePostRequestDto
    ): Result<RidePostResponseDto, DataError.Remote> {
        // Simulate network delay
        delay(800)
        
        try {
            val newRide = RideDataDto(
                postId = (nextId++).toString(),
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
            
            // Add to persistent storage
            val currentRides = _ridesFlow.value.toMutableList()
            currentRides.add(newRide)
            _ridesFlow.value = currentRides
            
            println("✅ Ride posted successfully: ${newRide.postId} - ${newRide.pickupLocation} to ${newRide.dropOffLocation}")
            
            return Result.Success(
                RidePostResponseDto(
                    data = newRide,
                    message = "Ride posted successfully to persistent storage"
                )
            )
        } catch (e: Exception) {
            println("❌ Error posting ride: ${e.message}")
            return Result.Error(DataError.Remote.UNKNOWN)
        }
    }

    override suspend fun getAllRides(
        getAllRidesRequestData: GetAllRidesRequestDto
    ): Result<GetAllRidesResponseDto, DataError.Remote> {
        // Simulate network delay
        delay(500)
        
        try {
            val allRides = _ridesFlow.value
            
            val filteredRides = if (getAllRidesRequestData.city.isBlank()) {
                allRides
            } else {
                allRides.filter { ride ->
                    ride.pickupLocation.contains(getAllRidesRequestData.city, ignoreCase = true) ||
                    ride.dropOffLocation.contains(getAllRidesRequestData.city, ignoreCase = true)
                }
            }
            
            println("🔄 Pull-to-refresh: Retrieved ${filteredRides.size} rides from persistent storage")
            println("📊 Total rides in storage: ${allRides.size} (${allRides.count { it.isDriver }} drivers, ${allRides.count { !it.isDriver }} passengers)")
            
            return Result.Success(
                GetAllRidesResponseDto(
                    data = filteredRides,
                    message = "Rides retrieved from persistent storage",
                    pagination = PaginationDto(
                        totalRides = filteredRides.size,
                        totalPages = 1,
                        currentPage = 1,
                        limit = filteredRides.size
                    )
                )
            )
        } catch (e: Exception) {
            println("❌ Error retrieving rides: ${e.message}")
            return Result.Error(DataError.Remote.UNKNOWN)
        }
    }
    
    // Method to get current rides count for debugging
    fun getCurrentRidesCount(): Int = _ridesFlow.value.size
}