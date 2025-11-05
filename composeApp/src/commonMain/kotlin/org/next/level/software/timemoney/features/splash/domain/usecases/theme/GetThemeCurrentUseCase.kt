package org.next.level.software.timemoney.features.splash.domain.usecases.theme

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.preferences.PreferencesStorageRepository

class GetThemeCurrentUseCase(private val preferencesStorageRepository: PreferencesStorageRepository) {
    suspend operator fun invoke(): ResultCustomer<String?, DataError> {
        return preferencesStorageRepository.getTheme()
    }
}