package org.rideshare.ride.presentation.rides_listing_screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.rideshare.core.presentation.ui.components.views.RideListItem
import org.rideshare.core.presentation.ui.theme.Spacing
import org.rideshare.ride.domain.RideData

@Composable
fun RidesListingScreen(
    ridesList: List<RideData>,
    scrollState: LazyListState = rememberLazyListState()
) {
    LazyColumn (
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