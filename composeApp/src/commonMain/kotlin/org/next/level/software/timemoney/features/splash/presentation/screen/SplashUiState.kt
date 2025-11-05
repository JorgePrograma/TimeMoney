package org.next.level.software.timemoney.features.splash.presentation.screen

import org.next.level.software.timemoney.features.core.presentation.UiState

sealed class NavigationDestination {
    data object Onboarding : NavigationDestination()
    data object Login : NavigationDestination()
    data object Home : NavigationDestination()
}

data class SplashUiState(
    val navigationState: UiState<NavigationDestination> = UiState.Loading
)

