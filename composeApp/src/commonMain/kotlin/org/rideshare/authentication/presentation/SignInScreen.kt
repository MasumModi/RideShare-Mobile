package org.rideshare.authentication.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import com.mmk.kmpauth.google.GoogleUser
import com.mmk.kmpauth.uihelper.google.GoogleSignInButton
import org.rideshare.authentication.domain.UserData

@Composable
fun SignInScreenRoot(
    viewModel: SignInViewModel,
    onSignInSuccess: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SignInScreen(
        state = state,
        onSignInResult = { googleUser ->
            googleUser?.let {
                viewModel.onSignInSuccessful(
                    UserData(
                        googleUserId = googleUser.idToken,
                        googleUsername = googleUser.displayName,
                        googleProfilePhotoUrl = googleUser.profilePicUrl,
                        googleAccessToken = googleUser.accessToken,
                        apiUserId = "",
                        apiAccessToken = ""
                    )
                )
                onSignInSuccess()
            }
        }
    )
}

@Composable
fun SignInScreen(
    state: SignInState,
    onSignInResult: (googleUser: GoogleUser?) -> Unit
) {

    var googleSignInReady by remember { mutableStateOf(false) }

    LaunchedEffect(state.isAuthClientReady) {
        googleSignInReady = state.isAuthClientReady
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (googleSignInReady) {
            GoogleButtonUiContainer(
                onGoogleSignInResult = { googleUser ->
                    onSignInResult(googleUser)
                }
            ) {
                GoogleSignInButton {
                    this.onClick()
                }
            }
        } else {
            Column {
                Text(
                    text = "Google Sign-In is not available.",
                    style = MaterialTheme.typography.h3
                )
                Text(
                    text = "Please try again...",
                    style = MaterialTheme.typography.h4
                )
            }
        }
    }
}