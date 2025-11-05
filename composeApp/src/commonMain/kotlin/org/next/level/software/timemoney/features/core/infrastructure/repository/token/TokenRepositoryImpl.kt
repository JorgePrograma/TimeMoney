package org.next.level.software.timemoney.features.core.infrastructure.repository.token

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.token.TokenRepository
import org.next.level.software.timemoney.features.core.infrastructure.datasource.secure.SecureStorageDatasource

class TokenRepositoryImpl(private val secureStorageDatasource: SecureStorageDatasource) :
    TokenRepository {
    override suspend fun saveToken(token: String): ResultCustomer<Unit, DataError> {
        return secureStorageDatasource.saveAccessToken(token)
    }

    override suspend fun saveRefreshToken(token: String): ResultCustomer<Unit, DataError> {
        return secureStorageDatasource.saveRefreshToken(token)
    }

    override suspend fun getToken(): ResultCustomer<String?, DataError> {
        return secureStorageDatasource.getAccessToken()
    }

    override suspend fun getRefreshToken(): ResultCustomer<String?, DataError> {
        return secureStorageDatasource.getRefreshToken()
    }
}