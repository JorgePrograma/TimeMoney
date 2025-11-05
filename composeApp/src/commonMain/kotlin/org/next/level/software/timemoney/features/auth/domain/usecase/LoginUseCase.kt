package org.next.level.software.timemoney.features.auth.domain.usecase

import org.next.level.software.timemoney.features.auth.domain.model.Account
import org.next.level.software.timemoney.features.auth.domain.repository.AuthRepository
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

class LoginUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        username: String, password: String
    ): ResultCustomer<Pair<String, Account>, DataError> {
        return authRepository.login(username, password)
    }
}