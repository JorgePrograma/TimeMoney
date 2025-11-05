package org.next.level.software.timemoney.features.auth.domain.usecase

import io.github.aakira.napier.Napier
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest
import org.next.level.software.timemoney.features.auth.infrastructure.datasource.AuthDatasource
import org.next.level.software.timemoney.features.auth.infrastructure.dto.UserModel
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.user.infrastructure.datasource.UserDataSource

class RegisterUserUseCase(
    private val authDatasource: AuthDatasource, private val userDataSource: UserDataSource
) {
    suspend fun execute(
        email: String, password: String, userRequest: UserRequest
    ): ResultCustomer<UserModel, DataError> {

        val authResult = authDatasource.register(email, password)

        return when (authResult) {
            is ResultCustomer.Success -> {
                try {
                    val userRequestWithId = userRequest.copy(
                        id = authResult.data.uid
                    )

                    val firestoreResult = userDataSource.saveUser(userRequestWithId)

                    when (firestoreResult) {
                        is ResultCustomer.Success -> {
                            Napier.i(
                                "Usuario registrado exitosamente en Auth y Firestore",
                                tag = "RegisterUseCase"
                            )
                            authResult
                        }

                        is ResultCustomer.Error -> {
                            Napier.e(
                                "Error al guardar en Firestore: ${firestoreResult.error}",
                                tag = "RegisterUseCase"
                            )
                            ResultCustomer.Error(firestoreResult.error)
                        }
                    }
                } catch (e: Exception) {
                    Napier.e(
                        "Excepción al guardar en Firestore: ${e.message}", tag = "RegisterUseCase"
                    )
                    ResultCustomer.Error(DataError.Remote.SERVER)
                }
            }

            is ResultCustomer.Error -> {
                Napier.e(
                    "Error al registrar en Authentication: ${authResult.error}",
                    tag = "RegisterUseCase"
                )
                authResult
            }
        }
    }
}