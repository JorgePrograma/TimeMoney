package org.next.level.software.timemoney.features.user.infrastructure.dto

class UserDto
    (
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