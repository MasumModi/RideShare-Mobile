package org.rideshare.ride.presentation.ride_post_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.rideshare.authentication.domain.UserRepository
import org.rideshare.core.domain.onError
import org.rideshare.core.domain.onSuccess
import org.rideshare.core.presentation.toUiText
import org.rideshare.ride.data.dto.RidePostRequestDto
import org.rideshare.ride.domain.RideRepository

class RidePostViewModel(
    private val rideRepository: RideRepository,
    private val userRepository: UserRepository
): ViewModel() {

    private val _state = MutableStateFlow(RidePostState())
    val state = _state.asStateFlow()

    fun onAction(action: RidePostAction) {
        when (action) {
            is RidePostAction.OnRidePostClick -> {
                postRide()
            }
            is RidePostAction.OnBagsChanged -> {
                _state.update {
                    it.copy(
                        bags = action.bags
                    )
                }
            }
            is RidePostAction.OnDateChanged -> {
                _state.update {
                    it.copy(
                        date = action.date
                    )
                }
            }
            is RidePostAction.OnDropOffLocationChanged -> {
                _state.update {
                    it.copy(
                        dropOffLocation = action.dropOffLocation
                    )
                }
            }
            is RidePostAction.OnIsFlexibleTimeChanged -> {
                _state.update {
                    it.copy(
                        isFlexibleTime = action.isFlexibleTime
                    )
                }
            }
            is RidePostAction.OnIsDriverChanged -> {
                _state.update {
                    it.copy(
                        isDriver = action.isDriver
                    )
                }
            }
            is RidePostAction.OnPickupLocationChanged -> {
                _state.update {
                    it.copy(
                        pickupLocation = action.pickupLocation
                    )
                }
            }
            is RidePostAction.OnSeatsChanged -> {
                _state.update {
                    it.copy(
                        seats = action.seatsNeeded
                    )
                }
            }
            is RidePostAction.OnTimeChanged -> {
                _state.update {
                    it.copy(
                        time = action.time
                    )
                }
            }

            is RidePostAction.OnBackClick -> {

            }
        }
    }

    private fun postRide() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            // Get current user ID
            val user = userRepository.getOfflineUser()
            val userId = user?.apiUserId ?: "anonymous_user"

            val currentState = _state.value
            
            rideRepository.ridePost(
                RidePostRequestDto(
                    userId = userId,
                    isDriver = currentState.isDriver,
                    pickupLocation = currentState.pickupLocation.ifBlank { "Default Pickup" },
                    dropOffLocation = currentState.dropOffLocation.ifBlank { "Default Destination" },
                    date = currentState.date.ifBlank { "2024-10-23" },
                    time = currentState.time.ifBlank { "12:00 PM" },
                    bags = currentState.bags.toIntOrNull() ?: 1,
                    seats = currentState.seats.toIntOrNull() ?: 1,
                    isFlexibleTime = currentState.isFlexibleTime
                )
            ).onSuccess { rideData ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null
                    )
                }
                println("Ride posted successfully: ${rideData.postId}")
            }.onError { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = error.toUiText()
                    )
                }
                println("Error posting ride: $error")
            }
        }
    }
}