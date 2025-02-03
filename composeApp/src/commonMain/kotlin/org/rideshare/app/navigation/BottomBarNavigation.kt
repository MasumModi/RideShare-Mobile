package org.rideshare.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.rideshare.chat.presentation.chats_screen.ChatsScreen
import org.rideshare.ride.presentation.home_screen.BottomNavigationItem
import org.rideshare.ride.presentation.home_screen.HomeScreenState
import org.rideshare.ride.presentation.my_rides_screen.MyRidesScreen
import org.rideshare.ride.presentation.rides_listing_screen.RidesHomeScreen

@Composable
fun BottomNavGraph(
    state: HomeScreenState,
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Route.RideListingRoute,
    ) {
        composable<Route.RideListingRoute> {
            RidesHomeScreen(
                state = state
            ) {

            }
        }
        composable<Route.MyRidesRoute> {
            MyRidesScreen(BottomNavigationItem.MyRides.title)
        }
        composable<Route.ChatsRoute> {
            ChatsScreen(BottomNavigationItem.Chat.title)
        }
    }
}