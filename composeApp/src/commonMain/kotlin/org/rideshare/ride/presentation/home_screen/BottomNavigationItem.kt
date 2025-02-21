package org.rideshare.ride.presentation.home_screen

import androidx.compose.ui.graphics.painter.Painter
import org.rideshare.app.navigation.Route

data class BottomNavigationItem(
    val title: String,
    val route: Route,
    val selectedIcon: Painter,
    val unselectedIcon: Painter,
    val hasNews: Boolean,
    val badgeCount: Int? = null
)
