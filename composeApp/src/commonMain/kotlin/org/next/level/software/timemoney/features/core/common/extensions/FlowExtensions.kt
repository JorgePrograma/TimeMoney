package org.next.level.software.timemoney.features.core.common.extensions

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.retryWhen


fun <T> Flow<T>.throttleLatest(periodMs: Long): Flow<T> = flow {
    collect { value ->

    }
}

fun <T> Flow<T>.retryWithExponentialBackoff(
    maxRetries: Int = 3, initialDelayMs: Long = 1000
): Flow<T> = retryWhen { cause, attempt ->
    if (attempt < maxRetries) {
        delay(initialDelayMs * (1L shl attempt.toInt()))
        true
    } else {
        false
    }
}


