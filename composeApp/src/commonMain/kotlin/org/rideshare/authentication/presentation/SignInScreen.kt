package org.rideshare.authentication.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
    onSignInResult: (userData: UserData) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SignInScreen(
        state = state,
        onSignInResult = { googleUser ->
            googleUser?.let {
                onSignInResult(
                    UserData(
                        userId = googleUser.idToken,
                        username = googleUser.displayName,
                        profilePictureUrl = googleUser.profilePicUrl,
                        tokenId = googleUser.accessToken
                    )
                )
                viewModel.onSignInSuccessful()
            }
        }
    )
}

@Composable
fun SignInScreen(
    state: SignInState,
    onSignInResult: (googleUser: GoogleUser?) -> Unit
) {
    if (state.isAuthClientReady) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            GoogleButtonUiContainer(
                onGoogleSignInResult = { googleUser ->
                    onSignInResult(googleUser)
                }
            ) {
                GoogleSignInButton {
                    this.onClick()
                }
            }
        }
    }
}