package org.next.level.software.timemoney.features.auth.presentation.screen.login

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.next.level.software.timemoney.features.auth.domain.usecase.LoginUseCase
import org.next.level.software.timemoney.features.auth.presentation.screen.login.state.LoginUiEvent
import org.next.level.software.timemoney.features.auth.presentation.screen.login.state.LoginUiState
import org.next.level.software.timemoney.features.core.common.validation.FormValidators
import org.next.level.software.timemoney.features.core.common.viewmodel.BaseFormViewModel
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.toAuthMessage
import org.next.level.software.timemoney.features.core.domain.usecase.SaveTokenAndRefreshUseCase
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.features.core.store.AppStore
import org.next.level.software.timemoney.navigation.AppScreens
import org.next.level.software.timemoney.navigation.Navigation

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val saveTokenAndRefreshUseCase: SaveTokenAndRefreshUseCase,
    private val appStore: AppStore
) : BaseFormViewModel<LoginUiState>() {

    override val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEvent(event: LoginUiEvent) {
        when (event) {
            is LoginUiEvent.EmailChanged -> {
                updateField(
                    value = event.email.trim(), validator = FormValidators.email
                ) {
                    copy(email = it.value, emailError = it.error, formState = UiState.Idle)
                }
            }

            is LoginUiEvent.PasswordChanged -> {
                updateField(
                    value = event.password.trim(), validator = FormValidators.password
                ) {
                    copy(password = it.value, passwordError = it.error, formState = UiState.Idle)
                }
            }

            LoginUiEvent.LoginUiClicked -> login()
            LoginUiEvent.ErrorDismissed -> updateState { it.copy(formState = UiState.Idle) }
            LoginUiEvent.RetryClicked -> login()
            LoginUiEvent.RegisterClicked -> Navigation.navigateTo(AppScreens.RegisterUser)
        }
    }

    private fun login() {
        if (!uiState.value.isFormValid) {
            updateState {
                it.copy(formState = UiState.Error(message = "Completa todos los campos correctamente"))
            }
            return
        }

        viewModelScope.launch {
            updateState { it.copy(formState = UiState.Loading) }

            when (val result = loginUseCase.invoke(uiState.value.email, uiState.value.password)) {
                is ResultCustomer.Success -> {
                    val resultSaveTokenAndRefreshLocal =
                        saveTokenAndRefreshUseCase.invoke(result.data.first, "")

                    if (resultSaveTokenAndRefreshLocal is ResultCustomer.Error) {
                        updateState {
                            it.copy(
                                formState = UiState.Error(
                                    message = "Error al guardar tokens"
                                )
                            )
                        }
                        return@launch
                    }

                    appStore.setUser(
                        user = null,
                        account = result.data.second,
                    )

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
}