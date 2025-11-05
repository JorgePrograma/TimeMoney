package org.next.level.software.timemoney.features.user.presentation.screen.profile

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.koin.compose.koinInject
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.features.user.presentation.screen.profile.state.ProfileUiEvent
import org.next.level.software.timemoney.features.user.presentation.screen.profile.state.ProfileUiState
import org.next.level.software.timemoney.navigation.AppScreens
import org.next.level.software.timemoney.navigation.Navigation

data object ProfileScreen : Screen {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        LocalNavigator.currentOrThrow
        val viewModel: ProfileViewModel = koinInject()

        val uiState by viewModel.uiState.collectAsState()

        // Cargar datos al entrar a la pantalla
        LaunchedEffect(Unit) {
            viewModel.onEvent(ProfileUiEvent.RefreshProfile)
        }

        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Perfil") }, navigationIcon = {
                    IconButton(onClick = { viewModel.onEvent(ProfileUiEvent.BackClicked) }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                }, actions = {
                    IconButton(onClick = { viewModel.onEvent(ProfileUiEvent.RefreshProfile) }) {
                        Icon(Icons.Default.Refresh, "Actualizar")
                    }
                })
            }) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                when (val state = uiState.uiState) {
                    is UiState.Loading -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }

                    is UiState.Error -> {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = state.message ?: "",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.error
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { viewModel.onEvent(ProfileUiEvent.RefreshProfile) }) {
                                Text("Reintentar")
                            }
                        }
                    }

                    else -> {
                        ProfileContent(uiState = uiState, onEvent = viewModel::onEvent)
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileContent(
    uiState: ProfileUiState, onEvent: (ProfileUiEvent) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Icono de perfil
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Profile",
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Información del Perfil", style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Card con información
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (uiState.isAuthenticated && uiState.user != null) {
                    // Información del usuario
                    ProfileInfoRow("Nombre", uiState.userName)
                    ProfileInfoRow("Email", uiState.userEmail)
                    ProfileInfoRow("UID", uiState.user?.id ?: "No disponible")

                    // Información de la cuenta
                    if (uiState.account != null) {
                        Divider(modifier = Modifier.padding(vertical = 8.dp))
                        Text(
                            text = "Cuenta",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        ProfileInfoRow("ID Cuenta", uiState.account.id)
                        ProfileInfoRow("Usuario", uiState.accountBalance)
                        ProfileInfoRow(
                            "Estado", if (uiState.isAccountVerified) "Verificada" else "Pendiente"
                        )
                    } else {
                        Text(
                            text = "No hay información de cuenta disponible",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Text(
                        text = "No autenticado - Inicia sesión para ver tu perfil",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Botones de acción
        Row(
            modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (uiState.isAuthenticated) {
                OutlinedButton(
                    onClick = { onEvent(ProfileUiEvent.EditProfileClicked) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Editar Perfil")
                }

                OutlinedButton(
                    onClick = { onEvent(ProfileUiEvent.LogoutClicked) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Cerrar Sesión")
                }
            } else {
                Button(
                    onClick = {
                        // Navegar al login si no está autenticado
                        Navigation.navigateTo(AppScreens.Login)
                    }, modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Iniciar Sesión")
                }
            }
        }
    }
}

@Composable
private fun ProfileInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}