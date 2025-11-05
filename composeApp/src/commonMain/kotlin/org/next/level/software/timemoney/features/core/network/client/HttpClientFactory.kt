package org.next.level.software.timemoney.features.core.network.interceptors

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * Factory simple para crear HttpClients configurados para KMP
 */
class HttpClientFactory private constructor(
    private val baseUrl: String,
    private val engine: HttpClientEngine? = null,
    private val enableLogging: Boolean = false
) {

    companion object {
        fun create(baseUrl: String): HttpClientFactory {
            return HttpClientFactory(baseUrl)
        }

        private val defaultJson = Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
            encodeDefaults = true
            isLenient = true
        }
    }

    /**
     * Cliente básico sin autenticación
     */
    fun createBasicClient(): HttpClient = createClient()

    /**
     * Cliente con autenticación Bearer
     */
    fun createAuthenticatedClient(
        tokenProvider: suspend () -> String?
    ): HttpClient = createClient {
        install(Auth) {
            bearer {
                loadTokens {
                    tokenProvider()?.let { BearerTokens(it, it) }
                }
            }
        }
    }

    /**
     * Cliente para operaciones de autenticación (sin auth automática)
     */
    fun createAuthClient(): HttpClient = createClient {
        install(HttpTimeout) {
            connectTimeoutMillis = 15_000L
            requestTimeoutMillis = 30_000L
        }
    }

    private fun createClient(
        additionalConfig: HttpClientConfig<*>.() -> Unit = {}
    ): HttpClient {
        return if (engine != null) {
            HttpClient(engine) { configure(additionalConfig) }
        } else {
            HttpClient { configure(additionalConfig) }
        }
    }

    private fun HttpClientConfig<*>.configure(
        additionalConfig: HttpClientConfig<*>.() -> Unit
    ) {
        // Timeouts por defecto
        install(HttpTimeout) {
            connectTimeoutMillis = 30_000L
            requestTimeoutMillis = 60_000L
            socketTimeoutMillis = 30_000L
        }

        // JSON
        install(ContentNegotiation) {
            json(defaultJson)
        }

        // Logging y manejo de errores removidos según requerimiento del usuario
        // Si necesitas logging en el futuro, puedes re-habilitarlo aquí

        // Retry básico
        install(HttpRequestRetry) {
            retryOnServerErrors(maxRetries = 3)
            exponentialDelay()
        }

        // Request por defecto
        defaultRequest {
            url(baseUrl)
            contentType(ContentType.Application.Json)
            accept(ContentType.Application.Json)
        }

        // Configuración adicional
        additionalConfig()
    }

    // Builder simple
    class Builder(private val baseUrl: String) {
        private var engine: HttpClientEngine? = null
        private var enableLogging = false

        fun withEngine(engine: HttpClientEngine) = apply { this.engine = engine }
        fun withLogging(enabled: Boolean = true) = apply { this.enableLogging = enabled }

        fun build(): HttpClientFactory {
            return HttpClientFactory(baseUrl, engine, enableLogging)
        }
    }
}

// Funciones helper
fun createDevelopmentHttpClient(baseUrl: String): HttpClientFactory {
    return HttpClientFactory.Builder(baseUrl).withLogging(true).build()
}

fun createProductionHttpClient(baseUrl: String): HttpClientFactory {
    return HttpClientFactory.Builder(baseUrl).withLogging(false).build()
}