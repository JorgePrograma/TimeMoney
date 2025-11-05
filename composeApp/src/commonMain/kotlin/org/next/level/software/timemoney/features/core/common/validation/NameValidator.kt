package org.next.level.software.timemoney.features.core.common.validation

class NameValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        return when {
            value.isBlank() -> ValidationResult.Invalid("Este campo es obligatorio")
            !value.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$".toRegex()) ->
                ValidationResult.Invalid("Solo letras permitidas")
            else -> ValidationResult.Valid
        }
    }
}