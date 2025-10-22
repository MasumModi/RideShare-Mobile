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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import org.rideshare.authentication.domain.UserData
import org.rideshare.core.presentation.ui.components.appbar.RideHomeAppBar
import org.rideshare.core.presentation.ui.components.appbar.TabLayout
import org.rideshare.core.presentation.ui.components.views.WelcomeBanner
import org.rideshare.core.presentation.ui.theme.PrimaryBlue
import org.rideshare.core.presentation.ui.theme.Radius
import org.rideshare.core.presentation.ui.theme.Spacing

@Composable
fun RidesHomeScreenRoot(
    viewModel: RideListViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    RidesHomeScreen(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}

@Composable
fun RidesHomeScreen(
    state: RideListState,
    modifier: Modifier = Modifier,
    onAction: (RideListAction) -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val pagerState = rememberPagerState { 2 }

    LaunchedEffect(state.selectedTabIndex) {
        pagerState.animateScrollToPage(state.selectedTabIndex)
    }

    LaunchedEffect(pagerState.currentPage) {
        onAction(RideListAction.OnTabSelected(pagerState.currentPage))
    }

    // Refresh data when screen becomes visible
    LaunchedEffect(Unit) {
        onAction(RideListAction.OnRefresh)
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
            query = state.searchQuery,
            onQueryChanged = {
                onAction(RideListAction.OnSearchQueryChange(it))
            },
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
                    selectedTabIndex = state.selectedTabIndex,
                    onTabSelected = {
                        onAction(RideListAction.OnTabSelected(it))
                    }
                )
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { pageIndex ->
                    when (pageIndex) {
                        0 -> RidesListingScreen(
                            ridesList = state.driverRides,
                            isLoading = state.isLoading,
                            onRefresh = { onAction(RideListAction.OnRefresh) }
                        )
                        1 -> RidesListingScreen(
                            ridesList = state.passengerRides,
                            isLoading = state.isLoading,
                            onRefresh = { onAction(RideListAction.OnRefresh) }
                        )
                    }
                }
            }
        }
    }
    /*
    state.userData?.let { user ->

    }*/
}