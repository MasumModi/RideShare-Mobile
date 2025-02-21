package org.rideshare.ride.presentation.rides_listing_screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import org.rideshare.authentication.domain.UserData
import org.rideshare.core.presentation.ui.components.appbar.RideHomeAppBar
import org.rideshare.core.presentation.ui.components.appbar.TabLayout
import org.rideshare.core.presentation.ui.components.views.WelcomeBanner
import org.rideshare.core.presentation.ui.theme.PrimaryBlue
import org.rideshare.core.presentation.ui.theme.Radius
import org.rideshare.core.presentation.ui.theme.Spacing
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

        RideHomeAppBar(
            query = searchQuery,
            onQueryChanged = { searchQuery = it },
            onImeSearch = {
                keyboardController?.hide()
            },
            onFilterClicked = { },
            modifier = Modifier.padding(top = Spacing.Spacing4)
        )

        Surface(
            modifier = Modifier.weight(1f)
                .padding(top = Spacing.Spacing24)
                .fillMaxSize(),
            color = PrimaryBlue.copy(alpha = 0.05f),
            shape = RoundedCornerShape(
                topStart = Radius.Radius48,
                topEnd = Radius.Radius48
            )
        ) {
            Column {
                TabLayout(
                    selectedTabIndex = selectedTabIndex,
                    onTabSelected = { selectedTabIndex = it }
                )
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { pageIndex ->
                    when (pageIndex) {
                        0 -> RidesListingScreen()
                        1 -> RidesListingScreen()
                    }
                }
            }
        }
    }
    /*
    state.userData?.let { user ->

    }*/
}