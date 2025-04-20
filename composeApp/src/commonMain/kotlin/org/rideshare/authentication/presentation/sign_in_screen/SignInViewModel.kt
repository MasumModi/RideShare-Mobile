package org.rideshare.authentication.presentation.sign_in_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.rideshare.authentication.data.dto.UserRequestBodyDto
import org.rideshare.authentication.domain.UserData
import org.rideshare.authentication.domain.UserRepository
import org.rideshare.core.domain.onError
import org.rideshare.core.domain.onSuccess
import org.rideshare.core.presentation.toUiText

//Presentation -> Domain <- Data
class SignInViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SignInState())

    val state = _state
        .onStart {
            observeUserData()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    fun onAction(action: SignInAction) {
        when (action) {
            is SignInAction.OnSignInClick -> {
                registerUser(action.userRequestBodyDto)
            }
        }
    }

    private fun registerUser(requestBody: UserRequestBodyDto) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            userRepository
                .registerUser(requestBody)
                .onSuccess { userDataResult ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            userData = userDataResult
                        )
                    }
                    saveUserToOfflineDatabase(userDataResult)
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.toUiText(),
                            userData = null
                        )
                    }
                }
        }
    }

    private fun saveUserToOfflineDatabase(userData: UserData) {
        viewModelScope.launch {
            userRepository.saveUserOffline(userData)
            _state.update {
                it.copy(
                    isSignInComplete = true
                )
            }

        }
    }

    fun authClientReady() {
        _state.update {
            it.copy(
                isLoading = false,
                isAuthClientReady = true
            )
        }
    }

    fun resetState() {
        _state.update {
            SignInState()
        }
    }

    private fun observeUserData() {
        viewModelScope.launch {
            val user = userRepository.getOfflineUser()
            _state.update {
                it.copy(
                    isLoading = false
                )
            }
            user?.let {
                _state.update {
                    it.copy(
                        userData = user
                    )
                }
            }
        }
    }

}