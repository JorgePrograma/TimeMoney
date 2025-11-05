package org.next.level.software.timemoney.features.core.common.validation

class AddressValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        if (value.isBlank()) {
            return ValidationResult.Valid // Opcional
        }

        if (!value.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ .,#-]+$".toRegex())) {
            return ValidationResult.Invalid("Caracteres inválidos")
        }

        return ValidationResult.Valid
    }
}