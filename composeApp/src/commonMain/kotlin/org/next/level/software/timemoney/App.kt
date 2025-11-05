package org.next.level.software.timemoney

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.next.level.software.timemoney.features.splash.presentation.screen.SplashScreen
import org.next.level.software.timemoney.navigation.Navigation
import org.next.level.software.timemoney.ui.tokens.color.ColorTokens
import org.next.level.software.timemoney.ui.tokens.typography.TimeMoneyTypography

@Composable
@Preview
fun App() {
    Napier.base(DebugAntilog())
    TimeMoneyTheme {
        val initialScreen = SplashScreen
        Navigator(initialScreen) { navigator ->
            Navigation.setNavigator(navigator)
            SlideTransition(navigator = navigator)
        }
    }
}

/**
 * Tema principal de la aplicación TimeMoney
 * Aplica el sistema de diseño con soporte para modo claro y oscuro
 */
@Composable
fun TimeMoneyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        ColorTokens.darkScheme
    } else {
        ColorTokens.lightScheme
    }

    MaterialTheme(
        colorScheme = colorScheme, typography = TimeMoneyTypography, content = {
            // Surface principal que aplica el color de fondo del tema
            Surface(
                color = MaterialTheme.colorScheme.background, content = content
            )
        })
}
