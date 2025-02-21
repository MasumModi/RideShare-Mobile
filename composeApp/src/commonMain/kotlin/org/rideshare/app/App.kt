package org.rideshare.app

import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.rideshare.app.navigation.AppNavigation
import org.rideshare.core.presentation.ui.theme.RideShareTheme

@Composable
@Preview
fun App() {
    RideShareTheme {
        AppNavigation()
    }
}
