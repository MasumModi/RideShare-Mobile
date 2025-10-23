package org.rideshare.ride.presentation.ride_post_screen

sealed interface RidePostAction {
    data class OnIsDriverChanged(val isDriver: Boolean): RidePostAction
    data class OnPickupLocationChanged(val pickupLocation: String): RidePostAction
    data class OnDropOffLocationChanged(val dropOffLocation: String): RidePostAction
    data class OnDateChanged(val date: String): RidePostAction
    data class OnTimeChanged(val time: String): RidePostAction
    data class OnIsFlexibleTimeChanged(val isFlexibleTime: Boolean): RidePostAction
    data class OnBagsChanged(val bags: String): RidePostAction
    data class OnSeatsChanged(val seatsNeeded: String): RidePostAction

    data object OnRidePostClick: RidePostAction
    data object OnBackClick: RidePostAction
    
    // Date/Time picker actions
    data object OnDateFieldClick: RidePostAction
    data object OnTimeFieldClick: RidePostAction
    data object OnDatePickerDismiss: RidePostAction
    data object OnTimePickerDismiss: RidePostAction
}