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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import org.rideshare.core.presentation.ui.components.appbar.TopAppBar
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

@Composable
fun RidePostScreenRoot(
    viewModel: RidePostViewModel = koinViewModel(),
    onBackClick: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    RidePostScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is RidePostAction.OnBackClick -> {
                    onBackClick()
                }
                else -> {
                    viewModel.onAction(action)
                }
            }
        }
    )
}

@Composable
fun RidePostScreen(
    state: RidePostState,
    onAction: (RidePostAction) -> Unit,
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
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = "Post Ride",
                    onBack = {
                        onAction(RidePostAction.OnBackClick)
                    }
                )
            },
            bottomBar = {
                Button(
                    modifier = Modifier
                        .padding(Spacing.Spacing24)
                        .fillMaxWidth()
                        .height(Sizing.Size48),
                    shape = RoundedCornerShape(Radius.Radius12),
                    onClick = {
                        onAction(RidePostAction.OnRidePostClick)
                    }
                ) {
                    Text("Publish as a Passenger")
                }
            }
        ) { padding ->
            RidePostContent(
                modifier = Modifier.padding(padding),
                state = state,
                onAction = onAction
            )
        }
    }
}

@Composable
private fun RidePostContent(
    modifier: Modifier = Modifier,
    state: RidePostState,
    onAction: (RidePostAction) -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(Spacing.Spacing16)
            .shadow(
                elevation = Elevation.Elevation8,
                shape = RoundedCornerShape(Radius.Radius12),
                ambientColor = Black20,
                spotColor = Black20
            )
            .background(
                MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(Radius.Radius16)
            ),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(Spacing.Spacing16)
            ) {
                CheckboxWithText(
                    checked = state.isDriver,
                    onCheckedChange = {
                        onAction(RidePostAction.OnIsDriverChanged(it))
                    },
                    text = "I am a Driver"
                )

                Spacer(modifier = Modifier.height(Sizing.Size4))

                InputField(
                    value = state.pickupLocation,
                    onValueChange = {
                        onAction(RidePostAction.OnPickupLocationChanged(it))
                    },
                    label = "Pickup*",
                    icon = painterResource(Res.drawable.location)
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputField(
                    value = state.dropOffLocation,
                    onValueChange = {
                        onAction(RidePostAction.OnDropOffLocationChanged(it))
                    },
                    label = "Drop off*",
                    icon = painterResource(Res.drawable.location)
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputField(
                    value = state.date,
                    onValueChange = {
                        onAction(RidePostAction.OnDateChanged(it))
                    },
                    label = "Date*",
                    icon = painterResource(Res.drawable.calendar)
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputField(
                    value = state.time,
                    onValueChange = {
                        onAction(RidePostAction.OnTimeChanged(it))
                    },
                    label = "Time*"
                )

                Spacer(modifier = Modifier.height(Sizing.Size4))

                CheckboxWithText(
                    checked = state.isFlexibleTime,
                    onCheckedChange = {
                        onAction(RidePostAction.OnIsFlexibleTimeChanged(it))
                    },
                    text = "Flexible Time"
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputField(
                    value = state.bags,
                    onValueChange = {
                        onAction(RidePostAction.OnBagsChanged(it))
                    },
                    label = "Bags*"
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputField(
                    value = state.seats,
                    onValueChange = {
                        onAction(RidePostAction.OnSeatsChanged(it))
                    },
                    label = "Seats Needed*",
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done
                    )
                )
            }
        }
    }
}
