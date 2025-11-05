package org.next.level.software.timemoney.features.core.infrastructure.repository.preferences

import org.next.level.software.timemoney.features.core.common.types.ThemeType
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.preferences.PreferencesStorageRepository
import org.next.level.software.timemoney.features.core.infrastructure.datasource.preferences.PreferencesStorageDatasource

class PreferencesStorageRepositoryImpl(
    private val preferencesStorageDatasource: PreferencesStorageDatasource
) : PreferencesStorageRepository {
    override suspend fun saveTheme(themeType: ThemeType): ResultCustomer<Unit, DataError> {
        return preferencesStorageDatasource.saveTheme(themeType)
    }

    override suspend fun getTheme(): ResultCustomer<String?, DataError> {
        return preferencesStorageDatasource.getTheme()
    }

    override suspend fun getOnboarding(): ResultCustomer<Boolean, DataError> {
        return preferencesStorageDatasource.getOnboarding()
    }

    override suspend fun saveOnboarding(state: Boolean): ResultCustomer<Unit, DataError> {
        return preferencesStorageDatasource.saveOnboarding(state)
    }


}