package org.next.level.software.timemoney.features.user.domain.usecase

import org.next.level.software.timemoney.features.user.domain.repository.UserRepository
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest

class SaveUserCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(request: UserRequest) = userRepository.saveUser(request)
}