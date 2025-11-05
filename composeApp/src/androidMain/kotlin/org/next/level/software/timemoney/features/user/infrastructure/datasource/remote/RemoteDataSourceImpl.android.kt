package org.next.level.software.timemoney.features.user.infrastructure.datasource.remote

import com.google.firebase.firestore.FirebaseFirestore
import io.github.aakira.napier.Napier
import kotlinx.coroutines.tasks.await
import org.next.level.software.timemoney.features.auth.domain.request.UserRequest
import org.next.level.software.timemoney.features.core.common.utils.DateUtils
import org.next.level.software.timemoney.features.core.common.utils.safeCall
import org.next.level.software.timemoney.features.core.domain.DataError
import org.next.level.software.timemoney.features.core.domain.ResultCustomer
import org.next.level.software.timemoney.features.user.infrastructure.datasource.UserDataSource
import org.next.level.software.timemoney.features.user.infrastructure.dto.UserDto

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
actual class UserRemoteDataSourceImpl actual constructor() : UserDataSource {

    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val usersCollection = firestore.collection("users")

    actual override suspend fun saveUser(userRequest: UserRequest): ResultCustomer<UserDto, DataError> {
        return safeCall {
            Napier.i("Guardando usuario: ${userRequest.email}", tag = "RemoteDataSource")

            // Crear un documento con ID automático
            val docRef = usersCollection.document()
            val now = DateUtils.formatTimestampToIsoString(null)

            val userMap = hashMapOf(
                "id" to userRequest.id,
                "numberDocument" to userRequest.numberDocument,
                "typeDocument" to userRequest.typeDocument,
                "names" to userRequest.names,
                "lastName" to userRequest.lastName,
                "profileImageUrl" to userRequest.profileImageUrl,
                "email" to userRequest.email,
                "cellPhone" to userRequest.cellPhone,
                "address" to userRequest.address,
                "createdAt" to now,
                "updatedAt" to now
            )

            // Guardar el documento
            docRef.set(userMap).await()

            // Devolver el DTO creado
            UserDto(
                id = userRequest.id ?: "",
                numberDocument = userRequest.numberDocument,
                typeDocument = userRequest.typeDocument,
                names = userRequest.names,
                lastName = userRequest.lastName,
                profileImageUrl = userRequest.profileImageUrl,
                email = userRequest.email,
                cellPhone = userRequest.cellPhone,
                address = userRequest.address,
                createdAt = now,
                updatedAt = now
            )
        }
    }

    actual override suspend fun getUserById(id: String): ResultCustomer<UserDto?, DataError> {
        return safeCall {
            Napier.i("Buscando usuario con ID: $id", tag = "RemoteDataSource")

            val documentSnapshot = usersCollection.document(id).get().await()

            if (documentSnapshot.exists()) {
                val data = documentSnapshot.data

                if (data != null) {
                    UserDto(
                        id = documentSnapshot.id,
                        numberDocument = data["numberDocument"] as String,
                        typeDocument = data["typeDocument"] as String,
                        names = data["names"] as String,
                        lastName = data["lastName"] as String,
                        profileImageUrl = data["profileImageUrl"] as? String,
                        email = data["email"] as String,
                        cellPhone = data["cellPhone"] as String,
                        address = data["address"] as String,
                        createdAt = data["createdAt"] as String,
                        updatedAt = data["updatedAt"] as String
                    )
                } else {
                    null
                }
            } else {
                null
            }
        }
    }

    actual override suspend fun updateUserById(user: UserDto): ResultCustomer<Boolean, DataError> {
        return safeCall {
            Napier.i("Actualizando usuario con ID: ${user.id}", tag = "RemoteDataSource")

            val now = DateUtils.formatTimestampToIsoString(null)

            val userMap = hashMapOf(
                "numberDocument" to user.numberDocument,
                "typeDocument" to user.typeDocument,
                "names" to user.names,
                "lastName" to user.lastName,
                "profileImageUrl" to user.profileImageUrl,
                "email" to user.email,
                "cellPhone" to user.cellPhone,
                "address" to user.address,
                "updatedAt" to now
            )

            // Actualizar sólo los campos especificados
            usersCollection.document(user.id).update(userMap as Map<String, Any>).await()

            true
        }
    }

    actual override suspend fun deleteUserById(userId: String): ResultCustomer<Boolean, DataError> {
        return safeCall {
            Napier.i("Eliminando usuario con ID: $userId", tag = "RemoteDataSource")

            usersCollection.document(userId).delete().await()

            true
        }
    }

}
