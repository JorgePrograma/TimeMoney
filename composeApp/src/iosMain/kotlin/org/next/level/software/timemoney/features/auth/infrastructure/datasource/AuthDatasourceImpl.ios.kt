package org.next.level.software.timemoney.features.auth.infrastructure.datasource

import org.next.level.software.timemoney.features.auth.infrastructure.dto.UserModel
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer


actual class AuthDatasourceImpl  actual constructor() : AuthDatasource {
    actual override suspend fun login(
        username: String, password: String
    ): ResultCustomer<UserModel, DataError> {
        TODO("Not yet implemented")
    }

    actual override suspend fun logout(token: String): ResultCustomer<Boolean, DataError> {
        TODO("Not yet implemented")
    }

    actual override suspend fun register(
        email: String,
        password: String
    ): ResultCustomer<UserModel, DataError> {
        TODO("Not yet implemented")
    }
}