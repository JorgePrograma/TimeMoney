package org.next.level.software.timemoney.features.core.infrastructure.datasource.secure

import com.liftric.kvault.KVault
import org.next.level.software.timemoney.features.core.common.constants.PreferencesKey
import org.next.level.software.timemoney.features.core.common.utils.safeCall
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

class SecureStorageDatasourceImpl(private val vault: KVault) : SecureStorageDatasource {

    override suspend fun saveAccessToken(token: String): ResultCustomer<Unit, DataError> {
        return safeCall {
            vault.set(PreferencesKey.KEY_TOKEN, token)
        }
    }

    override suspend fun getAccessToken(): ResultCustomer<String?, DataError> {
        return safeCall {
            vault.string(PreferencesKey.KEY_TOKEN)
        }
    }

    override suspend fun saveRefreshToken(token: String): ResultCustomer<Unit, DataError> {
        return safeCall {
            vault.set(PreferencesKey.KEY_REFRESH_TOKEN, token)
        }
    }

    override suspend fun getRefreshToken(): ResultCustomer<String?, DataError> {
        return safeCall {
            vault.string(PreferencesKey.KEY_REFRESH_TOKEN)
        }
    }

    override suspend fun clearTokens(): ResultCustomer<Unit, DataError> {
        return safeCall {
            vault.deleteObject(PreferencesKey.KEY_TOKEN)
            vault.deleteObject(PreferencesKey.KEY_REFRESH_TOKEN)
        }
    }

}