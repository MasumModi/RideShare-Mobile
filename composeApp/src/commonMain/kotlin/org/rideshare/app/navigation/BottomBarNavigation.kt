package org.rideshare.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.koin.compose.viewmodel.koinViewModel
import org.rideshare.chat.presentation.chats_screen.ChatsScreen
import org.rideshare.ride.presentation.home_screen.HomeScreenState
import org.rideshare.ride.presentation.my_rides_screen.MyRidesScreen
import org.rideshare.ride.presentation.rides_listing_screen.RideListViewModel
import org.rideshare.ride.presentation.rides_listing_screen.RidesHomeScreenRoot

@Composable
fun BottomNavGraph(
    state: HomeScreenState,
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Route.RideListingRoute,
        modifier = modifier
    ) {
        composable<Route.RideListingRoute> {
            val viewModel = koinViewModel<RideListViewModel>()
            RidesHomeScreenRoot(viewModel = viewModel)
        }
        composable<Route.MyRidesRoute> {
            MyRidesScreen("My Rides")
        }
        composable<Route.ChatsRoute> {
            ChatsScreen("Chats")
        }
    }
}