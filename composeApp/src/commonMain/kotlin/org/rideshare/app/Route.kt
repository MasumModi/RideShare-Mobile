package org.rideshare.app

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object SignInScreen: Route

    @Serializable
    data object RideHomeScreen: Route
}