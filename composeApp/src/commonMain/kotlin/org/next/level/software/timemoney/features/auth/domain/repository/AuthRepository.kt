package org.next.level.software.timemoney.features.auth.domain.repository

import org.next.level.software.timemoney.features.auth.domain.model.Account
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

interface AuthRepository {

    suspend fun login(
        username: String, password: String
    ): ResultCustomer<Pair<String, Account>, DataError>

    suspend fun logout(token: String): ResultCustomer<Boolean, DataError>

    suspend fun register(
        email: String,
        password: String
    ): ResultCustomer<Pair<String, Account>, DataError>
}