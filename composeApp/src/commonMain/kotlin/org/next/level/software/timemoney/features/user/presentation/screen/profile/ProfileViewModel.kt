package org.next.level.software.timemoney.features.user.presentation.screen.profile

import androidx.lifecycle.viewModelScope
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.next.level.software.timemoney.features.core.common.viewmodel.BaseFormViewModel
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.toAuthMessage
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.features.core.store.AppStore
import org.next.level.software.timemoney.features.user.domain.usecase.GetUserByIdUseCase
import org.next.level.software.timemoney.features.user.presentation.screen.profile.state.ProfileUiEvent
import org.next.level.software.timemoney.features.user.presentation.screen.profile.state.ProfileUiState
import org.next.level.software.timemoney.navigation.AppScreens
import org.next.level.software.timemoney.navigation.Navigation

class ProfileViewModel(
    private val appStore: AppStore, private val getUserByIdUseCase: GetUserByIdUseCase
) : BaseFormViewModel<ProfileUiState>() {

    override val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        Napier.i("PerfilViewModel iniciado")

        // Observar cambios en el estado global
        viewModelScope.launch {
            appStore.state.collect { appState ->
                _uiState.update { currentState ->
                    currentState.copy(
                        user = appState.user,
                        account = appState.account,
                        isAuthenticated = appState.isAuthenticated,
                        // Actualizar automáticamente cuando cambie el estado global
                        uiState = if (appState.user != null) UiState.Success(Unit) else UiState.Idle
                    )
                }
            }
        }
    }

    fun onEvent(event: ProfileUiEvent) {
        when (event) {
            ProfileUiEvent.RefreshProfile -> refreshProfile()
            ProfileUiEvent.EditProfileClicked -> navigateToEditProfile()
            ProfileUiEvent.LogoutClicked -> logout()
            ProfileUiEvent.BackClicked -> navigateBack()
            ProfileUiEvent.ErrorDismissed -> dismissError()
        }
    }

    private fun refreshProfile() {
        val userId = appStore.state.value.user?.id ?: run {
            _uiState.update {
                it.copy(uiState = UiState.Error(message = "Usuario no autenticado"))
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isRefreshing = true, uiState = UiState.Loading) }

            when (val result = getUserByIdUseCase.invoke(userId)) {
                is ResultCustomer.Success -> {
                    Napier.i("Datos actualizados del usuario: ${result.data}")

                    // Actualizar el estado global con los datos frescos
                    result.data?.let { user ->
                        appStore.updateUser(user)
                    }

                    _uiState.update {
                        it.copy(
                            isRefreshing = false, uiState = UiState.Success(Unit)
                        )
                    }
                }

                is ResultCustomer.Error -> {
                    Napier.e("Error al refrescar perfil: ${result.error}")

                    _uiState.update {
                        it.copy(
                            isRefreshing = false,
                            uiState = UiState.Error(message = result.error.toAuthMessage())
                        )
                    }
                }
            }
        }
    }

    private fun logout() {
        viewModelScope.launch {
            try {
                // Limpiar el estado global
                appStore.clearUser()

                // Navegar al login
                Navigation.navigateTo(AppScreens.Login)

                Napier.i("Sesión cerrada exitosamente")
            } catch (e: Exception) {
                Napier.e("Error al cerrar sesión: ${e.message}")
                _uiState.update {
                    it.copy(uiState = UiState.Error(message = "Error al cerrar sesión"))
                }
            }
        }
    }

    private fun navigateToEditProfile() {
        // Navegar a la pantalla de edición de perfil
        Navigation.navigateTo(AppScreens.Dashboard)
    }

    private fun navigateBack() {
        Navigation.goBack()
    }

    private fun dismissError() {
        _uiState.update { it.copy(uiState = UiState.Idle) }
    }
}