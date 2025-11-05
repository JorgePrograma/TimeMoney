package org.next.level.software.timemoney.features.auth.domain.usecase

import org.next.level.software.timemoney.features.auth.domain.repository.AuthRepository
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

class LogoutUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(token: String): ResultCustomer<Boolean, DataError> {
        return authRepository.logout(token)
    }
}