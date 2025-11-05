package org.next.level.software.timemoney.features.core.infrastructure.datasource.preferences

import com.russhwolf.settings.Settings
import org.next.level.software.timemoney.features.core.common.constants.PreferencesKey
import org.next.level.software.timemoney.features.core.common.types.ThemeType
import org.next.level.software.timemoney.features.core.common.utils.safeCall
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

class PreferencesStorageDatasourceImpl(private val settings: Settings) :
    PreferencesStorageDatasource {
    override suspend fun saveTheme(theme: ThemeType): ResultCustomer<Unit, DataError> {
        return safeCall {
            settings.putString(PreferencesKey.KEY_THEME, theme.name)
        }
    }

    override suspend fun getTheme(): ResultCustomer<String?, DataError> {
        return safeCall {
            settings.getStringOrNull(PreferencesKey.KEY_THEME)
        }
    }

    override suspend fun saveOnboarding(onboarding: Boolean): ResultCustomer<Unit, DataError> {
        return safeCall {
            settings.putBoolean(PreferencesKey.KEY_THEME, onboarding)
        }
    }

    override suspend fun getOnboarding(): ResultCustomer<Boolean, DataError> {
        return safeCall {
            settings.getBoolean(PreferencesKey.KEY_ONBOARDING, defaultValue = false)
        }
    }

    override suspend fun clearPreferences(): ResultCustomer<Unit, DataError> {
        return safeCall {
            settings.remove(PreferencesKey.KEY_THEME)
            settings.remove(PreferencesKey.KEY_ONBOARDING)
        }
    }


}