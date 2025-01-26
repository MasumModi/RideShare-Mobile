package org.rideshare.ride.presentation

import org.rideshare.authentication.domain.UserData

data class HomeState(
    val userData: UserData? = null
)