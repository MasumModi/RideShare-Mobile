package org.rideshare.authentication.data.network

import org.rideshare.authentication.data.dto.UserRegisterResponseDto
import org.rideshare.authentication.data.dto.UserRequestBodyDto
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result

interface RemoteUserDataSource {

    suspend fun registerUser(
        userRequestData: UserRequestBodyDto
    ): Result<UserRegisterResponseDto, DataError.Remote>

}