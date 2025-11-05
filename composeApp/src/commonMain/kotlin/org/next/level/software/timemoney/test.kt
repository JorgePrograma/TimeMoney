// ===============================
// CORE/COMMON - Utilities
// ===============================
/*
// core/common/utils/DateUtils.kt
package com.myproject.core.common.utils

import kotlinx.datetime.*

object DateUtils {
    fun now(): LocalDateTime = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())

    fun formatDate(date: LocalDateTime, pattern: String = "yyyy-MM-dd"): String {
        return when (pattern) {
            "yyyy-MM-dd" -> "${date.year}-${date.monthNumber.toString().padStart(2, '0')}-${date.dayOfMonth.toString().padStart(2, '0')}"
            "dd/MM/yyyy" -> "${date.dayOfMonth.toString().padStart(2, '0')}/${date.monthNumber.toString().padStart(2, '0')}/${date.year}"
            else -> date.toString()
        }
    }

    fun parseTimestamp(timestamp: Long): LocalDateTime {
        return Instant.fromEpochMilliseconds(timestamp)
            .toLocalDateTime(TimeZone.currentSystemDefault())
    }

    fun toTimestamp(date: LocalDateTime): Long {
        return date.toInstant(TimeZone.currentSystemDefault()).toEpochMilliseconds()
    }
}

// core/common/utils/ValidationUtils.kt
package com.myproject.core.common.utils

object ValidationUtils {
    fun isValidEmail(email: String): Boolean {
        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
        return email.matches(emailRegex)
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 8 &&
                password.any { it.isUpperCase() } &&
                password.any { it.isLowerCase() } &&
                password.any { it.isDigit() }
    }

    fun isValidName(name: String): Boolean {
        return name.trim().length >= 2 && name.all { it.isLetter() || it.isWhitespace() }
    }
}

// core/common/extensions/StringExtensions.kt
package com.myproject.core.common.extensions

fun String.isValidEmail(): Boolean =
    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex().matches(this)

fun String.capitalizeWords(): String =
    split(" ").joinToString(" ") { it.lowercase().replaceFirstChar { char -> char.uppercase() } }

fun String.toSafeInt(defaultValue: Int = 0): Int = toIntOrNull() ?: defaultValue

fun String.truncate(maxLength: Int): String =
    if (length <= maxLength) this else "${take(maxLength - 3)}..."

// core/common/extensions/FlowExtensions.kt
package com.myproject.core.common.extensions

import kotlinx.coroutines.flow.*
import kotlinx.coroutines.delay

fun <T> Flow<T>.throttleLatest(periodMs: Long): Flow<T> = flow {
    var lastEmissionTime = 0L
    collect { value ->
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastEmissionTime >= periodMs) {
            lastEmissionTime = currentTime
            emit(value)
        }
    }
}

fun <T> Flow<T>.retryWithExponentialBackoff(
    maxRetries: Int = 3,
    initialDelayMs: Long = 1000
): Flow<T> = retryWhen { cause, attempt ->
    if (attempt < maxRetries) {
        delay(initialDelayMs * (1L shl attempt.toInt()))
        true
    } else {
        false
    }
}

// ===============================
// CORE/NETWORK
// ===============================

// core/network/NetworkResult.kt
package com.myproject.core.network

sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val exception: Throwable) : NetworkResult<Nothing>()
    object Loading : NetworkResult<Nothing>()
}

inline fun <T> NetworkResult<T>.onSuccess(action: (value: T) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Success) action(data)
    return this
}

inline fun <T> NetworkResult<T>.onError(action: (exception: Throwable) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Error) action(exception)
    return this
}

// core/network/client/HttpClientFactory.kt
package com.myproject.core.network.client

import io.ktor.client.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.auth.*
import io.ktor.client.plugins.auth.providers.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

expect class HttpClientFactory() {
    fun create(): HttpClient
}

fun createHttpClient(): HttpClient {
    return HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
                encodeDefaults = true
            })
        }

        install(Logging) {
            level = LogLevel.INFO
        }

        install(HttpTimeout) {
            requestTimeoutMillis = 30000
            connectTimeoutMillis = 30000
            socketTimeoutMillis = 30000
        }

        install(Auth) {
            bearer {
                loadTokens {
                    // Load from secure storage
                    null
                }
            }
        }

        defaultRequest {
            url("https://api.myproject.com/")
        }
    }
}

// core/network/dto/BaseResponse.kt
package com.myproject.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class BaseResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val message: String? = null,
    val code: Int? = null
)

@Serializable
data class PaginatedResponse<T>(
    val items: List<T>,
    val totalCount: Int,
    val page: Int,
    val pageSize: Int,
    val hasMore: Boolean
)

@Serializable
data class ErrorResponse(
    val error: String,
    val message: String,
    val code: Int,
    val details: Map<String, String>? = null
)

// ===============================
// CORE/DATABASE
// ===============================

// core/database/entities/UserEntity.kt
package com.myproject.core.database.entities

import kotlinx.serialization.Serializable

@Serializable
data class UserEntity(
    val id: String,
    val email: String,
    val name: String,
    val avatarUrl: String? = null,
    val isEmailVerified: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long,
    val lastModified: Long = System.currentTimeMillis(),
    val isDeleted: Boolean = false
)

// core/database/entities/SyncStateEntity.kt
package com.myproject.core.database.entities

import kotlinx.serialization.Serializable

@Serializable
data class SyncStateEntity(
    val id: String,
    val entityType: String,
    val entityId: String,
    val operation: SyncOperation,
    val timestamp: Long,
    val retryCount: Int = 0,
    val lastAttempt: Long? = null,
    val isCompleted: Boolean = false
)

enum class SyncOperation {
    CREATE, UPDATE, DELETE
}

// core/database/dao/BaseDao.kt
package com.myproject.core.database.dao

import kotlinx.coroutines.flow.Flow

interface BaseDao<T> {
    suspend fun insert(entity: T): Long
    suspend fun update(entity: T)
    suspend fun delete(entity: T)
    suspend fun getById(id: String): T?
    fun observeById(id: String): Flow<T?>
    suspend fun getAll(): List<T>
    fun observeAll(): Flow<List<T>>
}

// core/database/dao/UserDao.kt
package com.myproject.core.database.dao

import com.myproject.core.database.entities.UserEntity
import kotlinx.coroutines.flow.Flow

interface UserDao : BaseDao<UserEntity> {
    suspend fun getCurrentUser(): UserEntity?
    fun observeCurrentUser(): Flow<UserEntity?>
    suspend fun getUserByEmail(email: String): UserEntity?
    suspend fun deleteAll()
    suspend fun markAsDeleted(userId: String)
    fun observeActiveUsers(): Flow<List<UserEntity>>
}

// core/database/DatabaseDriverFactory.kt
package com.myproject.core.database

import app.cash.sqldelight.db.SqlDriver

expect class DatabaseDriverFactory {
    fun createDriver(): SqlDriver
}

// core/database/Database.kt
package com.myproject.core.database

expect class AppDatabase {
    val userDao: UserDao
    val syncDao: SyncDao
}

expect fun createDatabase(driverFactory: DatabaseDriverFactory): AppDatabase

// ===============================
// CORE/DOMAIN
// ===============================

// core/domain/dto/DomainResult.kt
package com.myproject.core.domain.dto

sealed class DomainResult<out T> {
    data class Success<T>(val data: T) : DomainResult<T>()
    data class Error(val exception: DomainException) : DomainResult<Nothing>()
    object Loading : DomainResult<Nothing>()
}

// Extension functions
inline fun <T> DomainResult<T>.onSuccess(action: (value: T) -> Unit): DomainResult<T> {
    if (this is DomainResult.Success) action(data)
    return this
}

inline fun <T> DomainResult<T>.onError(action: (exception: DomainException) -> Unit): DomainResult<T> {
    if (this is DomainResult.Error) action(exception)
    return this
}

fun <T> DomainResult<T>.getOrNull(): T? = when (this) {
    is DomainResult.Success -> data
    else -> null
}

// core/domain/dto/DomainException.kt
package com.myproject.core.domain.dto

sealed class DomainException(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class NetworkException(message: String = "Network error", cause: Throwable? = null) : DomainException(message, cause)
    class ValidationException(message: String = "Validation error") : DomainException(message)
    class AuthenticationException(message: String = "Authentication failed") : DomainException(message)
    class NotFoundException(message: String = "Resource not found") : DomainException(message)
    class ServerException(message: String = "Server error", cause: Throwable? = null) : DomainException(message, cause)
    class UnknownException(message: String = "Unknown error", cause: Throwable? = null) : DomainException(message, cause)
}

// core/domain/usecase/BaseUseCase.kt
package com.myproject.core.domain.usecase

import com.myproject.core.domain.dto.DomainResult
import com.myproject.core.domain.dto.DomainException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

abstract class BaseUseCase<in P, R>(
    private val coroutineDispatcher: CoroutineDispatcher = Dispatchers.Default
) {
    suspend operator fun invoke(parameters: P): DomainResult<R> {
        return try {
            withContext(coroutineDispatcher) {
                execute(parameters).let { result ->
                    DomainResult.Success(result)
                }
            }
        } catch (exception: DomainException) {
            DomainResult.Error(exception)
        } catch (exception: Exception) {
            DomainResult.Error(DomainException.UnknownException(exception.message ?: "Unknown error", exception))
        }
    }

    protected abstract suspend fun execute(parameters: P): R
}

// ===============================
// FEATURE/AUTH/DOMAIN
// ===============================

// feature/auth/domain/dto/User.kt
package com.myproject.feature.auth.domain.dto

data class User(
    val id: String,
    val email: String,
    val name: String,
    val avatarUrl: String? = null,
    val isEmailVerified: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
) {
    companion object {
        fun empty() = User(
            id = "",
            email = "",
            name = "",
            createdAt = 0L,
            updatedAt = 0L
        )
    }
}

// feature/auth/domain/repository/AuthRepository.kt
package com.myproject.feature.auth.domain.repository

import com.myproject.feature.auth.domain.dto.User
import com.myproject.core.domain.dto.DomainResult
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(email: String, password: String): DomainResult<User>
    suspend fun register(email: String, password: String, name: String): DomainResult<User>
    suspend fun logout(): DomainResult<Unit>
    suspend fun getCurrentUser(): User?
    fun observeCurrentUser(): Flow<User?>
    suspend fun refreshToken(): DomainResult<String>
    suspend fun forgotPassword(email: String): DomainResult<Unit>
    suspend fun verifyEmail(token: String): DomainResult<Unit>
}

// feature/auth/domain/usecase/LoginUseCase.kt
package com.myproject.feature.auth.domain.usecase

import com.myproject.core.domain.usecase.BaseUseCase
import com.myproject.core.common.utils.ValidationUtils
import com.myproject.core.domain.dto.DomainException
import com.myproject.feature.auth.domain.dto.User
import com.myproject.feature.auth.domain.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository
) : BaseUseCase<LoginUseCase.Params, User>() {

    data class Params(
        val email: String,
        val password: String
    )

    override suspend fun execute(parameters: Params): User {
        // Validate input
        if (!ValidationUtils.isValidEmail(parameters.email)) {
            throw DomainException.ValidationException("Invalid email format")
        }

        if (parameters.password.isBlank()) {
            throw DomainException.ValidationException("Password cannot be empty")
        }

        // Execute login
        return when (val result = authRepository.login(parameters.email, parameters.password)) {
            is DomainResult.Success -> result.data
            is DomainResult.Error -> throw result.exception
            is DomainResult.Loading -> throw DomainException.UnknownException("Unexpected loading state")
        }
    }
}

// feature/auth/domain/usecase/RegisterUseCase.kt
package com.myproject.feature.auth.domain.usecase

import com.myproject.core.domain.usecase.BaseUseCase
import com.myproject.core.common.utils.ValidationUtils
import com.myproject.core.domain.dto.DomainException
import com.myproject.feature.auth.domain.dto.User
import com.myproject.feature.auth.domain.repository.AuthRepository

class RegisterUseCase(
    private val authRepository: AuthRepository
) : BaseUseCase<RegisterUseCase.Params, User>() {

    data class Params(
        val email: String,
        val password: String,
        val name: String
    )

    override suspend fun execute(parameters: Params): User {
        // Validate input
        if (!ValidationUtils.isValidEmail(parameters.email)) {
            throw DomainException.ValidationException("Invalid email format")
        }

        if (!ValidationUtils.isValidPassword(parameters.password)) {
            throw DomainException.ValidationException("Password must be at least 8 characters with uppercase, lowercase and number")
        }

        if (!ValidationUtils.isValidName(parameters.name)) {
            throw DomainException.ValidationException("Name must be at least 2 characters and contain only letters")
        }

        // Execute registration
        return when (val result = authRepository.register(parameters.email, parameters.password, parameters.name)) {
            is DomainResult.Success -> result.data
            is DomainResult.Error -> throw result.exception
            is DomainResult.Loading -> throw DomainException.UnknownException("Unexpected loading state")
        }
    }
}

// ===============================
// FEATURE/AUTH/DATA
// ===============================

// feature/auth/data/dto/LoginRequest.kt
package com.myproject.feature.auth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val email: String,
    val password: String,
    val deviceId: String? = null
)

@Serializable
data class RegisterRequest(
    val email: String,
    val password: String,
    val name: String,
    val deviceId: String? = null
)

// feature/auth/data/dto/LoginResponse.kt
package com.myproject.feature.auth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val user: UserDto,
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long
)

@Serializable
data class UserDto(
    val id: String,
    val email: String,
    val name: String,
    val avatarUrl: String? = null,
    val isEmailVerified: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)

// feature/auth/data/mapper/AuthMapper.kt
package com.myproject.feature.auth.data.mapper

import com.myproject.feature.auth.data.dto.UserDto
import com.myproject.feature.auth.domain.dto.User
import com.myproject.core.database.entities.UserEntity

fun UserDto.toDomainModel(): User = User(
    id = id,
    email = email,
    name = name,
    avatarUrl = avatarUrl,
    isEmailVerified = isEmailVerified,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun UserDto.toEntity(): UserEntity = UserEntity(
    id = id,
    email = email,
    name = name,
    avatarUrl = avatarUrl,
    isEmailVerified = isEmailVerified,
    createdAt = createdAt,
    updatedAt = updatedAt,
    lastModified = System.currentTimeMillis()
)

fun UserEntity.toDomainModel(): User = User(
    id = id,
    email = email,
    name = name,
    avatarUrl = avatarUrl,
    isEmailVerified = isEmailVerified,
    createdAt = createdAt,
    updatedAt = updatedAt
)

// feature/auth/data/datasource/remote/AuthRemoteDataSource.kt
package com.myproject.feature.auth.data.datasource.remote

import com.myproject.feature.auth.data.dto.*

interface AuthRemoteDataSource {
    suspend fun login(request: LoginRequest): LoginResponse
    suspend fun register(request: RegisterRequest): LoginResponse
    suspend fun logout(token: String)
    suspend fun refreshToken(refreshToken: String): LoginResponse
    suspend fun forgotPassword(email: String)
    suspend fun verifyEmail(token: String)
}

// feature/auth/data/datasource/remote/AuthRemoteDataSourceImpl.kt
package com.myproject.feature.auth.data.datasource.remote

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*
import com.myproject.feature.auth.data.dto.*
import com.myproject.core.network.dto.BaseResponse

class AuthRemoteDataSourceImpl(
    private val httpClient: HttpClient
) : AuthRemoteDataSource {

    override suspend fun login(request: LoginRequest): LoginResponse {
        val response: BaseResponse<LoginResponse> = httpClient.post("auth/login") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()

        return response.data ?: throw Exception(response.message ?: "Login failed")
    }

    override suspend fun register(request: RegisterRequest): LoginResponse {
        val response: BaseResponse<LoginResponse> = httpClient.post("auth/register") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()

        return response.data ?: throw Exception(response.message ?: "Registration failed")
    }

    override suspend fun logout(token: String) {
        httpClient.post("auth/logout") {
            bearerAuth(token)
        }
    }

    override suspend fun refreshToken(refreshToken: String): LoginResponse {
        val response: BaseResponse<LoginResponse> = httpClient.post("auth/refresh") {
            contentType(ContentType.Application.Json)
            setBody(mapOf("refreshToken" to refreshToken))
        }.body()

        return response.data ?: throw Exception(response.message ?: "Token refresh failed")
    }

    override suspend fun forgotPassword(email: String) {
        httpClient.post("auth/forgot-password") {
            contentType(ContentType.Application.Json)
            setBody(mapOf("email" to email))
        }
    }

    override suspend fun verifyEmail(token: String) {
        httpClient.post("auth/verify-email") {
            contentType(ContentType.Application.Json)
            setBody(mapOf("token" to token))
        }
    }
}

// feature/auth/data/datasource/local/AuthLocalDataSource.kt
package com.myproject.feature.auth.data.datasource.local

import com.myproject.core.database.entities.UserEntity
import kotlinx.coroutines.flow.Flow

interface AuthLocalDataSource {
    suspend fun saveUser(user: UserEntity)
    suspend fun getCurrentUser(): UserEntity?
    fun observeCurrentUser(): Flow<UserEntity?>
    suspend fun clearUser()
    suspend fun updateUser(user: UserEntity)
}

// feature/auth/data/datasource/local/AuthLocalDataSourceImpl.kt
package com.myproject.feature.auth.data.datasource.local

import com.myproject.core.database.dao.UserDao
import com.myproject.core.database.entities.UserEntity
import kotlinx.coroutines.flow.Flow

class AuthLocalDataSourceImpl(
    private val userDao: UserDao
) : AuthLocalDataSource {

    override suspend fun saveUser(user: UserEntity) {
        userDao.insert(user)
    }

    override suspend fun getCurrentUser(): UserEntity? {
        return userDao.getCurrentUser()
    }

    override fun observeCurrentUser(): Flow<UserEntity?> {
        return userDao.observeCurrentUser()
    }

    override suspend fun clearUser() {
        userDao.deleteAll()
    }

    override suspend fun updateUser(user: UserEntity) {
        userDao.update(user)
    }
}

// feature/auth/data/repository/AuthRepositoryImpl.kt
package com.myproject.feature.auth.data.repository

import com.myproject.feature.auth.domain.repository.AuthRepository
import com.myproject.feature.auth.domain.dto.User
import com.myproject.feature.auth.data.datasource.remote.AuthRemoteDataSource
import com.myproject.feature.auth.data.datasource.local.AuthLocalDataSource
import com.myproject.feature.auth.data.dto.LoginRequest
import com.myproject.feature.auth.data.dto.RegisterRequest
import com.myproject.feature.auth.data.mapper.*
import com.myproject.core.domain.dto.DomainResult
import com.myproject.core.domain.dto.DomainException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AuthRepositoryImpl(
    private val remoteDataSource: AuthRemoteDataSource,
    private val localDataSource: AuthLocalDataSource
) : AuthRepository {

    override suspend fun login(email: String, password: String): DomainResult<User> {
        return try {
            val request = LoginRequest(email, password)
            val response = remoteDataSource.login(request)

            // Save user locally
            localDataSource.saveUser(response.user.toEntity())

            DomainResult.Success(response.user.toDomainModel())
        } catch (e: Exception) {
            DomainResult.Error(DomainException.NetworkException(e.message ?: "Login failed", e))
        }
    }

    override suspend fun register(email: String, password: String, name: String): DomainResult<User> {
        return try {
            val request = RegisterRequest(email, password, name)
            val response = remoteDataSource.register(request)

            // Save user locally
            localDataSource.saveUser(response.user.toEntity())

            DomainResult.Success(response.user.toDomainModel())
        } catch (e: Exception) {
            DomainResult.Error(DomainException.NetworkException(e.message ?: "Registration failed", e))
        }
    }

    override suspend fun logout(): DomainResult<Unit> {
        return try {
            // Clear local data
            localDataSource.clearUser()
            DomainResult.Success(Unit)
        } catch (e: Exception) {
            DomainResult.Error(DomainException.UnknownException(e.message ?: "Logout failed", e))
        }
    }

    override suspend fun getCurrentUser(): User? {
        return localDataSource.getCurrentUser()?.toDomainModel()
    }

    override fun observeCurrentUser(): Flow<User?> {
        return localDataSource.observeCurrentUser().map { it?.toDomainModel() }
    }

    override suspend fun refreshToken(): DomainResult<String> {
        return try {
            // Implementation for token refresh
            DomainResult.Success("new_token")
        } catch (e: Exception) {
            DomainResult.Error(DomainException.AuthenticationException(e.message ?: "Token refresh failed"))
        }
    }

    override suspend fun forgotPassword(email: String): DomainResult<Unit> {
        return try {
            remoteDataSource.forgotPassword(email)
            DomainResult.Success(Unit)
        } catch (e: Exception) {
            DomainResult.Error(DomainException.NetworkException(e.message ?: "Password reset failed", e))
        }
    }

    override suspend fun verifyEmail(token: String): DomainResult<Unit> {
        return try {
            remoteDataSource.verifyEmail(token)
            DomainResult.Success(Unit)
        } catch (e: Exception) {
            DomainResult.Error(DomainException.NetworkException(e.message ?: "Email verification failed", e))
        }
    }
}

// ===============================
// FEATURE/AUTH/PRESENTATION
// ===============================

// feature/auth/presentation/viewmodel/LoginViewModel.kt
package com.myproject.feature.auth.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.feature.auth.domain.usecase.LoginUseCase
import com.myproject.feature.auth.domain.dto.User
import com.myproject.core.domain.dto.DomainResult
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class RegisterUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null,
    val email: String = "",
    val password: String = "",
    val isLoginButtonEnabled: Boolean = false
)

class LoginViewModel(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun updateEmail(email: String) {
        _uiState.value = _uiState.value.copy(
            email = email,
            isLoginButtonEnabled = email.isNotBlank() && _uiState.value.password.isNotBlank()
        )
    }

    fun updatePassword(password: String) {
        _uiState.value = _uiState.value.copy(
            password = password,
            isLoginButtonEnabled = _uiState.value.email.isNotBlank() && password.isNotBlank()
        )
    }

    fun login() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            when (val result = loginUseCase(LoginUseCase.Params(_uiState.value.email, _uiState.value.password))) {
                is DomainResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        user = result.data,
                        error = null
                    )
                }
                is DomainResult.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.exception.message
                    )
                }
                is DomainResult.Loading -> {
                    // Already in loading state
                }
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

// feature/auth/presentation/screen/LoginScreen.kt
package com.myproject.feature.auth.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import org.koin.compose.koinViewModel
import com.myproject.feature.auth.presentation.viewmodel.LoginViewModel
import com.myproject.feature.auth.presentation.component.AuthTextField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: LoginViewModel = koinViewModel(),
    onNavigateToRegister: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToForgotPassword: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    // Navigate to home when login is successful
    LaunchedEffect(uiState.user) {
        if (uiState.user != null) {
            onNavigateToHome()
        }
    }

    LoginContent(
        uiState = uiState,
        onEmailChange = viewModel::updateEmail,
        onPasswordChange = viewModel::updatePassword,
        onLoginClick = viewModel::login,
        onNavigateToRegister = onNavigateToRegister,
        onNavigateToForgotPassword = onNavigateToForgotPassword,
        onClearError = viewModel::clearError
    )
}

@Composable
private fun LoginContent(
    uiState: RegisterUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onNavigateToForgotPassword: () -> Unit,
    onClearError: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome Back",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        AuthTextField(
            value = uiState.email,
            onValueChange = onEmailChange,
            label = "Email",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        AuthTextField(
            value = uiState.password,
            onValueChange = onPasswordChange,
            label = "Password",
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(
            onClick = onNavigateToForgotPassword,
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Forgot Password?")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onLoginClick,
            enabled = uiState.isLoginButtonEnabled && !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text("Login")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Text("Don't have an account? ")
            TextButton(onClick = onNavigateToRegister) {
                Text("Sign Up")
            }
        }

        // Error message
        uiState.error?.let { error ->
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = onClearError) {
                        Text("Dismiss")
                    }
                }
            }
        }
    }
}

// feature/auth/presentation/component/AuthTextField.kt
package com.myproject.feature.auth.presentation.component

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isError: Boolean = false,
    supportingText: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        isError = isError,
        supportingText = supportingText?.let { { Text(it) } },
        singleLine = true
    )
}

// feature/auth/presentation/navigation/AuthNavigation.kt
package com.myproject.feature.auth.presentation.navigation

import androidx.compose.runtime.*
import androidx.navigation.*
import androidx.navigation.compose.*
import com.myproject.feature.auth.presentation.screen.LoginScreen
import com.myproject.feature.auth.presentation.screen.RegisterScreen

const val AUTH_GRAPH_ROUTE = "auth_graph"
const val LOGIN_ROUTE = "login"
const val REGISTER_ROUTE = "register"
const val FORGOT_PASSWORD_ROUTE = "forgot_password"

fun NavGraphBuilder.authNavigationGraph(
    onAuthSuccess: () -> Unit,
    onNavigateUp: () -> Unit = {}
) {
    navigation(
        startDestination = LOGIN_ROUTE,
        route = AUTH_GRAPH_ROUTE
    ) {
        composable(LOGIN_ROUTE) {
            LoginScreen(
                onNavigateToRegister = {
                    // Navigate to register screen within auth graph
                },
                onNavigateToHome = onAuthSuccess,
                onNavigateToForgotPassword = {
                    // Navigate to forgot password screen
                }
            )
        }

        composable(REGISTER_ROUTE) {
            RegisterScreen(
                onNavigateToLogin = {
                    // Navigate back to login
                },
                onNavigateToHome = onAuthSuccess
            )
        }

        composable(FORGOT_PASSWORD_ROUTE) {
            // ForgotPasswordScreen implementation
        }
    }
}

// ===============================
// CORE/SYNC - Sincronización con Firestore
// ===============================

// core/sync/SyncManager.kt
package com.myproject.core.sync

import kotlinx.coroutines.flow.Flow

interface SyncManager {
    suspend fun syncUser(userId: String)
    suspend fun syncAllPendingOperations()
    suspend fun markForSync(entityType: String, entityId: String, operation: SyncOperation)
    fun observeConnectivity(): Flow<Boolean>
    fun observeSyncStatus(): Flow<SyncStatus>
}

enum class SyncStatus {
    IDLE, SYNCING, ERROR, COMPLETED
}

enum class SyncOperation {
    CREATE, UPDATE, DELETE
}

// core/sync/SyncManagerImpl.kt
package com.myproject.core.sync

import com.myproject.core.database.AppDatabase
import com.myproject.core.database.entities.SyncStateEntity
import com.myproject.core.firestore.FirestoreClient
import com.myproject.core.network.ConnectivityManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.delay

class SyncManagerImpl(
    private val firestoreClient: FirestoreClient,
    private val database: AppDatabase,
    private val connectivityManager: ConnectivityManager
) : SyncManager {

    private val _syncStatus = MutableStateFlow(SyncStatus.IDLE)

    override suspend fun syncUser(userId: String) {
        try {
            _syncStatus.value = SyncStatus.SYNCING

            val localUser = database.userDao.getById(userId)
            val remoteUser = firestoreClient.getUser(userId)

            if (localUser != null && remoteUser != null) {
                // Conflict resolution: last-write-wins
                if (localUser.lastModified > remoteUser.lastModified) {
                    // Local is newer, update remote
                    firestoreClient.updateUser(localUser.toFirestoreModel())
                } else if (remoteUser.lastModified > localUser.lastModified) {
                    // Remote is newer, update local
                    database.userDao.update(remoteUser.toUserEntity())
                }
            } else if (localUser != null) {
                // Only local exists, create in remote
                firestoreClient.createUser(localUser.toFirestoreModel())
            } else if (remoteUser != null) {
                // Only remote exists, create in local
                database.userDao.insert(remoteUser.toUserEntity())
            }

            _syncStatus.value = SyncStatus.COMPLETED
        } catch (e: Exception) {
            _syncStatus.value = SyncStatus.ERROR
            // Mark for retry
            markForSync("User", userId, SyncOperation.UPDATE)
        }
    }

    override suspend fun syncAllPendingOperations() {
        if (!connectivityManager.isConnected()) return

        try {
            _syncStatus.value = SyncStatus.SYNCING

            val pendingOperations = database.syncDao.getPendingOperations()

            pendingOperations.forEach { operation ->
                try {
                    when (operation.entityType) {
                        "User" -> syncUser(operation.entityId)
                        // Add other entity types here
                    }

                    // Mark as completed
                    database.syncDao.markAsCompleted(operation.id)
                } catch (e: Exception) {
                    // Increment retry count
                    val updatedOperation = operation.copy(
                        retryCount = operation.retryCount + 1,
                        lastAttempt = System.currentTimeMillis()
                    )

                    if (updatedOperation.retryCount >= 3) {
                        // Max retries reached, remove from queue
                        database.syncDao.delete(operation)
                    } else {
                        database.syncDao.update(updatedOperation)
                    }
                }
            }

            _syncStatus.value = SyncStatus.COMPLETED
        } catch (e: Exception) {
            _syncStatus.value = SyncStatus.ERROR
        }
    }

    override suspend fun markForSync(entityType: String, entityId: String, operation: SyncOperation) {
        val syncEntity = SyncStateEntity(
            id = "${entityType}_${entityId}_${System.currentTimeMillis()}",
            entityType = entityType,
            entityId = entityId,
            operation = operation,
            timestamp = System.currentTimeMillis()
        )
        database.syncDao.insert(syncEntity)
    }

    override fun observeConnectivity(): Flow<Boolean> {
        return connectivityManager.observeConnectivity()
    }

    override fun observeSyncStatus(): Flow<SyncStatus> {
        return _syncStatus.asStateFlow()
    }
}

// ===============================
// CORE/FIRESTORE
// ===============================

// core/firestore/FirestoreClient.kt
package com.myproject.core.firestore

import com.myproject.core.firestore.dto.FirestoreUser
import kotlinx.coroutines.flow.Flow

expect class FirestoreClient {
    suspend fun getUser(userId: String): FirestoreUser?
    suspend fun createUser(user: FirestoreUser)
    suspend fun updateUser(user: FirestoreUser)
    suspend fun deleteUser(userId: String)
    fun observeUser(userId: String): Flow<FirestoreUser?>
}

// core/firestore/dto/FirestoreUser.kt
package com.myproject.core.firestore.dto

import kotlinx.serialization.Serializable

@Serializable
data class FirestoreUser(
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val avatarUrl: String? = null,
    val isEmailVerified: Boolean = false,
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L,
    val lastModified: Long = 0L,
    val isDeleted: Boolean = false
)

// ===============================
// ANDROID MAIN - Platform Specific
// ===============================

// androidMain/core/database/DatabaseDriverFactory.android.kt
package com.myproject.core.database

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver

actual class DatabaseDriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(
            AppDatabase.Schema,
            context,
            "myproject.db"
        )
    }
}

// androidMain/core/network/HttpClientFactory.android.kt
package com.myproject.core.network.client

import io.ktor.client.*
import io.ktor.client.engine.android.*

actual class HttpClientFactory {
    actual fun create(): HttpClient {
        return HttpClient(Android) {
            // Android-specific configuration
        }
    }
}

// androidMain/core/firestore/FirestoreClient.android.kt
package com.myproject.core.firestore

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject
import com.myproject.core.firestore.dto.FirestoreUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

actual class FirestoreClient {
    private val firestore = FirebaseFirestore.getInstance()
    private val usersCollection = firestore.collection("users")

    actual suspend fun getUser(userId: String): FirestoreUser? {
        return try {
            val document = usersCollection.document(userId).get().await()
            document.toObject<FirestoreUser>()
        } catch (e: Exception) {
            null
        }
    }

    actual suspend fun createUser(user: FirestoreUser) {
        usersCollection.document(user.id).set(user).await()
    }

    actual suspend fun updateUser(user: FirestoreUser) {
        usersCollection.document(user.id).set(user).await()
    }

    actual suspend fun deleteUser(userId: String) {
        usersCollection.document(userId).delete().await()
    }

    actual fun observeUser(userId: String): Flow<FirestoreUser?> = callbackFlow {
        val listener = usersCollection.document(userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val user = snapshot?.toObject<FirestoreUser>()
                trySend(user)
            }

        awaitClose { listener.remove() }
    }
}

// ===============================
// IOS MAIN - Platform Specific
// ===============================

// iosMain/core/database/DatabaseDriverFactory.ios.kt
package com.myproject.core.database

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(
            AppDatabase.Schema,
            "myproject.db"
        )
    }
}

// iosMain/core/network/HttpClientFactory.ios.kt
package com.myproject.core.network.client

import io.ktor.client.*
import io.ktor.client.engine.darwin.*

actual class HttpClientFactory {
    actual fun create(): HttpClient {
        return HttpClient(Darwin) {
            // iOS-specific configuration
        }
    }
}

// iosMain/core/firestore/FirestoreClient.ios.kt
package com.myproject.core.firestore

import dev.gitlive.firebase.firestore.FirebaseFirestore
import com.myproject.core.firestore.dto.FirestoreUser
import kotlinx.coroutines.flow.Flow

actual class FirestoreClient {
    private val firestore = FirebaseFirestore.getInstance()

    actual suspend fun getUser(userId: String): FirestoreUser? {
        return try {
            firestore.collection("users").document(userId).get().data()
        } catch (e: Exception) {
            null
        }
    }

    actual suspend fun createUser(user: FirestoreUser) {
        firestore.collection("users").document(user.id).set(user)
    }

    actual suspend fun updateUser(user: FirestoreUser) {
        firestore.collection("users").document(user.id).set(user)
    }

    actual suspend fun deleteUser(userId: String) {
        firestore.collection("users").document(userId).delete()
    }

    actual fun observeUser(userId: String): Flow<FirestoreUser?> {
        return firestore.collection("users").document(userId).snapshots
    }
}

// ===============================
// DEPENDENCY INJECTION
// ===============================

// di/AppModule.kt
package com.myproject.di

import org.koin.dsl.module
import com.myproject.core.database.*
import com.myproject.core.network.client.*
import com.myproject.core.sync.*
import com.myproject.core.firestore.*

val appModule = module {
    single<DatabaseDriverFactory> { DatabaseDriverFactory() }
    single<AppDatabase> { createDatabase(get()) }
    single<HttpClientFactory> { HttpClientFactory() }
    single { get<HttpClientFactory>().create() }
    single<FirestoreClient> { FirestoreClient() }
    single<SyncManager> { SyncManagerImpl(get(), get(), get()) }
}

// di/AuthModule.kt
package com.myproject.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import com.myproject.feature.auth.data.datasource.local.*
import com.myproject.feature.auth.data.datasource.remote.*
import com.myproject.feature.auth.data.repository.*
import com.myproject.feature.auth.domain.repository.*
import com.myproject.feature.auth.domain.usecase.*
import com.myproject.feature.auth.presentation.viewmodel.*

val authModule = module {
    // Data Sources
    single<AuthLocalDataSource> { AuthLocalDataSourceImpl(get()) }
    single<AuthRemoteDataSource> { AuthRemoteDataSourceImpl(get()) }

    // Repository
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }

    // Use Cases
    factory { LoginUseCase(get()) }
    factory { RegisterUseCase(get()) }

    // ViewModels
    viewModel { LoginViewModel(get()) }
}

// ===============================
// MAIN APPLICATION SETUP
// ===============================

// App.kt (Android)
package com.myproject

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import com.myproject.di.*

class MyProjectApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MyProjectApplication)
            modules(
                appModule,
                authModule
                // Add other feature modules here
            )
        }
    }
}
*/