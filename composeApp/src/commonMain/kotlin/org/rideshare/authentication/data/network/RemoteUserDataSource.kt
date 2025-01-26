package org.rideshare.authentication.data.network

import org.rideshare.authentication.data.dto.UserRegisterResponseDto
import org.rideshare.authentication.domain.UserRequestBody
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result

interface RemoteUserDataSource {

    suspend fun registerUser(
        userRequestData: UserRequestBody
    ): Result<UserRegisterResponseDto, DataError.Remote>

}