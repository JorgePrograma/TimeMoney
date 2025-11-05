package org.next.level.software.timemoney.features.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.navigation.AppScreens
import org.next.level.software.timemoney.navigation.Navigation
import timemoney.composeapp.generated.resources.Res
import timemoney.composeapp.generated.resources.onboard1
import timemoney.composeapp.generated.resources.onboard2
import timemoney.composeapp.generated.resources.onboard3

object OnboardingScreen : Screen {

    @Composable
    override fun Content() {
        val viewModel: OnboardingViewModel = koinInject()
        val uiState by viewModel.uiState.collectAsState()
        LocalNavigator.currentOrThrow

        // Observar navegación
        LaunchedEffect(uiState.navigationState) {
            if (uiState.navigationState is UiState.Success) {
                Navigation.navigateTo(AppScreens.Login)
            }
        }

        OnboardingContent(
            currentPage = uiState.currentPage,
            totalPages = uiState.totalPages,
            onNext = { viewModel.onEvent(OnboardingUiEvent.NextPage) },
            onPrevious = { viewModel.onEvent(OnboardingUiEvent.PreviousPage) },
            onComplete = { viewModel.onEvent(OnboardingUiEvent.CompletedOnboarding) },
            onSkip = { viewModel.onEvent(OnboardingUiEvent.SkipOnboarding) })
    }
}

@Composable
fun OnboardingContent(
    currentPage: Int,
    totalPages: Int,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onComplete: () -> Unit,
    onSkip: () -> Unit
) {
    val onboardingData = listOf(
        OnboardingPageData(
            title = "Tu Tiempo, Organizado",
            description = "Controla tus horas de trabajo, eventos importantes y pasatiempos en una sola app",
            imageRes = "onboard1"
        ), OnboardingPageData(
            title = "Para de Correr, Toma el Control",
            description = "Gestiona tu tiempo laboral, organiza tus pendientes y envía reportes a quien necesites con un solo toque",
            imageRes = "onboard2"
        ), OnboardingPageData(
            title = "Nunca Olvides lo Importante",
            description = "Recibe recordatorios de cumpleaños, eventos especiales y mantén el balance perfecto entre trabajo y vida",
            imageRes = "onboard3"
        )
    )


    val currentData = onboardingData[currentPage]

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Skip button
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onSkip) {
                Text("Omitir")
            }
        }

        Box(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 32.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(
                    when (currentData.imageRes) {
                        "onboard1" -> Res.drawable.onboard1
                        "onboard2" -> Res.drawable.onboard2
                        "onboard3" -> Res.drawable.onboard3
                        else -> Res.drawable.onboard1
                    }
                ),
                contentDescription = currentData.title,
                modifier = Modifier.size(280.dp).padding(16.dp),
                contentScale = ContentScale.Fit
            )
        }

        // Content
        Column(
            modifier = Modifier.weight(1f).padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = currentData.title,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = currentData.description,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }

        // Page indicators
        Row(
            modifier = Modifier.padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(totalPages) { index ->
                val isSelected = index == currentPage
                Box(
                    modifier = Modifier.size(if (isSelected) 12.dp else 8.dp).background(
                        color = if (isSelected) MaterialTheme.colorScheme.primary
                        else Color.Gray, shape = androidx.compose.foundation.shape.CircleShape
                    )
                )
                if (index < totalPages - 1) {
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
        }

        // Navigation buttons
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Previous button
            if (currentPage > 0) {
                OutlinedButton(onClick = onPrevious) {
                    Text("Anterior")
                }
            } else {
                Spacer(modifier = Modifier.width(1.dp)) // Placeholder
            }

            // Next/Complete button
            Button(
                onClick = {
                    if (currentPage == totalPages - 1) {
                        onComplete()
                    } else {
                        onNext()
                    }
                }) {
                Text(if (currentPage == totalPages - 1) "Comenzar" else "Siguiente")
            }
        }
    }
}

data class OnboardingPageData(
    val title: String, val description: String, val imageRes: String
)
