package org.rideshare.ride.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun RideHomeScreen (
    viewModel: HomeViewModel,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    state.userData?.let { user ->
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (user.googleUsername.isNullOrBlank()) {
                Text(
                    text = "Username Not Found...",
                    style = MaterialTheme.typography.h3
                )
            } else {
                Text(
                    text = "Hello ${user.googleUsername}",
                    style = MaterialTheme.typography.h3
                )
            }
        }
    }
}