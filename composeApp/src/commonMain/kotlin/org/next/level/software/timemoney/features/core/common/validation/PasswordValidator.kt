package org.next.level.software.timemoney.features.core.common.validation

class PasswordValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        return when {
            value.isBlank() -> ValidationResult.Invalid("La contraseña es obligatoria")
            value.length < 8 -> ValidationResult.Invalid("Mínimo 8 caracteres")
            value.length > 10 -> ValidationResult.Invalid("Máximo 10 caracteres")
            !value.matches("^[a-zA-Z0-9]+$".toRegex()) ->
                ValidationResult.Invalid("Solo letras y números")
            else -> ValidationResult.Valid
        }
    }
}