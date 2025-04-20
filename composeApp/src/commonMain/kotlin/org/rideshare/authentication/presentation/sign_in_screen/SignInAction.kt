package org.rideshare.authentication.presentation.sign_in_screen

import org.rideshare.authentication.data.dto.UserRequestBodyDto

sealed interface SignInAction {
    data class OnSignInClick(val userRequestBodyDto: UserRequestBodyDto): SignInAction

}