package org.next.level.software.timemoney.features.user.domain.model

data class User(
    val id: String,
    val numberDocument: String,
    val typeDocument: String,
    val names: String,
    val lastName: String,
    val profileImageUrl: String? = null,
    val email: String,
    val cellPhone: String,
    val address: String,
    val createdAt: String,
    val updatedAt: String,
)