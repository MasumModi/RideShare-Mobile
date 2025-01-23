package org.rideshare.authentication.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.rideshare.authentication.domain.UserData
import org.rideshare.authentication.domain.UserRepository

class SignInViewModel(
    private val userRepository: UserRepository
): ViewModel() {

    private val _state = MutableStateFlow(SignInState())
    val state = _state.asStateFlow()

    fun onSignInSuccessful(userData: UserData) {
        viewModelScope.launch {

            userRepository.upsert(userData)

            _state.update { it.copy(
                isSignInSuccessful = true,
                signInError = null
            ) }

        }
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