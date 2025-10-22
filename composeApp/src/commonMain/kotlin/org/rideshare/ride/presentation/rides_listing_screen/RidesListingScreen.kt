package org.rideshare.ride.presentation.rides_listing_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import org.rideshare.core.presentation.ui.components.views.RideListItem
import org.rideshare.core.presentation.ui.theme.Spacing
import org.rideshare.ride.domain.RideData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RidesListingScreen(
    ridesList: List<RideData>,
    isLoading: Boolean = false,
    onRefresh: () -> Unit = {},
    scrollState: LazyListState = rememberLazyListState()
) {
    val pullToRefreshState = rememberPullToRefreshState()
    
    PullToRefreshBox(
        isRefreshing = isLoading,
        onRefresh = onRefresh,
        state = pullToRefreshState,
        modifier = Modifier.fillMaxSize()
    ) {
        if (ridesList.isEmpty() && !isLoading) {
            // Empty state
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "No rides available",
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Pull down to refresh or post a new ride",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = Spacing.Spacing8)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(top = Spacing.Spacing12)
                    .fillMaxSize(),
                state = scrollState,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(ridesList) { rideData ->
                    RideListItem(rideData)
                }
            }
        }
    }
}