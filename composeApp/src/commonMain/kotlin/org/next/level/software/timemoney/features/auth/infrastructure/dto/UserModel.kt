package org.next.level.software.timemoney.features.auth.infrastructure.dto

class UserModel(
    val uid: String,
    val email: String?,
    val displayName: String?,
    val phoneNumber: String?,
    val photoUrl: String?,
    val isEmailVerified: Boolean,
    val isAnonymous: Boolean,
    val providerId: String?,
    val creationTimestamp: Long?,
    val lastSignInTimestamp: Long?,
    val idToken: String
)