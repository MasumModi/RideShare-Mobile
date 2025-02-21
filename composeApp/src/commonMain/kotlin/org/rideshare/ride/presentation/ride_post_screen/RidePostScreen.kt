package org.rideshare.ride.presentation.ride_post_screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import org.jetbrains.compose.resources.painterResource
import org.rideshare.core.presentation.ui.components.input.InputField
import org.rideshare.core.presentation.ui.components.selector.CheckboxWithText
import org.rideshare.core.presentation.ui.theme.Black20
import org.rideshare.core.presentation.ui.theme.Elevation
import org.rideshare.core.presentation.ui.theme.Radius
import org.rideshare.core.presentation.ui.theme.Sizing
import org.rideshare.core.presentation.ui.theme.Spacing
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.calendar
import rideshare.composeapp.generated.resources.location

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RidePostScreen(
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.background)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth()) {
            drawCircle(
                color = colorScheme.primary.copy(alpha = 0.2f),
                radius = size.width,
                center = Offset(size.width / 1.5f, -300f) // Position the circle
            )
        }
        Scaffold (
            topBar = {
                CenterAlignedTopAppBar(
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = MaterialTheme.colorScheme.onBackground,
                    ),
                    title = {
                        Text(
                            "Post Ride",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = {

                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Localized description"
                            )
                        }
                    }
                )
            },
            containerColor = Color.Transparent,
            bottomBar = {
                Button(
                    modifier = Modifier
                        .padding(Spacing.Spacing24)
                        .fillMaxWidth()
                        .height(Sizing.Size48),
                    shape = RoundedCornerShape(Radius.Radius12),
                    onClick = {

                    }
                ) {
                    Text("Publish as a Passenger")
                }
            }
        ) { padding ->
            RidePostContent(
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
private fun RidePostContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                vertical = Spacing.Spacing32,
                horizontal = Spacing.Spacing16
            )
            .shadow(
                elevation = Elevation.Elevation8,
                shape = RoundedCornerShape(Radius.Radius12),
                ambientColor = Black20,
                spotColor = Black20
            )
            .background(
                MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(Radius.Radius12)
            )
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(Spacing.Spacing16)
        ) {
            var isDriver by remember { mutableStateOf(false) }
            var pickup by remember { mutableStateOf("") }
            var dropOff by remember { mutableStateOf("") }
            var date by remember { mutableStateOf("") }
            var time by remember { mutableStateOf("") }
            var isFlexibleTime by remember { mutableStateOf(false) }
            var bags by remember { mutableStateOf("") }
            var seatsNeeded by remember { mutableStateOf("") }

            CheckboxWithText(
                checked = isDriver,
                onCheckedChange = { isDriver = it },
                text = "I am a Driver"
            )

            Spacer(modifier = Modifier.height(Sizing.Size4))

            InputField(
                value = pickup,
                onValueChange = { pickup = it },
                label = "Pickup*",
                icon = painterResource(Res.drawable.location)
            )

            Spacer(modifier = Modifier.height(Sizing.Size12))

            InputField(
                value = dropOff,
                onValueChange = { dropOff = it },
                label = "Drop off*",
                icon = painterResource(Res.drawable.location)
            )

            Spacer(modifier = Modifier.height(Sizing.Size12))

            InputField(
                value = date,
                onValueChange = { date = it },
                label = "Date*",
                icon = painterResource(Res.drawable.calendar)
            )

            Spacer(modifier = Modifier.height(Sizing.Size12))

            InputField(
                value = time,
                onValueChange = { time = it },
                label = "Time*"
            )

            Spacer(modifier = Modifier.height(Sizing.Size4))

            CheckboxWithText(
                checked = isFlexibleTime,
                onCheckedChange = { isFlexibleTime = it },
                text = "Flexible Time"
            )

            Spacer(modifier = Modifier.height(Sizing.Size12))

            InputField(
                value = bags,
                onValueChange = { bags = it },
                label = "Bags*"
            )

            Spacer(modifier = Modifier.height(Sizing.Size12))

            InputField(
                value = seatsNeeded,
                onValueChange = { seatsNeeded = it },
                label = "Seats Needed*",
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                )
            )
        }
    }
}
