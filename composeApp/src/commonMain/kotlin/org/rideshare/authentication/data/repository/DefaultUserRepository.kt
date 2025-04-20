package org.rideshare.authentication.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import org.rideshare.authentication.data.database.AuthenticationDao
import org.rideshare.authentication.data.dto.UserRequestBodyDto
import org.rideshare.authentication.data.mappers.toUserData
import org.rideshare.authentication.data.mappers.toUserEntity
import org.rideshare.authentication.data.network.RemoteUserDataSource
import org.rideshare.authentication.domain.UserData
import org.rideshare.authentication.domain.UserRepository
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result
import org.rideshare.core.domain.map

class DefaultUserRepository(
    private val remoteUserDataSource: RemoteUserDataSource,
    private val authenticationDao: AuthenticationDao
) : UserRepository {

    override suspend fun registerUser(
        userRequestBodyDto: UserRequestBodyDto
    ): Result<UserData, DataError.Remote> {
        return remoteUserDataSource
            .registerUser(userRequestBodyDto)
            .map { dto ->
                dto.data.user.toUserData()
            }
    }

    override suspend fun saveUserOffline(user: UserData) {
        withContext(Dispatchers.IO) {
            authenticationDao.upsert(user.toUserEntity())
        }
    }

    override suspend fun getOfflineUser(): UserData? {
        return withContext(Dispatchers.IO) {
            authenticationDao.getUser()?.toUserData()
        }
    }

    override suspend fun deleteOfflineUser() {
        withContext(Dispatchers.IO) {
            authenticationDao.deleteUser()
        }
    }

}