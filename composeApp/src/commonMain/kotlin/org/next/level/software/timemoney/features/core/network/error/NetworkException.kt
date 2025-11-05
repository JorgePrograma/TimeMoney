package org.next.level.software.timemoney.features.core.network.error

import org.next.level.software.timemoney.features.core.network.dto.ErrorResponse

sealed class NetworkException(message: String, cause: Throwable? = null) :
    Exception(message, cause) {
    data class BadRequest(val error: ErrorResponse) :
        NetworkException("Bad Request: ${error.message}")

    data class Unauthorized(val error: ErrorResponse) :
        NetworkException("Unauthorized: ${error.message}")

    data class Forbidden(val error: ErrorResponse) : NetworkException("Forbidden: ${error.message}")

    data class NotFound(val error: ErrorResponse) : NetworkException("Not Found: ${error.message}")
    data class ServerError(val error: ErrorResponse) :
        NetworkException("Server Error: ${error.message}")

    data class NetworkError(override val message: String) : NetworkException(message)
    data class TimeoutError(override val message: String) : NetworkException(message)
    data class UnknownError(override val message: String, override val cause: Throwable? = null) :
        NetworkException(message, cause)
}