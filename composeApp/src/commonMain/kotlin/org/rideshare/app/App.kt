package org.rideshare.app

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mmk.kmpauth.google.GoogleAuthCredentials
import com.mmk.kmpauth.google.GoogleAuthProvider
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.rideshare.authentication.presentation.SignInScreenRoot
import org.rideshare.authentication.presentation.SignInViewModel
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

                //Check whether user is already logged in
                /*LaunchedEffect(Unit) {

                }*/

                LaunchedEffect(authReady) {
                    if (authReady) {
                        viewModel.authClientReady()
                    }
                }

                SignInScreenRoot(
                    viewModel = viewModel,
                    onSignInResult = { userData ->
                        println("Username: ${userData.username}")
                        userData.username?.let {
                            navController.navigate(Route.RideHomeScreen(it))
                            viewModel.resetState()
                        }
                    }
                )
            }
            composable<Route.RideHomeScreen> { entry ->
                val arguments = entry.toRoute<Route.RideHomeScreen>()
                RideHomeScreen(username = arguments.username)
            }
        }

    }
}