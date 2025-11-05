package org.next.level.software.timemoney.features.auth.presentation.screen.login.state

import org.next.level.software.timemoney.features.core.presentation.BaseFormUiState
import org.next.level.software.timemoney.features.core.presentation.UiState

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    override val formState: UiState<Unit> = UiState.Idle
) : BaseFormUiState<Unit> {
    val isFormValid: Boolean get() = email.isNotBlank() && password.isNotBlank()
}