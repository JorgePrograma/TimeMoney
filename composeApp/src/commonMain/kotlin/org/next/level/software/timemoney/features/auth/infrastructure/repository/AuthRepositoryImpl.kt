package org.next.level.software.timemoney.features.auth.infrastructure.repository

import org.next.level.software.timemoney.features.auth.domain.model.Account
import org.next.level.software.timemoney.features.auth.domain.repository.AuthRepository
import org.next.level.software.timemoney.features.auth.infrastructure.datasource.AuthDatasource
import org.next.level.software.timemoney.features.auth.infrastructure.mapper.AccountMapper
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

class AuthRepositoryImpl(
    private val authDatasource: AuthDatasource, private val accountMapper: AccountMapper
) : AuthRepository {

    override suspend fun login(
        username: String, password: String
    ): ResultCustomer<Pair<String, Account>, DataError> {

        return when (val response = authDatasource.login(username, password)) {
            is ResultCustomer.Success -> {
                val userModel = response.data
                val account = accountMapper.mapToDomain(userModel)
                ResultCustomer.Success(Pair(userModel.idToken, account))
            }

            is ResultCustomer.Error -> {
                ResultCustomer.Error(response.error)
            }
        }
    }

    override suspend fun logout(token: String): ResultCustomer<Boolean, DataError> =
        authDatasource.logout(token)

    override suspend fun register(
        email: String, password: String
    ): ResultCustomer<Pair<String, Account>, DataError> {
        return when (val response = authDatasource.register(email, password)) {
            is ResultCustomer.Success -> {
                val userModel = response.data
                val account = accountMapper.mapToDomain(userModel)
                ResultCustomer.Success(Pair(userModel.idToken, account))
            }

            is ResultCustomer.Error -> {
                ResultCustomer.Error(response.error)
            }
        }
    }
}