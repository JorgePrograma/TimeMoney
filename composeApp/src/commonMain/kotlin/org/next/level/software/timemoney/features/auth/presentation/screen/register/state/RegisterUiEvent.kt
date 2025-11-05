package org.next.level.software.timemoney.features.auth.presentation.screen.register.state

sealed class RegisterUiEvent {
    data class EmailChanged(val email: String) : RegisterUiEvent()
    data class PasswordChanged(val password: String) : RegisterUiEvent()
    data class PasswordConfirmationChanged(val passwordConfirmation: String) : RegisterUiEvent()
    data class NamesChanged(val names: String) : RegisterUiEvent()
    data class LastNamesChanged(val lastNames: String) : RegisterUiEvent()
    data class TypeDocumentChanged(val typeDocument: String) : RegisterUiEvent()
    data class NumberDocumentChanged(val numberDocument: String) : RegisterUiEvent()
    data class CellPhoneChanged(val cellPhone: String) : RegisterUiEvent()
    data class AddressChanged(val address: String) : RegisterUiEvent()
    data class ProfileImageChanged(val profileImageUrl: String) : RegisterUiEvent()
    data object RegisterClicked : RegisterUiEvent()
    data object ErrorDismissed : RegisterUiEvent()
    data object RetryClicked : RegisterUiEvent()
    data object CancelClicked : RegisterUiEvent()
}