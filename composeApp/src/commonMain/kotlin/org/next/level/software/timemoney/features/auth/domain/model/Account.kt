package org.next.level.software.timemoney.features.auth.domain.model

data class Account(
    val id : String,
    val userName : String,
    val password : String,
    val isVerified : Boolean,
    val createdAt : String,
    val updatedAt : String,
)


