package org.rideshare.authentication.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignInViewModel: ViewModel() {
    private val _state = MutableStateFlow(SignInState())
    val state = _state.asStateFlow()

    fun onSignInSuccessful() {
        _state.update { it.copy(
            isSignInSuccessful = true,
            signInError = null
        ) }
    }

    fun authClientReady() {
        _state.update { it.copy(
            isAuthClientReady = true
        ) }
    }

    fun resetState() {
        _state.update {
            SignInState()
        }
    }
}