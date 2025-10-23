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
                if (validateForm()) {
                    postRide()
                }
            }
            is RidePostAction.OnBagsChanged -> {
                _state.update {
                    it.copy(
                        bags = action.bags,
                        bagsError = null
                    )
                }
            }
            is RidePostAction.OnDateChanged -> {
                _state.update {
                    it.copy(
                        date = action.date,
                        dateError = null,
                        showDatePicker = false
                    )
                }
            }
            is RidePostAction.OnDropOffLocationChanged -> {
                _state.update {
                    it.copy(
                        dropOffLocation = action.dropOffLocation,
                        dropOffLocationError = null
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
                        pickupLocation = action.pickupLocation,
                        pickupLocationError = null
                    )
                }
            }
            is RidePostAction.OnSeatsChanged -> {
                _state.update {
                    it.copy(
                        seats = action.seatsNeeded,
                        seatsError = null
                    )
                }
            }
            is RidePostAction.OnTimeChanged -> {
                _state.update {
                    it.copy(
                        time = action.time,
                        timeError = null,
                        showTimePicker = false
                    )
                }
            }

            is RidePostAction.OnBackClick -> {

            }
            
            is RidePostAction.OnDateFieldClick -> {
                _state.update {
                    it.copy(showDatePicker = true)
                }
            }
            
            is RidePostAction.OnTimeFieldClick -> {
                _state.update {
                    it.copy(showTimePicker = true)
                }
            }
            
            is RidePostAction.OnDatePickerDismiss -> {
                _state.update {
                    it.copy(showDatePicker = false)
                }
            }
            
            is RidePostAction.OnTimePickerDismiss -> {
                _state.update {
                    it.copy(showTimePicker = false)
                }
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
                    pickupLocation = currentState.pickupLocation,
                    dropOffLocation = currentState.dropOffLocation,
                    date = currentState.date,
                    time = currentState.time,
                    bags = currentState.bags.toInt(),
                    seats = currentState.seats.toInt(),
                    isFlexibleTime = currentState.isFlexibleTime
                )
            ).onSuccess { rideData ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null,
                        isRidePostedSuccessfully = true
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

    fun resetNavigationState() {
        _state.update {
            it.copy(isRidePostedSuccessfully = false)
        }
    }

    private fun validateForm(): Boolean {
        val currentState = _state.value
        var isValid = true
        
        val pickupError = if (currentState.pickupLocation.isBlank()) {
            isValid = false
            "Pickup location is required"
        } else null
        
        val dropOffError = if (currentState.dropOffLocation.isBlank()) {
            isValid = false
            "Drop-off location is required"
        } else null
        
        val dateError = if (currentState.date.isBlank()) {
            isValid = false
            "Date is required"
        } else null
        
        val timeError = if (currentState.time.isBlank()) {
            isValid = false
            "Time is required"
        } else null
        
        val bagsError = if (currentState.bags.isBlank() || currentState.bags.toIntOrNull() == null || currentState.bags.toInt() < 0) {
            isValid = false
            "Valid number of bags is required"
        } else null
        
        val seatsError = if (currentState.seats.isBlank() || currentState.seats.toIntOrNull() == null || currentState.seats.toInt() <= 0) {
            isValid = false
            "Valid number of seats is required"
        } else null
        
        _state.update {
            it.copy(
                pickupLocationError = pickupError,
                dropOffLocationError = dropOffError,
                dateError = dateError,
                timeError = timeError,
                bagsError = bagsError,
                seatsError = seatsError
            )
        }
        
        return isValid
    }
}