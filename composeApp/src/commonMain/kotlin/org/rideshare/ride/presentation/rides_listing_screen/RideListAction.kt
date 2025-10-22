package org.rideshare.ride.presentation.rides_listing_screen

import org.rideshare.ride.domain.RideData

sealed interface RideListAction {
    data class OnSearchQueryChange(val query: String): RideListAction
    data class OnRideSelected(val ride: RideData): RideListAction
    data class OnTabSelected(val index: Int): RideListAction
    data object OnRefresh: RideListAction
}