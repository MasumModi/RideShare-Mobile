package org.rideshare.core.presentation.ui.components.appbar

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.PrimaryIndicator
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.rideshare.core.presentation.ui.theme.HelperText
import org.rideshare.core.presentation.ui.theme.Sizing
import org.rideshare.core.presentation.ui.theme.Spacing
import org.rideshare.core.presentation.ui.theme.TextBlack

@Composable
fun TabLayout(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    TabRow(
        selectedTabIndex = selectedTabIndex,
        containerColor = Color.Transparent,
        indicator = { tabPositions ->
            PrimaryIndicator(
                modifier = Modifier
                    .tabIndicatorOffset(tabPositions[selectedTabIndex]),
                width = Sizing.Size132,
                height = Sizing.Size2, // Indicator thickness
                color = HelperText
            )
        },
        modifier = modifier.fillMaxWidth(),
    ) {
        Tab(
            selected = selectedTabIndex == 0,
            onClick = {
                onTabSelected(0)
            }
        ) {
            Text(
                text = "DRIVER",
                modifier = Modifier.padding(vertical = Spacing.Spacing16),
                color = TextBlack,
                style = MaterialTheme.typography.labelLarge
            )
        }
        Tab(
            selected = selectedTabIndex == 1,
            onClick = {
                onTabSelected(1)
            }
        ) {
            Text(
                text = "PASSENGER",
                modifier = Modifier.padding(vertical = Spacing.Spacing16),
                color = TextBlack,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}