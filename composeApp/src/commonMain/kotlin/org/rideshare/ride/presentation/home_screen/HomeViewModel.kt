package org.rideshare.ride.presentation.home_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.rideshare.authentication.domain.UserRepository

// Presentation -> Domain <- Data
class HomeViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HomeScreenState())
    private var isUserFetched = false

    val state = _state
        .onStart {
            if (!isUserFetched) {
                fetchUserData()
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    private fun fetchUserData() {
        viewModelScope.launch {
            val user = userRepository.getOfflineUser()
            user?.let {
                isUserFetched = true
                _state.update {
                    it.copy(
                        userData = user
                    )
                }
            }
        }
    }

}