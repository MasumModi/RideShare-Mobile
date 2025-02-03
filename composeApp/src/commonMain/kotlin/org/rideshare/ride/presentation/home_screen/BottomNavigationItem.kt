package org.rideshare.ride.presentation.home_screen

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector
import org.rideshare.app.navigation.Route

sealed class BottomNavigationItem(
    val title: String,
    val route: Route,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val hasNews: Boolean,
    val badgeCount: Int? = null
) {
    data object Home : BottomNavigationItem(
        title = "Home",
        route = Route.RideListingRoute,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        hasNews = false
    )
    data object MyRides : BottomNavigationItem(
        title = "My Rides",
        route = Route.MyRidesRoute,
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
        hasNews = true
    )
    data object Chat : BottomNavigationItem(
        title = "Chat",
        route = Route.ChatsRoute,
        selectedIcon = Icons.Filled.Email,
        unselectedIcon = Icons.Outlined.Email,
        badgeCount = 13,
        hasNews = false,
    )
}
