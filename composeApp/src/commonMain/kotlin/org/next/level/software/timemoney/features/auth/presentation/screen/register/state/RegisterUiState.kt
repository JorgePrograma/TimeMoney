package org.next.level.software.timemoney.features.auth.presentation.screen.register.state

import org.next.level.software.timemoney.features.core.presentation.BaseFormUiState
import org.next.level.software.timemoney.features.core.presentation.UiState

data class RegisterUiState(
    val names: String = "",
    val lastNames: String = "",
    val typeDocument: String = "",
    val numberDocument: String = "",
    val cellPhone: String = "",
    val address: String = "",
    val email: String = "",
    val password: String = "",
    val passwordConfirmation: String = "",
    val profileImageUrl: String = "",

    // Errores de validación
    val namesError: String? = null,
    val lastNamesError: String? = null,
    val numberDocumentError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val passwordConfirmationError: String? = null,
    val cellPhoneError: String? = null,
    val addressError: String? = null,

    override val formState: UiState<Unit> = UiState.Idle
) : BaseFormUiState<Unit> {

    val isFormValid: Boolean
        get() = names.isNotBlank() &&
                lastNames.isNotBlank() &&
                email.isNotBlank() &&
                password.isNotBlank() &&
                password.length >= 8 &&
                password == passwordConfirmation &&
                namesError == null &&
                lastNamesError == null &&
                emailError == null &&
                passwordError == null &&
                passwordConfirmationError == null &&
                numberDocumentError == null
}