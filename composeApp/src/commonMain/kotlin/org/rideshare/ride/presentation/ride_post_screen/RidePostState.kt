package org.rideshare.ride.presentation.ride_post_screen

import org.rideshare.core.presentation.UiText

data class RidePostState(
    val isDriver: Boolean = false,
    val pickupLocation: String = "",
    val dropOffLocation: String = "",
    val date: String = "",
    val time: String = "",
    val isFlexibleTime: Boolean = false,
    val bags: String = "0", // Default to 0 bags
    val seats: String = "1", // Default to 1 seat
    val isLoading: Boolean = false,
    val errorMessage: UiText? = null,
    val isRidePostedSuccessfully: Boolean = false,
    // Validation errors
    val pickupLocationError: String? = null,
    val dropOffLocationError: String? = null,
    val dateError: String? = null,
    val timeError: String? = null,
    val bagsError: String? = null,
    val seatsError: String? = null,
    // Date/Time picker states
    val showDatePicker: Boolean = false,
    val showTimePicker: Boolean = false
)