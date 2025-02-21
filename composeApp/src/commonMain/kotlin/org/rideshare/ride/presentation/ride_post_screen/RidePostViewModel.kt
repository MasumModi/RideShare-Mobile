package org.rideshare.ride.presentation.ride_post_screen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RidePostViewModel: ViewModel() {

    private val _state = MutableStateFlow(RidePostState())
    val state = _state.asStateFlow()

    fun onAction(action: RidePostAction) {
        when (action) {
            is RidePostAction.OnRidePostClick -> {
                _state.update {
                    it.copy(
                        isLoading = true
                    )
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