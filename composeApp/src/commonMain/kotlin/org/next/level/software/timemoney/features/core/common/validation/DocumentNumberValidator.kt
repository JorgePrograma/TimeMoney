package org.next.level.software.timemoney.features.core.common.validation

class DocumentNumberValidator : Validator<String> {
    override fun validate(value: String): ValidationResult {
        return when {
            value.isBlank() -> ValidationResult.Invalid("El número de documento es obligatorio")
            !value.matches("^[0-9]+$".toRegex()) ->
                ValidationResult.Invalid("Solo números permitidos")
            else -> ValidationResult.Valid
        }
    }
}