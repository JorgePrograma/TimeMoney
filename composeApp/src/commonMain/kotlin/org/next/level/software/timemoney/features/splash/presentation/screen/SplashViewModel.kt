package org.next.level.software.timemoney.features.splash.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.features.splash.domain.usecases.onboarding.GetOnboardingStatusUseCase
import org.next.level.software.timemoney.features.splash.domain.usecases.token.GetTokenUseCase

class SplashViewModel(
    private val getOnboardingStatusUseCase: GetOnboardingStatusUseCase,
    private val getTokenUseCase: GetTokenUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init {
        onEvent(SplashUiEvent.CheckInitialRoute)
    }

    fun onEvent(event: SplashUiEvent) {
        when (event) {
            is SplashUiEvent.CheckInitialRoute -> {
                checkInitialRoute()
            }

            is SplashUiEvent.NavigationHandled -> {
                _uiState.update { it.copy(navigationState = UiState.Idle) }
            }
        }
    }

    private fun checkInitialRoute() {
        viewModelScope.launch {
            _uiState.update { it.copy(navigationState = UiState.Loading) }

            // Opcional: delay para mostrar splash (2 segundos)
            delay(2000)

            try {
                // 1. Verificar si completó el onboarding
                val onboardingResult = getOnboardingStatusUseCase()

                when (onboardingResult) {
                    is ResultCustomer.Success -> {
                        val hasCompletedOnboarding = onboardingResult.data

                        if (!hasCompletedOnboarding) {
                            _uiState.update {
                                it.copy(
                                    navigationState = UiState.Success(
                                        NavigationDestination.Onboarding
                                    )
                                )
                            }
                            return@launch
                        }

                        // 2. Verificar si hay token de sesión
                        checkAuthToken()
                    }

                    is ResultCustomer.Error -> {
                        // Si hay error verificando onboarding, ir a onboarding por defecto
                        _uiState.update {
                            it.copy(
                                navigationState = UiState.Success(
                                    NavigationDestination.Onboarding
                                )
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                // En caso de excepción, ir al onboarding
                _uiState.update {
                    it.copy(
                        navigationState = UiState.Success(
                            NavigationDestination.Onboarding
                        )
                    )
                }
            }
        }
    }

    private suspend fun checkAuthToken() {
        val tokenResult = getTokenUseCase()

        when (tokenResult) {
            is ResultCustomer.Success -> {
                val token = tokenResult.data

                val destination = if (token.isNullOrEmpty()) {
                    NavigationDestination.Login
                } else {
                    NavigationDestination.Home
                }

                _uiState.update {
                    it.copy(navigationState = UiState.Success(destination))
                }
            }

            is ResultCustomer.Error -> {
                // Si hay error obteniendo el token, ir al login
                _uiState.update {
                    it.copy(
                        navigationState = UiState.Success(
                            NavigationDestination.Login
                        )
                    )
                }
            }
        }
    }

}