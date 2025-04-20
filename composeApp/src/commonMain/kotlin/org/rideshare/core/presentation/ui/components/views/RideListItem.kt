package org.rideshare.core.presentation.ui.components.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.painterResource
import org.rideshare.core.presentation.ui.theme.Black20
import org.rideshare.core.presentation.ui.theme.Elevation
import org.rideshare.core.presentation.ui.theme.IconColor
import org.rideshare.core.presentation.ui.theme.NegativeSubtle
import org.rideshare.core.presentation.ui.theme.Radius
import org.rideshare.core.presentation.ui.theme.Sizing
import org.rideshare.core.presentation.ui.theme.Spacing
import org.rideshare.core.presentation.ui.theme.TextBlack
import org.rideshare.ride.domain.RideData
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.calendar
import rideshare.composeapp.generated.resources.location
import rideshare.composeapp.generated.resources.location_arrow
import rideshare.composeapp.generated.resources.luggage
import rideshare.composeapp.generated.resources.person
import rideshare.composeapp.generated.resources.seat

@Composable
fun RideListItem(
    rideData: RideData,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = Spacing.Spacing24,
                vertical = Spacing.Spacing8
            )
            .shadow(
                elevation = Elevation.Elevation8,
                shape = RoundedCornerShape(Radius.Radius16),
                ambientColor = Black20,
                spotColor = Black20
            )
            .background(
                MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(Radius.Radius16)
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(Spacing.Spacing16)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(Res.drawable.calendar),
                    contentDescription = "Date Icon",
                    tint = IconColor,
                    modifier = Modifier.size(Sizing.Size16)
                )
                Text(
                    text = rideData.date + " @ " + rideData.time,
                    modifier = Modifier
                        .padding(start = Spacing.Spacing8)
                        .fillMaxWidth()
                        .weight(1f),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    ),
                    color = TextBlack
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = Spacing.Spacing12)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.location),
                    contentDescription = "Location Icon",
                    tint = IconColor,
                    modifier = Modifier.size(Sizing.Size16)
                )
                Text(
                    text = rideData.pickupLocation,
                    modifier = Modifier.padding(start = Spacing.Spacing8),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextBlack
                )
                Image(
                    painter = painterResource(Res.drawable.location_arrow),
                    contentDescription = "Location Arrow",
                    modifier = Modifier
                        .padding(start = Spacing.Spacing8)
                        .height(Sizing.Size12)
                )
                Text(
                    text = rideData.dropOffLocation,
                    modifier = Modifier
                        .padding(start = Spacing.Spacing8)
                        .fillMaxWidth()
                        .weight(1f),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextBlack
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.person),
                        contentDescription = "Person Icon",
                        tint = IconColor,
                        modifier = Modifier.size(Sizing.Size16)
                    )
                    Text(
                        text = "Masum Modi",
                        modifier = Modifier.padding(horizontal = Spacing.Spacing8),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextBlack
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.luggage),
                        contentDescription = "Person Icon",
                        tint = IconColor,
                        modifier = Modifier.size(Sizing.Size16)
                    )
                    Text(
                        text = rideData.bags.toString(),
                        modifier = Modifier
                            .padding(horizontal = Spacing.Spacing6),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = TextBlack
                    )
                    Box(
                        modifier = Modifier
                            .size(Sizing.Size6)
                            .clip(CircleShape)
                            .background(NegativeSubtle)
                    )
                    Icon(
                        painter = painterResource(Res.drawable.seat),
                        contentDescription = "Person Icon",
                        tint = IconColor,
                        modifier = Modifier
                            .padding(start = Spacing.Spacing6)
                            .size(Sizing.Size16)
                    )
                    Text(
                        text = rideData.seats.toString(),
                        modifier = Modifier.padding(start = Spacing.Spacing6),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = TextBlack
                    )
                }
            }
        }
        Box(
            modifier = Modifier
                .size(height = Sizing.Size40, width = Sizing.Size3)
                .clip(RoundedCornerShape(Radius.Radius4))
                .background(NegativeSubtle)
        )
    }
}