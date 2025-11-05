package org.next.level.software.timemoney.features.core.common.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import org.next.level.software.timemoney.features.core.common.validation.ValidationResult
import org.next.level.software.timemoney.features.core.common.validation.Validator

abstract class BaseFormViewModel<T> : ViewModel() {

    protected abstract val _uiState: MutableStateFlow<T>

    /**
     * Data class para encapsular el valor y error de un campo
     */
    protected data class FieldWithError(val value: String, val error: String?)

    /**
     * Valida un campo y retorna el mensaje de error o null
     */
    protected fun validateField(value: String, validator: Validator<String>): String? {
        return when (val result = validator.validate(value)) {
            is ValidationResult.Invalid -> result.message
            ValidationResult.Valid -> null
        }
    }

    /**
     * Actualiza el estado de forma genérica
     */
    protected inline fun updateState(crossinline transform: (T) -> T) {
        _uiState.update(transform)
    }

    /**
     * Actualiza un campo con validación de forma reutilizable
     *
     * @param value El valor del campo a validar
     * @param validator El validador a aplicar
     * @param setValue Lambda que recibe el FieldWithError y retorna el nuevo estado
     *
     * Ejemplo de uso:
     * ```
     * updateField(
     *     value = email.trim(),
     *     validator = FormValidators.email
     * ) {
     *     copy(email = it.value, emailError = it.error, formState = UiState.Idle)
     * }
     * ```
     */
    protected inline fun updateField(
        value: String,
        validator: Validator<String>,
        crossinline setValue: T.(FieldWithError) -> T
    ) {
        val error = validateField(value, validator)
        updateState { currentState ->
            currentState.setValue(FieldWithError(value, error))
        }
    }
}