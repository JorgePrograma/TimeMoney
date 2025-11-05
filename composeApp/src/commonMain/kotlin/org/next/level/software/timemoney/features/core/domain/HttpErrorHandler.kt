package org.next.level.software.timemoney.features.core.domain

import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpStatusCode
import io.ktor.utils.io.errors.IOException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.serialization.SerializationException

object HttpErrorHandler {
    suspend inline fun <reified T> handleResponse(
        response: HttpResponse,
        successBlock: (HttpResponse) -> T
    ): ResultCustomer<T, DataError.Remote> {
        return try {
            when (response.status) {
                // Success codes (2xx)
                HttpStatusCode.OK,
                HttpStatusCode.Created,
                HttpStatusCode.Accepted,
                HttpStatusCode.NoContent -> {
                    try {
                        val data = successBlock(response)
                        ResultCustomer.Success(data)
                    } catch (e: SerializationException) {
                        ResultCustomer.Error(DataError.Remote.SERIALIZATION)
                    }
                }

                // Client errors (4xx)
                HttpStatusCode.BadRequest -> ResultCustomer.Error(DataError.Remote.BAD_REQUEST)
                HttpStatusCode.Unauthorized -> ResultCustomer.Error(DataError.Remote.UNAUTHORIZED)
                HttpStatusCode.Forbidden -> ResultCustomer.Error(DataError.Remote.FORBIDDEN)
                HttpStatusCode.NotFound -> ResultCustomer.Error(DataError.Remote.NOT_FOUND)
                HttpStatusCode.Conflict -> ResultCustomer.Error(DataError.Remote.CONFLICT)
                HttpStatusCode.RequestTimeout -> ResultCustomer.Error(DataError.Remote.REQUEST_TIMEOUT)
                HttpStatusCode.TooManyRequests -> ResultCustomer.Error(DataError.Remote.TOO_MANY_REQUESTS)

                // Server errors (5xx)
                HttpStatusCode.InternalServerError,
                HttpStatusCode.BadGateway,
                HttpStatusCode.ServiceUnavailable,
                HttpStatusCode.GatewayTimeout -> ResultCustomer.Error(DataError.Remote.SERVER)

                else -> ResultCustomer.Error(DataError.Remote.UNKNOWN)
            }
        } catch (e: Exception) {
            handleException(e)
        }
    }

    fun handleException(exception: Exception): ResultCustomer<Nothing, DataError.Remote> {
        return when (exception) {
            // Ktor network exceptions (KMP compatible)
            is ConnectTimeoutException -> ResultCustomer.Error(DataError.Remote.NO_INTERNET)
            is SocketTimeoutException -> ResultCustomer.Error(DataError.Remote.REQUEST_TIMEOUT)
            is HttpRequestTimeoutException -> ResultCustomer.Error(DataError.Remote.REQUEST_TIMEOUT)

            // Kotlinx coroutines timeout
            is TimeoutCancellationException -> ResultCustomer.Error(DataError.Remote.REQUEST_TIMEOUT)

            // IO exceptions (network issues)
            is IOException -> ResultCustomer.Error(DataError.Remote.NO_INTERNET)

            // Serialization
            is SerializationException -> ResultCustomer.Error(DataError.Remote.SERIALIZATION)

            // Unknown
            else -> ResultCustomer.Error(DataError.Remote.UNKNOWN)
        }
    }
}