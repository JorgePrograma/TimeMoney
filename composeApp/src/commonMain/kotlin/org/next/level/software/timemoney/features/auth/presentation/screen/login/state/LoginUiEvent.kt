package org.next.level.software.timemoney.features.auth.presentation.screen.login.state

sealed class LoginUiEvent {
    data class EmailChanged(val email: String) : LoginUiEvent()
    data class PasswordChanged(val password: String) : LoginUiEvent()
    data object LoginUiClicked : LoginUiEvent()
    data object ErrorDismissed : LoginUiEvent()
    data object RetryClicked : LoginUiEvent()
    data object RegisterClicked : LoginUiEvent()
}