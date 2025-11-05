package org.next.level.software.timemoney.features.core.common.utils

import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

/**
 * Utilidades para manejo de fechas en Kotlin Multiplatform
 */
object DateUtils {
    /**
     * Formatea un timestamp en milisegundos a una cadena ISO 8601
     * @param timestamp Timestamp en milisegundos, o null para usar la hora actual
     * @return Cadena en formato ISO 8601 (yyyy-MM-dd'T'HH:mm:ss.SSSZ)
     */
    @OptIn(ExperimentalTime::class)
    fun formatTimestampToIsoString(timestamp: Long?): String {
        val instant =
            Instant.fromEpochMilliseconds(timestamp ?: Clock.System.now().toEpochMilliseconds())
        return instant.toString()
    }

    /**
     * Formatea un timestamp en milisegundos a una cadena ISO 8601 con la zona horaria local
     * @param timestamp Timestamp en milisegundos, o null para usar la hora actual
     * @return Cadena en formato ISO 8601 con zona horaria local
     */
    @OptIn(ExperimentalTime::class)
    fun formatTimestampToLocalIsoString(timestamp: Long?): String {
        val instant =
            Instant.fromEpochMilliseconds(timestamp ?: Clock.System.now().toEpochMilliseconds())
        val localDateTime = instant.toLocalDateTime(TimeZone.currentSystemDefault())
        return localDateTime.toString()
    }
}