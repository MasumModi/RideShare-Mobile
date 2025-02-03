package org.rideshare.authentication.presentation.sign_in_screen

import org.rideshare.authentication.domain.UserRequestBody

sealed interface SignInAction {
    data class OnSignInClick(val userRequestBody: UserRequestBody): SignInAction

}