package org.next.level.software.timemoney.features.core.common.validation

class PasswordConfirmationValidator(
    private val originalPassword: String
) : Validator<String> {
    override fun validate(value: String): ValidationResult {
        return when {
            value.isBlank() -> ValidationResult.Invalid("Confirma la contraseña")
            value != originalPassword -> ValidationResult.Invalid("Las contraseñas no coinciden")
            else -> ValidationResult.Valid
        }
    }
}
