package org.rideshare.ride.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TabLayout(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    TabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = Modifier
            .padding(vertical = 12.dp)
            .fillMaxWidth(),
    ) {
        Tab(
            selected = selectedTabIndex == 0,
            onClick = {
                onTabSelected(0)
            }
        ) {
            Text(
                text = "Driver Rides",
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }
        Tab(
            selected = selectedTabIndex == 1,
            onClick = {
                onTabSelected(1)
            }
        ) {
            Text(
                text = "Passenger Rides",
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }
    }
}