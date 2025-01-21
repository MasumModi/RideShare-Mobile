package org.rideshare.authentication.domain

interface UserRepository {
    suspend fun upsert(user: UserData)
    suspend fun getUser(): UserData?
    suspend fun deleteUser()
}