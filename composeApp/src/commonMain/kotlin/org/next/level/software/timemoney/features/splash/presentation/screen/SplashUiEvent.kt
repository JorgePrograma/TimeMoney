package org.next.level.software.timemoney.features.splash.presentation.screen

sealed class SplashUiEvent {
    data object CheckInitialRoute : SplashUiEvent()
    data object NavigationHandled : SplashUiEvent()
}