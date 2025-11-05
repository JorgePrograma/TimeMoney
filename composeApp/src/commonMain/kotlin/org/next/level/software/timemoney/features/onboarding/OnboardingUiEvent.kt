package org.next.level.software.timemoney.features.onboarding

sealed class OnboardingUiEvent {
    data object NextPage : OnboardingUiEvent()
    data object PreviousPage : OnboardingUiEvent()
    data object CompletedOnboarding : OnboardingUiEvent()
    data object SkipOnboarding : OnboardingUiEvent()
}