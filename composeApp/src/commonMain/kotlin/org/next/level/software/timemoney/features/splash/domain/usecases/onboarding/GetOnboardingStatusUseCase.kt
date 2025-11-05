package org.next.level.software.timemoney.features.splash.domain.usecases.onboarding

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.core.domain.repository.preferences.PreferencesStorageRepository

class GetOnboardingStatusUseCase(private val preferencesStorageRepository: PreferencesStorageRepository) {
    suspend operator fun invoke(): ResultCustomer<Boolean, DataError> {
        return preferencesStorageRepository.getOnboarding()
    }
}