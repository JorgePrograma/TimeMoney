package org.next.level.software.timemoney.features.auth.domain.request

data class UserRequest(
    val id: String? = null,
    val numberDocument: String,
    val typeDocument: String,
    val names: String,
    val lastName: String,
    val profileImageUrl: String? = null,
    val email: String,
    val cellPhone: String,
    val address: String,
)