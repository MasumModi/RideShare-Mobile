package org.rideshare.authentication.domain

import org.rideshare.authentication.data.dto.UserRequestBodyDto
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result

interface UserRepository {
    suspend fun registerUser(
        userRequestBodyDto: UserRequestBodyDto
    ): Result<UserData, DataError.Remote>

    suspend fun saveUserOffline(user: UserData)
    suspend fun getOfflineUser(): UserData?
    suspend fun deleteOfflineUser()
}