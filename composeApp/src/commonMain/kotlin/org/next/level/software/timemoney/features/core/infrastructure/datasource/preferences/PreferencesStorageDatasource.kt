package org.next.level.software.timemoney.features.core.infrastructure.datasource.preferences

import org.next.level.software.timemoney.features.core.common.types.ThemeType
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

interface PreferencesStorageDatasource {

    suspend fun saveTheme(theme: ThemeType): ResultCustomer<Unit, DataError>
    suspend fun getTheme(): ResultCustomer<String?, DataError>

    suspend fun saveOnboarding(onboarding: Boolean): ResultCustomer<Unit, DataError>
    suspend fun getOnboarding(): ResultCustomer<Boolean, DataError>

    suspend fun clearPreferences(): ResultCustomer<Unit, DataError>
}