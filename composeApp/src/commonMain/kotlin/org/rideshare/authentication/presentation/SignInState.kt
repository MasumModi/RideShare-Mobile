package org.rideshare.authentication.presentation

data class SignInState(
    val isAuthClientReady: Boolean = false,
    val isSignInSuccessful: Boolean = false,
    val signInError: String? = null
)