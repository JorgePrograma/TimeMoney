package org.next.level.software.timemoney.features.core.domain

sealed interface DataError {
    enum class Remote : DataError {
        REQUEST_TIMEOUT, TOO_MANY_REQUESTS, NO_INTERNET, SERVER, SERIALIZATION, UNAUTHORIZED, FORBIDDEN, NOT_FOUND, CONFLICT, BAD_REQUEST, UNKNOWN
    }

    enum class Local : DataError {
        DISK_FULL, NO_PERMISSION, NOT_FOUND, UNKNOWN
    }

}