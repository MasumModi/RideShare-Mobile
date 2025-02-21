package org.rideshare.ride.presentation.home_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.resources.painterResource
import org.rideshare.app.navigation.BottomNavGraph
import org.rideshare.app.navigation.Route
import org.rideshare.core.presentation.ui.theme.Black20
import org.rideshare.core.presentation.ui.theme.Elevation
import org.rideshare.core.presentation.ui.theme.Sizing
import org.rideshare.core.presentation.ui.theme.TextBlack
import org.rideshare.core.presentation.ui.theme.White
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.chats
import rideshare.composeapp.generated.resources.chats_selected
import rideshare.composeapp.generated.resources.home
import rideshare.composeapp.generated.resources.home_selected
import rideshare.composeapp.generated.resources.my_ride

@Composable
fun HomeScreenRoot(
    viewModel: HomeViewModel,
    modifier: Modifier = Modifier,
    onPostRide: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    HomeScreen(
        state = state,
        modifier = modifier,
        onAction = {
            onPostRide()
        }
    )
}

@Composable
private fun HomeScreen(
    state: HomeScreenState,
    modifier: Modifier = Modifier,
    onAction: () -> Unit
) {
    val navController = rememberNavController()

    val navigationListItems = listOf(
        BottomNavigationItem(
            title = "Home",
            route = Route.RideListingRoute,
            unselectedIcon = painterResource(Res.drawable.home),
            selectedIcon = painterResource(Res.drawable.home_selected),
            hasNews = false
        ),
        BottomNavigationItem(
            title = "My Rides",
            route = Route.MyRidesRoute,
            unselectedIcon = painterResource(Res.drawable.my_ride),
            selectedIcon = painterResource(Res.drawable.my_ride),
            hasNews = false
        ),
        BottomNavigationItem(
            title = "Chats",
            route = Route.ChatsRoute,
            unselectedIcon = painterResource(Res.drawable.chats),
            selectedIcon = painterResource(Res.drawable.chats_selected),
            hasNews = true,
        )
    )

    var selectedItemIndex by rememberSaveable { mutableStateOf(0) }

    navController.addOnDestinationChangedListener { _, destination, _ ->
        val item = navigationListItems.find {
            it.route.toString() == destination.route?.substringAfterLast(".")
        }
        if (item != null) {
            selectedItemIndex = navigationListItems.indexOf(item)
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Scaffold(
            bottomBar = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(Sizing.Size16)
                        .shadow(Elevation.Elevation16)
                        .background(Black20)
                )
                BottomNavigationBar(
                    navController = navController,
                    navigationListItems = navigationListItems,
                    selectedItemIndex = selectedItemIndex
                )
            },
            floatingActionButton = {
                if (selectedItemIndex == 0) {
                    FloatingNavigationButton {
                        onAction()
                    }
                }
            }
        ) {
            BottomNavGraph(
                navController = navController,
                state = state,
            )
        }
    }
}

@Composable
fun FloatingNavigationButton(
    onClick: () -> Unit
) {
    FloatingActionButton(
        onClick = { onClick() },
        shape = CircleShape,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
    ) {
        Icon(
            Icons.Filled.Add,
            "Add a ride"
        )
    }
}

@Composable
private fun BottomNavigationBar(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    navigationListItems: List<BottomNavigationItem>,
    selectedItemIndex : Int,
) {
    NavigationBar(
        modifier = modifier,
        containerColor = White
    ) {
        navigationListItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItemIndex == index,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                },
                label = {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.bodyMedium
                            .copy(fontWeight = FontWeight.SemiBold)
                    )
                },
                icon = {
                    BadgedBox(
                        badge = {
                            if (item.badgeCount != null) {
                                Badge {
                                    Text(text = item.badgeCount.toString())
                                }
                            } else if (item.hasNews) {
                                Badge()
                            }
                        }
                    ) {
                        Icon(
                            painter = if (index == selectedItemIndex) {
                                item.selectedIcon
                            } else {
                                item.unselectedIcon
                            },
                            contentDescription = "",
                            modifier = Modifier.size(Sizing.Size24)
                        )
                    }
                },
                colors = NavigationBarItemColors(
                    selectedIconColor = TextBlack,
                    selectedTextColor = TextBlack,
                    unselectedIconColor = TextBlack.copy(alpha = 0.4f),
                    unselectedTextColor = TextBlack.copy(alpha = 0.4f),
                    disabledIconColor = TextBlack.copy(alpha = 0.4f),
                    disabledTextColor = TextBlack.copy(alpha = 0.4f),
                    selectedIndicatorColor = Color.Transparent
                )
            )
        }
    }
}