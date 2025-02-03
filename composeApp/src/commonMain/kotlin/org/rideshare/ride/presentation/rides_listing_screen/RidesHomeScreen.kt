package org.rideshare.ride.presentation.rides_listing_screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import org.rideshare.authentication.domain.UserData
import org.rideshare.ride.presentation.components.TabLayout
import org.rideshare.ride.presentation.components.TopAppBar
import org.rideshare.ride.presentation.components.WelcomeBanner
import org.rideshare.ride.presentation.home_screen.HomeScreenState

@Composable
fun RidesHomeScreen(
    state: HomeScreenState,
    modifier: Modifier = Modifier,
    onAction: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedTabIndex by remember { mutableStateOf(0) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val pagerState = rememberPagerState { 2 }

    LaunchedEffect(selectedTabIndex) {
        pagerState.animateScrollToPage(selectedTabIndex)
    }
    LaunchedEffect(pagerState.currentPage) {
        selectedTabIndex = pagerState.currentPage
    }

    Column(
        modifier = modifier
    ) {
        WelcomeBanner(
            user = UserData(
                googleUsername = "Masum",
                googleProfilePhotoUrl = "",
                googleUserId = "",
                apiUserId = "",
                apiAccessToken = ""
            )
        )

        Spacer(modifier = Modifier.height(4.dp))

        TopAppBar(
            query = searchQuery,
            onQueryChanged = { searchQuery = it },
            onImeSearch = {
                keyboardController?.hide()
            },
            onFilterClicked = { }
        )

        Spacer(modifier = Modifier.height(4.dp))

        TabLayout(
            selectedTabIndex = selectedTabIndex,
            onTabSelected = { selectedTabIndex = it }
        )

        Spacer(modifier = Modifier.height(4.dp))

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth().weight(1f)
        ) { pageIndex ->
            when (pageIndex) {
                0 -> RidesListingScreen(
                    title = "Driver Rides"
                )
                1 -> RidesListingScreen(
                    title = "Passenger Rides"
                )
            }
        }
    }
    /*
    state.userData?.let { user ->

    }*/
}