package org.rideshare.ride.presentation.rides_listing_screen

import org.rideshare.core.presentation.UiText
import org.rideshare.ride.domain.RideData

data class RideListState(
    val searchQuery: String = "",
    val driverRides: List<RideData> = emptyList(),
    val passengerRides: List<RideData> = emptyList(),
    val isLoading: Boolean = false,
    val selectedTabIndex: Int = 0,
    val errorMessage: UiText? = null
)
