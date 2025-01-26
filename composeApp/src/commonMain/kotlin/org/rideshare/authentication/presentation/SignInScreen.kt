package org.rideshare.authentication.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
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
            if (googleSignInReady) {
                GoogleButtonUiContainer(
                    onGoogleSignInResult = { googleUser ->
                        if (googleUser != null) {
                            println("onGoogleSignInResult Google User: ${googleUser.displayName}")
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
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Google Sign-In is not available.",
                        style = MaterialTheme.typography.h5
                    )
                    Text(
                        text = "Please try again...",
                        style = MaterialTheme.typography.h6
                    )
                }
            }
        }
    }
}