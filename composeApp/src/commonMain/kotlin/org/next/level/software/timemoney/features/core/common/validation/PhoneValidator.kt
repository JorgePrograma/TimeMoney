package org.next.level.software.timemoney.features.core.common.validation

class PhoneValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        if (value.isBlank()) {
            return ValidationResult.Valid // Opcional
        }

        if (!value.matches("^[0-9]+$".toRegex())) {
            return ValidationResult.Invalid("Solo números permitidos")
        }

        if (value.length < 10) {
            return ValidationResult.Invalid("Mínimo 10 dígitos")
        }

        return ValidationResult.Valid
    }
}