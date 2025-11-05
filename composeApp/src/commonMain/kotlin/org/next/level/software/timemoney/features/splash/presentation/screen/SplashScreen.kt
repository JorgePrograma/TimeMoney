package org.next.level.software.timemoney.features.splash.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.koin.compose.koinInject
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.navigation.AppScreens
import org.next.level.software.timemoney.navigation.Navigation

object SplashScreen : Screen {

    @Composable
    override fun Content() {
        val viewModel: SplashViewModel = koinInject()
        val uiState by viewModel.uiState.collectAsState()
        LocalNavigator.currentOrThrow

        // Observar el estado de navegación
        LaunchedEffect(uiState.navigationState) {
            when (val state = uiState.navigationState) {
                is UiState.Success -> {
                    when (state.data) {
                        NavigationDestination.Onboarding -> {
                            Navigation.navigateTo(AppScreens.Onboarding)
                        }

                        NavigationDestination.Login -> {
                            Navigation.navigateTo(AppScreens.Onboarding)
                        }

                        NavigationDestination.Home -> {
                            Navigation.navigateTo(AppScreens.Dashboard)
                        }
                    }
                    viewModel.onEvent(SplashUiEvent.NavigationHandled)
                }

                else -> { /* No hacer nada */
                }
            }
        }

        Scaffold(
            modifier = Modifier.fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background)
        ) { paddingValues ->
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Splash Screen")
            }
        }
    }
}