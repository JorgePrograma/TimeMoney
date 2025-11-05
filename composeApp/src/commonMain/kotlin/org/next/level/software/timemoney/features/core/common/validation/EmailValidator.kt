package org.next.level.software.timemoney.features.core.common.validation


class EmailValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        if (value.isBlank()) {
            return ValidationResult.Invalid("El email es obligatorio")
        }

        val emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
        if (!value.matches(emailPattern.toRegex())) {
            return ValidationResult.Invalid("Email inválido")
        }

        return ValidationResult.Valid
    }
}