package org.rideshare.ride.presentation.rides_listing_screen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.rideshare.core.presentation.ui.components.views.RideListItem
import org.rideshare.core.presentation.ui.theme.Spacing

@Composable
fun RidesListingScreen(
    scrollState: LazyListState = rememberLazyListState(),
    modifier: Modifier = Modifier
) {
    LazyColumn (
        modifier = modifier.padding(top = Spacing.Spacing12),
        state = scrollState,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(20) {
            RideListItem()
        }
    }
}