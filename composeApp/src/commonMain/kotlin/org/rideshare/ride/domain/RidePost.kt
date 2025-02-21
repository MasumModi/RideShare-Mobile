package org.rideshare.ride.domain

data class RidePost(
    val isDriver: Boolean,
    val pickupLocation: String,
    val dropOffLocation: String,
    val date: String,
    val time: String,
    val isFlexibleTime: Boolean,
    val bags: String,
    val seats: String
)