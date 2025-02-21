package org.rideshare.ride.presentation.ride_post_screen

import org.rideshare.core.presentation.UiText

data class RidePostState(
    val isDriver: Boolean = false,
    val pickupLocation: String = "",
    val dropOffLocation: String = "",
    val date: String = "",
    val time: String = "",
    val isFlexibleTime: Boolean = false,
    val bags: String = "",
    val seats: String = "",
    val isLoading: Boolean = false,
    val errorMessage: UiText? = null
)