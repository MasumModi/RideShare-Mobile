package org.rideshare.app

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object SignInScreen: Route

    @Serializable
    data class RideHomeScreen(val username: String): Route
}