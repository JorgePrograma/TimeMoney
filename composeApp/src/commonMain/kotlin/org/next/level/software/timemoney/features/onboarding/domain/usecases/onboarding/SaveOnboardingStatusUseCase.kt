package org.next.level.software.timemoney.features.onboarding.domain.usecases.onboarding

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.preferences.PreferencesStorageRepository

class SaveOnboardingStatusUseCase(private val preferencesStorageRepository: PreferencesStorageRepository) {
    suspend operator fun invoke(state: Boolean): ResultCustomer<Unit, DataError> {
        return preferencesStorageRepository.saveOnboarding(state)
    }
}