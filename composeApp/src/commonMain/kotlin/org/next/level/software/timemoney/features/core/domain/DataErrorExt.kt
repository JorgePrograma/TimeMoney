package org.next.level.software.timemoney.features.core.domain

fun DataError.toUserMessage(): String {
    return when (this) {
        // Remote errors - Authentication
        DataError.Remote.UNAUTHORIZED -> "Credenciales incorrectas"
        DataError.Remote.FORBIDDEN -> "No tienes permisos para realizar esta acción"

        // Remote errors - Client errors
        DataError.Remote.BAD_REQUEST -> "Los datos enviados son inválidos"
        DataError.Remote.NOT_FOUND -> "El recurso solicitado no existe"
        DataError.Remote.CONFLICT -> "El recurso ya existe o hay un conflicto"

        // Remote errors - Network
        DataError.Remote.NO_INTERNET -> "Sin conexión a internet. Verifica tu conexión."
        DataError.Remote.REQUEST_TIMEOUT -> "La solicitud tardó demasiado. Intenta de nuevo."
        DataError.Remote.TOO_MANY_REQUESTS -> "Demasiadas solicitudes. Espera un momento."

        // Remote errors - Server
        DataError.Remote.SERVER -> "Error del servidor. Inténtalo más tarde."
        DataError.Remote.SERIALIZATION -> "Error al procesar los datos"
        DataError.Remote.UNKNOWN -> "Ha ocurrido un error inesperado"

        // Local errors
        DataError.Local.DISK_FULL -> "No hay espacio disponible en el dispositivo"
        DataError.Local.NO_PERMISSION -> "No tienes los permisos necesarios"
        DataError.Local.NOT_FOUND -> "No se encontró el archivo"
        DataError.Local.UNKNOWN -> "Error local inesperado"
    }
}

/**
 * Extension para ResultCustomer.Error
 */
fun <E : DataError> ResultCustomer.Error<E>.toUserMessage(): String {
    return this.error.toUserMessage()
}

/**
 * Mensajes contextualizados para autenticación
 */
fun DataError.toAuthMessage(): String {
    return when (this) {
        DataError.Remote.UNAUTHORIZED -> "Usuario o contraseña incorrectos"
        DataError.Remote.CONFLICT -> "Este usuario ya está registrado"
        DataError.Remote.BAD_REQUEST -> "Datos de registro inválidos"
        else -> toUserMessage()
    }
}

/**
 * Mensajes contextualizados para productos
 */
fun DataError.toProductMessage(): String {
    return when (this) {
        DataError.Remote.NOT_FOUND -> "Producto no encontrado"
        DataError.Remote.CONFLICT -> "Ya existe un producto con ese nombre"
        DataError.Remote.BAD_REQUEST -> "Los datos del producto son inválidos"
        else -> toUserMessage()
    }
}

/**
 * Mensajes contextualizados para operaciones generales
 */
fun DataError.toOperationMessage(operation: String): String {
    return when (this) {
        DataError.Remote.NO_INTERNET -> "Sin conexión a internet. No se pudo $operation."
        DataError.Remote.UNAUTHORIZED -> "No tienes permisos para $operation"
        DataError.Remote.NOT_FOUND -> "No se pudo encontrar el recurso para $operation"
        else -> "Error al $operation: ${toUserMessage()}"
    }
}