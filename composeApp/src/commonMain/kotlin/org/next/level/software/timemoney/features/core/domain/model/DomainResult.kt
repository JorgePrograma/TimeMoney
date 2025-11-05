package org.next.level.software.timemoney.features.core.domain.model

sealed class DomainResult<out T> {
    data class Success<T>(val data: T) : DomainResult<T>()
    data class Error(val exception: DomainException) : DomainResult<Nothing>()
    object Loading : DomainResult<Nothing>()
}

inline fun <T> DomainResult<T>.onSuccess(action: (value: T) -> Unit): DomainResult<T> {
    if (this is DomainResult.Success) action(data)
    return this
}

inline fun <T> DomainResult<T>.onError(action: (exception: DomainException) -> Unit): DomainResult<T> {
    if (this is DomainResult.Error) action(exception)
    return this
}

fun <T> DomainResult<T>.getOrNull(): T? = when (this) {
    is DomainResult.Success -> data
    else -> null
}