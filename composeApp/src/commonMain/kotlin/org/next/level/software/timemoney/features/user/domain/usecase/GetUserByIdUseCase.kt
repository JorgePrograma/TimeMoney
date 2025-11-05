package org.next.level.software.timemoney.features.user.domain.usecase

import org.next.level.software.timemoney.features.user.domain.repository.UserRepository

class GetUserByIdUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(id: String) = userRepository.getUserById(id)
}