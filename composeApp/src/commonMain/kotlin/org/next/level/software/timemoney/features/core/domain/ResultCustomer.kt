package org.next.level.software.timemoney.features.core.domain

sealed interface ResultCustomer<out D, out E> {
    data class Success<out D>(val data: D) : ResultCustomer<D, Nothing>
    data class Error<out E>(val error: E) : ResultCustomer<Nothing, E>
}

/**
 * Extension para ejecutar código solo en caso de éxito
 */
inline fun <D, E> ResultCustomer<D, E>.onSuccess(action: (D) -> Unit): ResultCustomer<D, E> {
    if (this is ResultCustomer.Success) {
        action(data)
    }
    return this
}

/**
 * Extension para ejecutar código solo en caso de error
 */
inline fun <D, E> ResultCustomer<D, E>.onError(action: (E) -> Unit): ResultCustomer<D, E> {
    if (this is ResultCustomer.Error) {
        action(error)
    }
    return this
}

/**
 * Extension para transformar el dato de éxito
 */
inline fun <D, E, R> ResultCustomer<D, E>.map(transform: (D) -> R): ResultCustomer<R, E> {
    return when (this) {
        is ResultCustomer.Success -> ResultCustomer.Success(transform(data))
        is ResultCustomer.Error -> ResultCustomer.Error(error)
    }
}

/**
 * Extension para transformar el error
 */
inline fun <D, E, R> ResultCustomer<D, E>.mapError(transform: (E) -> R): ResultCustomer<D, R> {
    return when (this) {
        is ResultCustomer.Success -> ResultCustomer.Success(data)
        is ResultCustomer.Error -> ResultCustomer.Error(transform(error))
    }
}

/**
 * Extension para obtener el dato o un valor por defecto
 */
fun <D, E> ResultCustomer<D, E>.getOrDefault(defaultValue: D): D {
    return when (this) {
        is ResultCustomer.Success -> data
        is ResultCustomer.Error -> defaultValue
    }
}

/**
 * Extension para obtener el dato o null
 */
fun <D, E> ResultCustomer<D, E>.getOrNull(): D? {
    return when (this) {
        is ResultCustomer.Success -> data
        is ResultCustomer.Error -> null
    }
}