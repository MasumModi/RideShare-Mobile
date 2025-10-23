package org.rideshare.ride.presentation.ride_post_screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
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

    // Navigate back to home screen when ride is posted successfully
    LaunchedEffect(state.isRidePostedSuccessfully) {
        if (state.isRidePostedSuccessfully) {
            viewModel.resetNavigationState()
            onBackClick()
        }
    }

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
private fun InputFieldWithError(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    errorMessage: String? = null,
    icon: Painter? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
    readOnly: Boolean = false,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        InputField(
            value = value,
            onValueChange = onValueChange,
            label = label,
            isError = errorMessage != null,
            icon = icon,
            keyboardOptions = keyboardOptions,
            readOnly = readOnly,
            onClick = onClick,
            modifier = Modifier.fillMaxWidth()
        )
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = Spacing.Spacing4, top = Spacing.Spacing4)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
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

                InputFieldWithError(
                    value = state.pickupLocation,
                    onValueChange = {
                        onAction(RidePostAction.OnPickupLocationChanged(it))
                    },
                    label = "Pickup*",
                    errorMessage = state.pickupLocationError,
                    icon = painterResource(Res.drawable.location)
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputFieldWithError(
                    value = state.dropOffLocation,
                    onValueChange = {
                        onAction(RidePostAction.OnDropOffLocationChanged(it))
                    },
                    label = "Drop off*",
                    errorMessage = state.dropOffLocationError,
                    icon = painterResource(Res.drawable.location)
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputFieldWithError(
                    value = state.date,
                    onValueChange = { },
                    label = "Date*",
                    errorMessage = state.dateError,
                    icon = painterResource(Res.drawable.calendar),
                    readOnly = true,
                    onClick = {
                        onAction(RidePostAction.OnDateFieldClick)
                    }
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputFieldWithError(
                    value = state.time,
                    onValueChange = { },
                    label = "Time*",
                    errorMessage = state.timeError,
                    readOnly = true,
                    onClick = {
                        onAction(RidePostAction.OnTimeFieldClick)
                    }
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

                InputFieldWithError(
                    value = state.bags,
                    onValueChange = {
                        onAction(RidePostAction.OnBagsChanged(it))
                    },
                    label = "Bags*",
                    errorMessage = state.bagsError,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Next
                    )
                )

                Spacer(modifier = Modifier.height(Sizing.Size12))

                InputFieldWithError(
                    value = state.seats,
                    onValueChange = {
                        onAction(RidePostAction.OnSeatsChanged(it))
                    },
                    label = "Seats Needed*",
                    errorMessage = state.seatsError,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    )
                )
            }
        }
        
        // Date Picker Dialog
        if (state.showDatePicker) {
            val datePickerState = rememberDatePickerState()
            DatePickerDialog(
                onDismissRequest = {
                    onAction(RidePostAction.OnDatePickerDismiss)
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            datePickerState.selectedDateMillis?.let { millis ->
                                // Convert millis to date string using UTC to avoid timezone issues
                                try {
                                    val instant = Instant.fromEpochMilliseconds(millis)
                                    val localDate = instant.toLocalDateTime(TimeZone.UTC).date
                                    val dateString = "${localDate.year}-${localDate.monthNumber.toString().padStart(2, '0')}-${localDate.dayOfMonth.toString().padStart(2, '0')}"
                                    onAction(RidePostAction.OnDateChanged(dateString))
                                } catch (e: Exception) {
                                    // Fallback to a simple date format
                                    val dateString = "2024-10-${(millis % 28 + 1).toString().padStart(2, '0')}"
                                    onAction(RidePostAction.OnDateChanged(dateString))
                                }
                            }
                        }
                    ) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            onAction(RidePostAction.OnDatePickerDismiss)
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }
        
        // Time Picker Dialog
        if (state.showTimePicker) {
            val timePickerState = rememberTimePickerState()
            androidx.compose.material3.AlertDialog(
                onDismissRequest = {
                    onAction(RidePostAction.OnTimePickerDismiss)
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val hour = timePickerState.hour
                            val minute = timePickerState.minute
                            val amPm = if (hour < 12) "AM" else "PM"
                            val displayHour = if (hour == 0) 12 else if (hour > 12) hour - 12 else hour
                            val timeString = String.format("%02d:%02d %s", displayHour, minute, amPm)
                            onAction(RidePostAction.OnTimeChanged(timeString))
                        }
                    ) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            onAction(RidePostAction.OnTimePickerDismiss)
                        }
                    ) {
                        Text("Cancel")
                    }
                },
                text = {
                    TimePicker(state = timePickerState)
                }
            )
        }
    }
}
