package org.next.level.software.timemoney.features.core.domain.model

sealed class DomainException(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class NetworkException(message: String = "Network error", cause: Throwable? = null) : DomainException(message, cause)
    class ValidationException(message: String = "Validation error") : DomainException(message)
    class AuthenticationException(message: String = "Authentication failed") : DomainException(message)
    class NotFoundException(message: String = "Resource not found") : DomainException(message)
    class ServerException(message: String = "Server error", cause: Throwable? = null) : DomainException(message, cause)
    class UnknownException(message: String = "Unknown error", cause: Throwable? = null) : DomainException(message, cause)
}