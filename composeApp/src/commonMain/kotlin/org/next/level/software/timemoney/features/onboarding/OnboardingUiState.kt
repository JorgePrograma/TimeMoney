package org.next.level.software.timemoney.features.onboarding

import org.next.level.software.timemoney.features.core.presentation.UiState

data class OnboardingUiState(
    val currentPage: Int = 0,
    val totalPages: Int = 3,
    val navigationState: UiState<NavigationDestination> = UiState.Idle
)

sealed class NavigationDestination {
    data object Login : NavigationDestination()
}
