package org.next.level.software.timemoney.features.user.infrastructure.repository

import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.user.domain.model.User
import org.next.level.software.timemoney.features.user.domain.repository.UserRepository
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest
import org.next.level.software.timemoney.features.user.infrastructure.datasource.UserDataSource
import org.next.level.software.timemoney.features.user.infrastructure.mapper.UserMapper

class UserRepositoryImpl(
    private val userDataSource: UserDataSource, private val userMapper: UserMapper
) : UserRepository {
    override suspend fun saveUser(userRequest: UserRequest): ResultCustomer<User, DataError> {
        return when (val response = userDataSource.saveUser(userRequest)) {

            is ResultCustomer.Success -> {
                val user = userMapper.mapUserToDomain(response.data)
                ResultCustomer.Success(user)
            }
            is ResultCustomer.Error -> ResultCustomer.Error(response.error)
        }
    }

    override suspend fun getUserById(id: String): ResultCustomer<User?, DataError> {
        return when (val response = userDataSource.getUserById(id)) {
            is ResultCustomer.Success -> {
                val userDto = response.data
                if (userDto == null) {
                    ResultCustomer.Success(null)
                } else {
                    val domainUser = userMapper.mapUserToDomain(userDto)
                    ResultCustomer.Success(domainUser)
                }
            }

            is ResultCustomer.Error -> ResultCustomer.Error(response.error)
        }
    }

    override suspend fun updateUserById(user: User): ResultCustomer<Boolean, DataError> {
        val userDto = userMapper.mapUserToModel(user)
        return userDataSource.updateUserById(userDto)
    }

    override suspend fun deleteUserById(userId: String): ResultCustomer<Boolean, DataError> =
        userDataSource.deleteUserById(userId)
}