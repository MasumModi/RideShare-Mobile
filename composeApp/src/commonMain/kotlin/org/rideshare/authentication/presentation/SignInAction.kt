package org.rideshare.authentication.presentation

import org.rideshare.authentication.domain.UserRequestBody

sealed interface SignInAction {
    data class OnSignInClick(val userRequestBody: UserRequestBody): SignInAction

}