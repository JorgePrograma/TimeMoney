package org.next.level.software.timemoney.features.core.network.client

import org.next.level.software.timemoney.features.core.network.error.NetworkException

sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val exception: NetworkException) : NetworkResult<Nothing>()
    data class Loading(val message: String = "Cargando...") : NetworkResult<Nothing>()

    // Propiedades útiles
    val isSuccess: Boolean get() = this is Success
    val isError: Boolean get() = this is Error
    val isLoading: Boolean get() = this is Loading

    // Getters seguros
    fun getOrNull(): T? = if (this is Success) data else null
    fun getOrThrow(): T = if (this is Success) data else throw (this as Error).exception
}


inline fun <T> NetworkResult<T>.onSuccess(action: (value: T) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Success) action(data)
    return this
}

inline fun <T> NetworkResult<T>.onError(action: (exception: NetworkException) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Error) action(exception)
    return this
}

inline fun <T> NetworkResult<T>.onLoading(action: (message: String) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Loading) action(message)
    return this
}

// Transformaciones
inline fun <T, R> NetworkResult<T>.map(transform: (T) -> R): NetworkResult<R> {
    return when (this) {
        is NetworkResult.Success -> NetworkResult.Success(transform(data))
        is NetworkResult.Error -> this
        is NetworkResult.Loading -> this
    }
}

inline fun <T, R> NetworkResult<T>.flatMap(transform: (T) -> NetworkResult<R>): NetworkResult<R> {
    return when (this) {
        is NetworkResult.Success -> transform(data)
        is NetworkResult.Error -> this
        is NetworkResult.Loading -> this
    }
}
