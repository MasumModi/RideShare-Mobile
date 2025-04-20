package org.rideshare.ride.domain

data class RideData(
    val postId: String,
    val userId: String,
    val isDriver: Boolean,
    val isFlexibleTime: Boolean,
    val pickupLocation: String,
    val dropOffLocation: String,
    val date: String,
    val time: String,
    val bags: Int,
    val seats: Int
)