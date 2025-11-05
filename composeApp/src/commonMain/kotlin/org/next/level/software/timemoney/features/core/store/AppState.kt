package org.next.level.software.timemoney.features.core.store

import org.next.level.software.timemoney.features.auth.domain.model.Account
import org.next.level.software.timemoney.features.user.domain.model.User

data class AppState(
    val user: User? = null,
    val account: Account? = null,
    val token: String? = null,
    val isAuthenticated: Boolean = false,

    val isDarkTheme: Boolean = false,
    val language: String = "es",
)