package org.next.level.software.timemoney.features.user.presentation.screen.profile.state

import org.next.level.software.timemoney.features.auth.domain.model.Account
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.features.user.domain.model.User
data class ProfileUiState(
    val user: User? = null,
    val account: Account? = null,
    val isAuthenticated: Boolean = false,
    val isRefreshing: Boolean = false,
    val uiState: UiState<Unit> = UiState.Idle
) {
    // Propiedades computadas para facilitar el acceso
    val userName: String get() = user?.names ?: "Usuario"
    val userEmail: String get() = user?.email ?: "No disponible"
    val accountBalance: String get() = account?.userName ?: "No disponible"
    val isAccountVerified: Boolean get() = account?.isVerified ?: false
}