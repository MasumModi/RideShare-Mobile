package org.rideshare.app

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mmk.kmpauth.google.GoogleAuthCredentials
import com.mmk.kmpauth.google.GoogleAuthProvider
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.rideshare.authentication.presentation.SignInScreenRoot
import org.rideshare.authentication.presentation.SignInViewModel
import org.rideshare.ride.presentation.HomeViewModel
import org.rideshare.ride.presentation.RideHomeScreen
import rideshare_mobile.composeapp.generated.resources.Res
import rideshare_mobile.composeapp.generated.resources.web_client_id

@Composable
@Preview
fun App() {

    MaterialTheme {

        var authReady by remember { mutableStateOf(false) }
        val webClientId = stringResource(Res.string.web_client_id)

        LaunchedEffect(Unit) {
            GoogleAuthProvider.create(
                credentials = GoogleAuthCredentials(
                    serverId = webClientId
                )
            )
            authReady = true
        }

        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = Route.SignInScreen
        ) {
            composable<Route.SignInScreen> {
                val viewModel = koinViewModel<SignInViewModel>()
                val state by viewModel.state.collectAsStateWithLifecycle()

                //Checks if Google Auth is ready
                LaunchedEffect(authReady) {
                    if (authReady) {
                        viewModel.authClientReady()
                    }
                }

                //Navigate to Home Screen if user is successfully signed in
                LaunchedEffect(state.userData) {
                    if (state.userData != null) {
                        navController.navigate(Route.RideHomeScreen) {
                            popUpTo(Route.SignInScreen) {
                                inclusive = true
                            }
                        }
                        viewModel.resetState()
                    }
                }

                SignInScreenRoot(
                    viewModel = viewModel
                )
            }

            composable<Route.RideHomeScreen> {
                val viewModel = koinViewModel<HomeViewModel>()

                RideHomeScreen(
                    viewModel = viewModel
                )
            }
        }
    }
}