package org.next.level.software.timemoney.features.auth.infrastructure.mapper

import com.google.firebase.auth.FirebaseUser
import org.next.level.software.timemoney.features.auth.infrastructure.dto.UserModel

class UserFirebaseMapper {
    fun mapToModel(user: FirebaseUser, idToken: String): UserModel {
        val providerId =
            if (user.providerData.isNotEmpty()) user.providerData[0].providerId else null

        return UserModel(
            uid = user.uid,
            email = user.email,
            displayName = user.displayName,
            phoneNumber = user.phoneNumber,
            photoUrl = user.photoUrl?.toString(),
            isEmailVerified = user.isEmailVerified,
            isAnonymous = user.isAnonymous,
            providerId = providerId,
            creationTimestamp = user.metadata?.creationTimestamp,
            lastSignInTimestamp = user.metadata?.lastSignInTimestamp,
            idToken = idToken
        )
    }
}