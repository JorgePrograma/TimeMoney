package org.next.level.software.timemoney.features.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.features.onboarding.domain.usecases.onboarding.SaveOnboardingStatusUseCase

class OnboardingViewModel(
    private val saveOnboardingStatusUseCase: SaveOnboardingStatusUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    fun onEvent(event: OnboardingUiEvent) {
        when (event) {
            is OnboardingUiEvent.NextPage -> {
                nextPage()
            }

            is OnboardingUiEvent.PreviousPage -> {
                previousPage()
            }

            is OnboardingUiEvent.CompletedOnboarding -> {
                completeOnboarding()
            }

            is OnboardingUiEvent.SkipOnboarding -> {
                skipOnboarding()
            }
        }
    }

    private fun nextPage() {
        val currentPage = _uiState.value.currentPage
        val totalPages = _uiState.value.totalPages

        if (currentPage < totalPages - 1) {
            _uiState.update { it.copy(currentPage = currentPage + 1) }
        } else {
            // Si es la última página, completar onboarding
            completeOnboarding()
        }
    }

    private fun previousPage() {
        val currentPage = _uiState.value.currentPage

        if (currentPage > 0) {
            _uiState.update { it.copy(currentPage = currentPage - 1) }
        }
    }

    private fun completeOnboarding() {
        viewModelScope.launch {
            _uiState.update { it.copy(navigationState = UiState.Loading) }

            val result = saveOnboardingStatusUseCase.invoke(true)

            when (result) {
                is ResultCustomer.Success -> {
                    _uiState.update {
                        it.copy(navigationState = UiState.Success(NavigationDestination.Login))
                    }
                }

                is ResultCustomer.Error -> {

                }
            }
        }
    }

    private fun skipOnboarding() {
        viewModelScope.launch {
            _uiState.update { it.copy(navigationState = UiState.Loading) }

            saveOnboardingStatusUseCase.invoke(true)

            // Skip siempre va al home, incluso si hay error
            _uiState.update {
                it.copy(navigationState = UiState.Success(NavigationDestination.Login))
            }
        }
    }
}
