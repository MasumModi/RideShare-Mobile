package org.rideshare.app.navigation

import kotlinx.serialization.Serializable

sealed interface Route {

    @Serializable
    data object AuthGraph: Route

    @Serializable
    data object SignInRoute: Route

    @Serializable
    data object OnBoardingGraph: Route

    @Serializable
    data object OnBoardingRoute: Route

    @Serializable
    data object HomeGraph: Route

    @Serializable
    data object HomeRoute: Route

    @Serializable
    data object RideListingRoute: Route

    @Serializable
    data object MyRidesRoute: Route

    @Serializable
    data object ChatsRoute: Route

    @Serializable
    data object PostRideRoute: Route

}