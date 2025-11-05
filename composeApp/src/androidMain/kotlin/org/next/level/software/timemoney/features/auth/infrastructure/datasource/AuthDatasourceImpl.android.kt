package org.next.level.software.timemoney.features.auth.infrastructure.datasource

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await
import org.next.level.software.timemoney.features.auth.infrastructure.dto.UserModel
import org.next.level.software.timemoney.features.auth.infrastructure.mapper.UserFirebaseMapper
import org.next.level.software.timemoney.features.core.common.utils.safeCall
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
actual class AuthDatasourceImpl actual constructor() : AuthDatasource {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val userMapper = UserFirebaseMapper()

    actual override suspend fun login(
        username: String, password: String
    ): ResultCustomer<UserModel, DataError> {
        return safeCall {
            val result = auth.signInWithEmailAndPassword(username, password).await()
            val user = result.user ?: throw Exception("Usuario no encontrado")
            val idToken = user.getIdToken(false).await().token ?: throw Exception("Token vacio")
            val userModel = userMapper.mapToModel(user, idToken)
            userModel
        }
    }

    actual override suspend fun logout(token: String): ResultCustomer<Boolean, DataError> {
        return safeCall {
            auth.signOut()
            true
        }
    }

    actual override suspend fun register(
        email: String, password: String
    ): ResultCustomer<UserModel, DataError> {
        return safeCall {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user ?: throw Exception("Error al crear usuario")
            val idToken = user.getIdToken(false).await().token ?: throw Exception("Token vacio")
            val userModel = userMapper.mapToModel(user, idToken)
            userModel
        }
    }
}