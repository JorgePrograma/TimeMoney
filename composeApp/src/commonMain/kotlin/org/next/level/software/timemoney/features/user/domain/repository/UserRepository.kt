package org.next.level.software.timemoney.features.user.domain.repository

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.user.domain.model.User
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest

interface UserRepository {
    suspend fun saveUser(userRequest: UserRequest): ResultCustomer<User, DataError>
    suspend fun getUserById(id: String): ResultCustomer<User?, DataError>
    suspend fun updateUserById(user: User): ResultCustomer<Boolean, DataError>
    suspend fun deleteUserById(userId: String): ResultCustomer<Boolean, DataError>
}