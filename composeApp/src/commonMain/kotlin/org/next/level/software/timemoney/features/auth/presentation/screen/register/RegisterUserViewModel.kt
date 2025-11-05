package org.next.level.software.timemoney.features.auth.presentation.screen.register

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest
import org.next.level.software.timemoney.features.auth.domain.usecase.RegisterUserUseCase
import org.next.level.software.timemoney.features.auth.presentation.screen.register.state.RegisterUiEvent
import org.next.level.software.timemoney.features.auth.presentation.screen.register.state.RegisterUiState
import org.next.level.software.timemoney.features.core.common.validation.FormValidators
import org.next.level.software.timemoney.features.core.common.validation.PasswordConfirmationValidator
import org.next.level.software.timemoney.features.core.common.viewmodel.BaseFormViewModel
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.toAuthMessage
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.navigation.AppScreens
import org.next.level.software.timemoney.navigation.Navigation

class RegisterUserViewModel(
    private val registerUserUseCase: RegisterUserUseCase
) : BaseFormViewModel<RegisterUiState>() {

    override val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onEvent(event: RegisterUiEvent) {
        when (event) {
            is RegisterUiEvent.EmailChanged -> {
                updateField(event.email.trim(), FormValidators.email) {
                    copy(email = it.value, emailError = it.error, formState = UiState.Idle)
                }
            }

            is RegisterUiEvent.NamesChanged -> {
                updateField(event.names, FormValidators.name) {
                    copy(names = it.value, namesError = it.error, formState = UiState.Idle)
                }
            }

            is RegisterUiEvent.LastNamesChanged -> {
                updateField(event.lastNames, FormValidators.name) {
                    copy(lastNames = it.value, lastNamesError = it.error, formState = UiState.Idle)
                }
            }

            is RegisterUiEvent.NumberDocumentChanged -> {
                updateField(event.numberDocument, FormValidators.documentNumber) {
                    copy(
                        numberDocument = it.value,
                        numberDocumentError = it.error,
                        formState = UiState.Idle
                    )
                }
            }

            is RegisterUiEvent.CellPhoneChanged -> {
                updateField(event.cellPhone, FormValidators.phone) {
                    copy(cellPhone = it.value, cellPhoneError = it.error, formState = UiState.Idle)
                }
            }

            is RegisterUiEvent.AddressChanged -> {
                updateField(event.address, FormValidators.address) {
                    copy(address = it.value, addressError = it.error, formState = UiState.Idle)
                }
            }

            is RegisterUiEvent.PasswordChanged -> {
                val passwordError = validateField(event.password, FormValidators.password)
                val confirmationError = if (uiState.value.passwordConfirmation.isNotBlank()) {
                    validateField(
                        uiState.value.passwordConfirmation,
                        PasswordConfirmationValidator(event.password)
                    )
                } else null

                updateState {
                    it.copy(
                        password = event.password,
                        passwordError = passwordError,
                        passwordConfirmationError = confirmationError,
                        formState = UiState.Idle
                    )
                }
            }

            is RegisterUiEvent.PasswordConfirmationChanged -> {
                val confirmationError = validateField(
                    event.passwordConfirmation,
                    PasswordConfirmationValidator(uiState.value.password)
                )
                updateState {
                    it.copy(
                        passwordConfirmation = event.passwordConfirmation,
                        passwordConfirmationError = confirmationError,
                        formState = UiState.Idle
                    )
                }
            }

            is RegisterUiEvent.TypeDocumentChanged -> {
                updateState { it.copy(typeDocument = event.typeDocument, formState = UiState.Idle) }
            }

            is RegisterUiEvent.ProfileImageChanged -> {
                updateState {
                    it.copy(
                        profileImageUrl = event.profileImageUrl,
                        formState = UiState.Idle
                    )
                }
            }

            RegisterUiEvent.RegisterClicked -> registerUser()
            RegisterUiEvent.ErrorDismissed -> updateState { it.copy(formState = UiState.Idle) }
            RegisterUiEvent.RetryClicked -> registerUser()
            RegisterUiEvent.CancelClicked -> Navigation.goBack()
        }
    }

    private fun registerUser() {
        if (!uiState.value.isFormValid) {
            validateAndShowAllErrors()
            return
        }

        viewModelScope.launch {
            updateState { it.copy(formState = UiState.Loading) }

            val userRequest = with(uiState.value) {
                UserRequest(
                    numberDocument = numberDocument,
                    typeDocument = typeDocument,
                    names = names,
                    lastName = lastNames,
                    profileImageUrl = profileImageUrl,
                    email = email,
                    cellPhone = cellPhone,
                    address = address
                )
            }

            when (val result = registerUserUseCase.execute(
                uiState.value.email, uiState.value.password, userRequest
            )) {
                is ResultCustomer.Success -> {
                    updateState { it.copy(formState = UiState.Success(Unit)) }
                    Navigation.navigateTo(AppScreens.Dashboard)
                }

                is ResultCustomer.Error -> {
                    updateState {
                        it.copy(formState = UiState.Error(message = result.error.toAuthMessage()))
                    }
                }
            }
        }
    }

    private fun validateAndShowAllErrors() {
        val state = uiState.value

        updateState {
            it.copy(
                namesError = if (state.names.isBlank()) validateField(
                    state.names,
                    FormValidators.name
                ) else state.namesError,
                lastNamesError = if (state.lastNames.isBlank()) validateField(
                    state.lastNames,
                    FormValidators.name
                ) else state.lastNamesError,
                emailError = if (state.email.isBlank()) validateField(
                    state.email,
                    FormValidators.email
                ) else state.emailError,
                passwordError = if (state.password.isBlank()) validateField(
                    state.password,
                    FormValidators.password
                ) else state.passwordError,
                passwordConfirmationError = if (state.passwordConfirmation.isBlank()) validateField(
                    state.passwordConfirmation,
                    PasswordConfirmationValidator(state.password)
                )
                else state.passwordConfirmationError,
                numberDocumentError = if (state.numberDocument.isBlank()) validateField(
                    state.numberDocument,
                    FormValidators.documentNumber
                ) else state.numberDocumentError,
                formState = UiState.Error(message = "Por favor completa todos los campos obligatorios")
            )
        }
    }
}