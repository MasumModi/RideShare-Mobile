package org.rideshare.ride.presentation.ride_post_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.rideshare.core.domain.onError
import org.rideshare.core.domain.onSuccess
import org.rideshare.ride.data.dto.RidePostRequestBodyDto
import org.rideshare.ride.domain.RideRepository

class RidePostViewModel(
    private val rideRepository: RideRepository
): ViewModel() {

    private val _state = MutableStateFlow(RidePostState())
    val state = _state.asStateFlow()

    fun onAction(action: RidePostAction) {
        when (action) {
            is RidePostAction.OnRidePostClick -> {
                viewModelScope.launch {
                    _state.update {
                        it.copy(
                            isLoading = true
                        )
                    }
                    rideRepository.ridePost(
                        //Actual Request Body
                        /*RidePostRequestBodyDto(
                            isDriver = state.value.isDriver,
                            pickupLocation = state.value.pickupLocation,
                            dropOffLocation = state.value.dropOffLocation,
                            date = state.value.date,
                            time = state.value.time,
                            bags = state.value.bags,
                            seats = state.value.seats,
                            isFlexibleTime = state.value.isFlexibleTime
                        )*/
                        RidePostRequestBodyDto(
                            isDriver = true,
                            pickupLocation = "Dummy City 1",
                            dropOffLocation = "Dummy City 2",
                            date = "2025-03-09",
                            time = "05:56 PM",
                            bags = 1,
                            seats = 2,
                            isFlexibleTime = true
                        )
                    ).onSuccess { rideData ->
                        _state.update {
                            it.copy(
                                isLoading = false
                            )
                        }
                    }.onError {
                        _state.update {
                            it.copy(
                                isLoading = false
                            )
                        }
                    }
                }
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
            is RidePostAction.OnIsRiderChanged -> {
                _state.update {
                    it.copy(
                        isDriver = action.isRider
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
}