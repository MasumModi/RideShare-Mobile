package org.rideshare.app.navigation

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.mmk.kmpauth.google.GoogleAuthCredentials
import com.mmk.kmpauth.google.GoogleAuthProvider
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.rideshare.authentication.domain.UserRepository
import org.rideshare.authentication.presentation.sign_in_screen.SignInScreenRoot
import org.rideshare.authentication.presentation.sign_in_screen.SignInViewModel
import org.rideshare.onboarding.presentation.onboarding_home_screen.OnboardingScreen
import org.rideshare.ride.presentation.home_screen.HomeScreenRoot
import org.rideshare.ride.presentation.home_screen.HomeViewModel
import org.rideshare.ride.presentation.ride_post_screen.RidePostScreenRoot
import org.rideshare.ride.presentation.ride_post_screen.RidePostViewModel
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.web_client_id

@Composable
fun AppNavigation() {

    var authReady by  remember { mutableStateOf(false) }
    var alreadyLoggedIn by remember { mutableStateOf(false) }
    val webClientId = stringResource(Res.string.web_client_id)

    val userRepository: UserRepository = koinInject()

    LaunchedEffect(Unit) {
        val user = userRepository.getOfflineUser()
        if (user != null) {
            alreadyLoggedIn = true
        } else {
            GoogleAuthProvider.create(
                credentials = GoogleAuthCredentials(
                    serverId = webClientId
                )
            )
            authReady = true
        }
    }

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        //startDestination = if (alreadyLoggedIn) Route.HomeScreen else Route.SignInScreen
        startDestination = Route.HomeGraph,
        modifier = Modifier.statusBarsPadding()
    ) {

        navigation<Route.AuthGraph>(
            startDestination = Route.SignInRoute,
        ) {
            composable<Route.SignInRoute> {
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
                        navController.navigate(Route.HomeGraph) {
                            popUpTo(Route.AuthGraph) {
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
        }

        navigation<Route.OnBoardingGraph>(
            startDestination = Route.OnBoardingRoute
        ) {
            composable<Route.OnBoardingRoute> {
                OnboardingScreen {

                }
            }
        }

        navigation<Route.HomeGraph>(
            startDestination = Route.HomeRoute
        ) {
            composable<Route.HomeRoute> {
                val viewModel = koinViewModel<HomeViewModel>()

                HomeScreenRoot(
                    viewModel = viewModel
                ) {
                    navController.navigate(Route.PostRideRoute)
                }
            }
            composable<Route.PostRideRoute> {
                RidePostScreenRoot(
                    viewModel = koinViewModel<RidePostViewModel>()
                ) {
                    navController.popBackStack()
                }
            }
        }

    }
}