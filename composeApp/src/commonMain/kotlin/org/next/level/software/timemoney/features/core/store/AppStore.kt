package org.next.level.software.timemoney.features.core.store

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.next.level.software.timemoney.features.auth.domain.model.Account
import org.next.level.software.timemoney.features.user.domain.model.User

/**
 * Store global de la aplicación - Similar a Redux/Vuex
 * Single Source of Truth para todo el estado de la app
 */
class AppStore {
    private val _state = MutableStateFlow(AppState())
    val state: StateFlow<AppState> = _state.asStateFlow()


    fun setUser(user: User? = null, account: Account? = null, token: String? = null) {
        _state.update {
            it.copy(
                user = user, account = account, token = token, isAuthenticated = true
            )
        }
    }

    /**
     * Actualiza la información del usuario sin modificar autenticación
     */
    fun updateUser(user: User) {
        _state.update {
            it.copy(user = user)
        }
    }

    /**
     * Actualiza la cuenta del usuario
     */
    fun updateAccount(account: Account) {
        _state.update {
            it.copy(account = account)
        }
    }

    /**
     * Actualiza el token de autenticación
     */
    fun updateToken(token: String) {
        _state.update {
            it.copy(token = token)
        }
    }

    /**
     * Cierra sesión y limpia todos los datos del usuario
     */
    fun clearUser() {
        _state.update {
            it.copy(
                user = null, account = null, token = null, isAuthenticated = false
            )
        }
    }

    // ============ APP SETTINGS ACTIONS ============

    /**
     * Cambia el tema de la aplicación
     */
    fun setTheme(isDark: Boolean) {
        _state.update {
            it.copy(isDarkTheme = isDark)
        }
    }

    /**
     * Cambia el idioma de la aplicación
     */
    fun setLanguage(language: String) {
        _state.update {
            it.copy(language = language)
        }
    }

}