package org.rideshare.authentication.presentation.sign_in_screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmk.kmpauth.google.GoogleButtonUiContainer
import com.mmk.kmpauth.uihelper.google.GoogleSignInButton
import org.koin.compose.viewmodel.koinViewModel
import org.rideshare.authentication.data.mappers.toUserRequestBody

@Composable
fun SignInScreenRoot(
    viewModel: SignInViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SignInScreen(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}

@Composable
private fun SignInScreen(
    state: SignInState,
    onAction: (SignInAction) -> Unit
) {

    var googleSignInReady by remember { mutableStateOf(false) }

    LaunchedEffect(state.isAuthClientReady) {
        googleSignInReady = state.isAuthClientReady
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            if (googleSignInReady && state.errorMessage == null) {
                GoogleButtonUiContainer(
                    onGoogleSignInResult = { googleUser ->
                        if (googleUser != null) {
                            onAction(
                                SignInAction.OnSignInClick(googleUser.toUserRequestBody())
                            )
                        }
                    }
                ) {
                    GoogleSignInButton {
                        this.onClick()
                    }
                }
            } else {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (state.errorMessage != null) {
                            state.errorMessage.asString()
                        } else {
                            "Google Sign-In Failed"
                        },
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Please try again...",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }
        }
    }
}