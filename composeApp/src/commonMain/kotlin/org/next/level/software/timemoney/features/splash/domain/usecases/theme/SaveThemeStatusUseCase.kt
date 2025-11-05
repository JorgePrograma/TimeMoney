package org.next.level.software.timemoney.features.splash.domain.usecases.theme

import org.next.level.software.timemoney.features.core.common.types.ThemeType
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.preferences.PreferencesStorageRepository

class SaveThemeStatusUseCase(private val preferencesStorageRepository: PreferencesStorageRepository) {
    suspend operator fun invoke(state: ThemeType): ResultCustomer<Unit, DataError> {
        return preferencesStorageRepository.saveTheme(state)
    }
}