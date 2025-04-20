package org.rideshare.ride.domain

data class RideData(
    val postId: String,
    val userId: String,
    val isDriver: Boolean,
    val date: String,
    val time: String,
    val pickupLocation: String,
    val dropOffLocation: String,
    val bags: Int,
    val seats: Int,
    val isFlexibleTime: Boolean,
)