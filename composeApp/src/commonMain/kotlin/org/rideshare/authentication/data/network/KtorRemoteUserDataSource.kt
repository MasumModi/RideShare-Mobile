package org.rideshare.authentication.data.network

import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.rideshare.authentication.data.dto.UserRegisterResponseDto
import org.rideshare.authentication.data.dto.UserRequestBodyDto
import org.rideshare.core.data.safeCall
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result

private const val BASE_URL = "https://ride-share-web-nu.vercel.app/api"

class KtorRemoteUserDataSource(
    private val httpClient: HttpClient
): RemoteUserDataSource {

    override suspend fun registerUser(
        userRequestData: UserRequestBodyDto
    ): Result<UserRegisterResponseDto, DataError.Remote> {
        return safeCall {
            httpClient.post(
                urlString = "$BASE_URL/users/register"
            ) {
                setBody(userRequestData)
            }
        }
    }

}