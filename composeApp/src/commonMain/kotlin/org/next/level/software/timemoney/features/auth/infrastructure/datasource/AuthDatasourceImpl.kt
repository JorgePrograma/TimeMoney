package org.next.level.software.timemoney.features.auth.infrastructure.datasource

import org.next.level.software.timemoney.features.auth.infrastructure.dto.UserModel
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

expect class AuthDatasourceImpl() : AuthDatasource {

    override suspend fun login(
        username: String, password: String
    ): ResultCustomer<UserModel, DataError>

    override suspend fun logout(token: String): ResultCustomer<Boolean, DataError>

    override suspend fun register(
        email: String,
        password: String
    ): ResultCustomer<UserModel, DataError>

}
