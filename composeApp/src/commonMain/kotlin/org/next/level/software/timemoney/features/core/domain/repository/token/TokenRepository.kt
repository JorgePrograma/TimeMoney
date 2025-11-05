package org.next.level.software.timemoney.features.core.domain.repository.token

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

interface TokenRepository {
    suspend fun saveToken(token: String): ResultCustomer<Unit, DataError>
    suspend fun saveRefreshToken(token: String): ResultCustomer<Unit, DataError>
    suspend fun getToken(): ResultCustomer<String?, DataError>
    suspend fun getRefreshToken(): ResultCustomer<String?, DataError>
}