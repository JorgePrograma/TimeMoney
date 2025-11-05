package org.next.level.software.timemoney.features.core.common.extensions

class StringExtensions {

    fun String.isValidEmail(): Boolean =
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex().matches(this)

    fun String.capitalizeWords(): String = split(" ").joinToString(" ") {
        it.lowercase().replaceFirstChar { char -> char.uppercase() }
    }

    fun String.toSafeInt(defaultValue: Int = 0): Int = toIntOrNull() ?: defaultValue

    fun String.truncate(maxLength: Int): String =
        if (length <= maxLength) this else "${take(maxLength - 3)}..."

}