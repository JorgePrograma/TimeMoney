package org.next.level.software.timemoney.features.user.presentation.screen.profile.state

sealed class ProfileUiEvent {
    data object RefreshProfile : ProfileUiEvent()
    data object EditProfileClicked : ProfileUiEvent()
    data object LogoutClicked : ProfileUiEvent()
    data object BackClicked : ProfileUiEvent()
    data object ErrorDismissed : ProfileUiEvent()
}
