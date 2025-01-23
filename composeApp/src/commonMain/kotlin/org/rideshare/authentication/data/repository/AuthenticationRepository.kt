package org.rideshare.authentication.data.repository

import org.rideshare.authentication.data.database.AuthenticationDao
import org.rideshare.authentication.data.mappers.toUserData
import org.rideshare.authentication.data.mappers.toUserEntity
import org.rideshare.authentication.domain.UserData
import org.rideshare.authentication.domain.UserRepository

class AuthenticationRepository(
    private val authenticationDao: AuthenticationDao
) : UserRepository {

    override suspend fun upsert(user: UserData) {
        authenticationDao.upsert(user.toUserEntity())
    }

    override suspend fun getUser(): UserData? {
        return authenticationDao.getUser()?.toUserData()
    }

    override suspend fun deleteUser() {
        authenticationDao.deleteUser()
    }

}