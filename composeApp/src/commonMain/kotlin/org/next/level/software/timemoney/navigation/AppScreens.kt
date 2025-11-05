package org.next.level.software.timemoney.navigation

sealed class AppScreens {
    data object Splash : AppScreens()
    data object Onboarding : AppScreens()
    data object Login : AppScreens()
    data object Dashboard : AppScreens()
    data object Profile : AppScreens()
    data object Settings : AppScreens()
    data object RegisterUser : AppScreens()
    data class UserDetails(
        val userId: String, val userName: String, val userEmail: String
    ) : AppScreens()
}