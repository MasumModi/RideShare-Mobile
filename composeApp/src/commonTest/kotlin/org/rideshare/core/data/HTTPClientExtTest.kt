package org.rideshare.core.data

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import org.rideshare.core.domain.DataError
import org.rideshare.core.domain.Result

class HTTPClientExtTest {
    private fun clientForStatus(status: HttpStatusCode) = HttpClient(MockEngine { respond("{}", status) }) {
        install(ContentNegotiation) { json() }
    }

    @Test
    fun socketTimeoutExceptionMapsToRequestTimeout() = runBlocking {
        val result = safeCall<Unit> { throw java.net.SocketTimeoutException("") }
        assertEquals(DataError.Remote.REQUEST_TIMEOUT, (result as Result.Error).error)
    }

    @Test
    fun unresolvedAddressExceptionMapsToNoInternet() = runBlocking {
        val result = safeCall<Unit> { throw java.net.UnresolvedAddressException() }
        assertEquals(DataError.Remote.NO_INTERNET, (result as Result.Error).error)
    }

    @Test
    fun unknownExceptionMapsToUnknown() = runBlocking {
        val result = safeCall<Unit> { throw RuntimeException("boom") }
        assertEquals(DataError.Remote.UNKNOWN, (result as Result.Error).error)
    }

    @Test
    fun requestTimeoutStatusMapsToRequestTimeout() = runBlocking {
        val response = clientForStatus(HttpStatusCode.RequestTimeout).get("/")
        val result = safeCall<Unit> { response }
        assertEquals(DataError.Remote.REQUEST_TIMEOUT, (result as Result.Error).error)
    }

    @Test
    fun tooManyRequestsStatusMapsToTooManyRequests() = runBlocking {
        val response = clientForStatus(HttpStatusCode.TooManyRequests).get("/")
        val result = safeCall<Unit> { response }
        assertEquals(DataError.Remote.TOO_MANY_REQUESTS, (result as Result.Error).error)
    }

    @Test
    fun serverErrorStatusMapsToServer() = runBlocking {
        val response = clientForStatus(HttpStatusCode.InternalServerError).get("/")
        val result = safeCall<Unit> { response }
        assertEquals(DataError.Remote.SERVER, (result as Result.Error).error)
    }

    @Test
    fun unknownStatusMapsToUnknown() = runBlocking {
        val response = clientForStatus(HttpStatusCode.PaymentRequired).get("/")
        val result = safeCall<Unit> { response }
        assertEquals(DataError.Remote.UNKNOWN, (result as Result.Error).error)
    }

    @Test
    fun serializationFailureMapsToSerializationError() = runBlocking {
        val response = clientForStatus(HttpStatusCode.OK).get("/")
        val result = safeCall<String> { response }
        assertEquals(DataError.Remote.SERIALIZATION, (result as Result.Error).error)
    }
}
