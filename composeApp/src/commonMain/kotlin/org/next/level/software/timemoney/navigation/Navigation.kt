package org.next.level.software.timemoney.navigation

import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import org.next.level.software.timemoney.features.auth.presentation.screen.login.LoginScreen
import org.next.level.software.timemoney.features.dashboard.presentation.screen.DashboardScreen
import org.next.level.software.timemoney.features.details.presentation.screen.UserDetailsScreen
import org.next.level.software.timemoney.features.onboarding.OnboardingScreen
import org.next.level.software.timemoney.features.settings.presentation.screen.SettingsScreen
import org.next.level.software.timemoney.features.splash.presentation.screen.SplashScreen
import org.next.level.software.timemoney.features.user.presentation.screen.profile.ProfileScreen
import org.next.level.software.timemoney.features.auth.presentation.screen.register.RegisterUserScreen

object Navigation {
    private var navigator: Navigator? = null

    fun setNavigator(nav: Navigator) {
        navigator = nav
    }

    fun navigateTo(screen: AppScreens) {
        navigator?.let {
            when (screen) {
                AppScreens.Login -> navigateToPush(LoginScreen)
                AppScreens.Dashboard -> navigateToDashboard()
                AppScreens.Profile -> navigateToPush(ProfileScreen)
                AppScreens.Settings -> navigateToPush(SettingsScreen)
                AppScreens.Splash -> navigateToPush(SplashScreen)
                AppScreens.Onboarding -> navigateToPush(OnboardingScreen)
                AppScreens.RegisterUser -> navigateToPush(RegisterUserScreen)
                is AppScreens.UserDetails -> navigateToPush(
                    UserDetailsScreen(
                        userId = screen.userId,
                        userName = screen.userName,
                        userEmail = screen.userEmail
                    )
                )
            }
        } ?: throw IllegalStateException("Navegador no inicializado")
    }

    private fun navigateToPush(screen: Screen) {
        navigator?.push(screen)
    }

    private fun navigateToDashboard() {
        navigator?.let { nav ->
            nav.popUntil { it == DashboardScreen }
            if (nav.lastItem != DashboardScreen) {
                nav.push(DashboardScreen)
            }
        }
    }

    fun goBack() {
        navigator?.pop()
    }

    fun replaceAll(screen: Screen) {
        navigator?.replaceAll(screen)
    }
}