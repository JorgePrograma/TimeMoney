package org.next.level.software.timemoney.features.auth.infrastructure.mapper

import org.next.level.software.timemoney.features.auth.domain.model.Account
import org.next.level.software.timemoney.features.auth.infrastructure.dto.UserModel
import org.next.level.software.timemoney.features.core.common.utils.DateUtils

class AccountMapper {
    fun mapToDomain(userModel: UserModel): Account {
        return Account(
            id = userModel.uid,
            userName = userModel.email ?: "",
            isVerified = userModel.isEmailVerified,
            createdAt = DateUtils.formatTimestampToIsoString(userModel.creationTimestamp),
            updatedAt = DateUtils.formatTimestampToIsoString(userModel.lastSignInTimestamp),
            password = ""
        )
    }
}