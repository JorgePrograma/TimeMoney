package org.next.level.software.timemoney.features.core.infrastructure.datasource.secure

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

interface SecureStorageDatasource {

    suspend fun saveAccessToken(token: String): ResultCustomer<Unit, DataError>
    suspend fun getAccessToken(): ResultCustomer<String?, DataError>

    suspend fun saveRefreshToken(token: String): ResultCustomer<Unit, DataError>
    suspend fun getRefreshToken(): ResultCustomer<String?, DataError>

    suspend fun clearTokens(): ResultCustomer<Unit, DataError>
}