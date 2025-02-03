package org.rideshare.authentication.presentation.sign_in_screen

import org.rideshare.authentication.domain.UserData
import org.rideshare.core.presentation.UiText

data class SignInState(
    val isAuthClientReady: Boolean = false,
    val isSignInComplete: Boolean = false,

    val isLoading: Boolean = true,
    val userData: UserData? = null,
    val errorMessage: UiText? = null
)