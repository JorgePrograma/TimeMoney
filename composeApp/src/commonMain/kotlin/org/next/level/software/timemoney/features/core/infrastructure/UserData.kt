package org.next.level.software.timemoney.features.core.data

import kotlinx.serialization.Serializable

@Serializable
data class UserData(
    val idToken: String? = null,
    val uid: String? = null,
    val email: String? = null,
    val displayName: String? = null,
    val isLoggedIn: Boolean = false
)