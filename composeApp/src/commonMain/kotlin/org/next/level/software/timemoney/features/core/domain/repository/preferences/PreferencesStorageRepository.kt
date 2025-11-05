package org.next.level.software.timemoney.features.core.domain.repository.preferences

import org.next.level.software.timemoney.features.core.common.types.ThemeType
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

interface PreferencesStorageRepository {

    suspend fun saveTheme(themeType: ThemeType): ResultCustomer<Unit, DataError>
    suspend fun getTheme(): ResultCustomer<String?, DataError>
    suspend fun getOnboarding(): ResultCustomer<Boolean, DataError>
    suspend fun saveOnboarding(state: Boolean): ResultCustomer<Unit, DataError>

}