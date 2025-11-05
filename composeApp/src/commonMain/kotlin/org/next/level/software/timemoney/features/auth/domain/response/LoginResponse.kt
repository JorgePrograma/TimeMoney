package org.next.level.software.timemoney.features.auth.domain.response

import org.next.level.software.timemoney.features.auth.domain.model.Account
import org.next.level.software.timemoney.features.user.domain.model.User

data class LoginResponse(
    val user: User, val account: Account, val token: String, val tokenRefresh: String
)