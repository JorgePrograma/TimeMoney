package org.next.level.software.timemoney.features.auth.presentation.screen.register

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.koin.compose.koinInject
import org.next.level.software.timemoney.features.auth.presentation.screen.register.state.RegisterUiEvent
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.ui.atoms.TimeMoneyPasswordField
import org.next.level.software.timemoney.ui.atoms.TimeMoneyTextField
import org.next.level.software.timemoney.ui.molecules.canvas.WavyShape

object RegisterUserScreen : Screen {
    @Composable
    override fun Content() {
        val viewModel: RegisterUserViewModel = koinInject()
        LocalNavigator.currentOrThrow
        val uiState by viewModel.uiState.collectAsState()
        val scrollState = rememberScrollState()

        Box(
            modifier = Modifier.fillMaxSize().background(
                // Fondo azul oscuro como el onboarding
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background, // Azul oscuro
                        MaterialTheme.colorScheme.background.copy(alpha = 0.8f)  // Azul oscuro más claro
                    )
                )
            )
        ) {
            // Tarjeta principal con borde
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().verticalScroll(scrollState),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // ====== HEADER CON GRADIENTE Y ONDA ======
                    Box(
                        modifier = Modifier.fillMaxWidth().height(200.dp)
                    ) {
                        // Fondo con gradiente azul
                        Box(
                            modifier = Modifier.fillMaxWidth().height(160.dp).background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFF1E3A5F), Color(0xFF3A6EA5)
                                    )
                                )
                            )
                        )

                        // Logo y nombre
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(top = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Logo
                            Box(
                                modifier = Modifier.size(70.dp).clip(RoundedCornerShape(20.dp))
                                    .background(Color.White.copy(alpha = 0.95f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "⏱", fontSize = 40.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "TIMEMONEY",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFD4AF37),
                                letterSpacing = 2.sp
                            )
                        }

                        // Forma de onda
                        Box(
                            modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter)
                        ) {
                            WavyShape()
                        }
                    }

                    // ====== CONTENIDO DEL FORMULARIO ======
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
                            .padding(bottom = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Título
                        Text(
                            text = "Crear Cuenta",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        Text(
                            text = "Completa tu información",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(bottom = 20.dp)
                        )

                        // SECCIÓN: INFORMACIÓN PERSONAL
                        Text(
                            text = "INFORMACIÓN PERSONAL",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFD4AF37),
                            letterSpacing = 1.sp,
                            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                        )

                        // Nombres y Apellidos
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            TimeMoneyTextField(
                                value = uiState.names,
                                onValueChange = { viewModel.onEvent(RegisterUiEvent.NamesChanged(it)) },
                                label = "Nombres",
                                placeholder = "Nombres",
                                modifier = Modifier.weight(1f),
                                enabled = uiState.formState !is UiState.Loading,
                                imeAction = ImeAction.Next,
                                isError = uiState.namesError != null,
                                errorMessage = uiState.namesError ?: ""
                            )

                            TimeMoneyTextField(
                                value = uiState.lastNames,
                                onValueChange = {
                                    viewModel.onEvent(
                                        RegisterUiEvent.LastNamesChanged(it)
                                    )
                                },
                                label = "Apellidos",
                                placeholder = "Apellidos",
                                modifier = Modifier.weight(1f),
                                enabled = uiState.formState !is UiState.Loading,
                                imeAction = ImeAction.Next,
                                isError = uiState.lastNamesError != null,
                                errorMessage = uiState.lastNamesError ?: ""
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Email
                        TimeMoneyTextField(
                            value = uiState.email,
                            onValueChange = { viewModel.onEvent(RegisterUiEvent.EmailChanged(it)) },
                            label = "Correo Electrónico",
                            placeholder = "Correo Electrónico",
                            enabled = uiState.formState !is UiState.Loading,
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next,
                            isError = uiState.emailError != null,
                            errorMessage = uiState.emailError ?: ""
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Teléfono
                        TimeMoneyTextField(
                            value = uiState.cellPhone,
                            onValueChange = { viewModel.onEvent(RegisterUiEvent.CellPhoneChanged(it)) },
                            label = "Teléfono",
                            placeholder = "Teléfono",
                            enabled = uiState.formState !is UiState.Loading,
                            keyboardType = KeyboardType.Phone,
                            imeAction = ImeAction.Next,
                            isError = uiState.cellPhoneError != null,
                            errorMessage = uiState.cellPhoneError ?: ""
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Tipo y Número de Documento
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            TimeMoneyTextField(
                                value = uiState.typeDocument,
                                onValueChange = {
                                    viewModel.onEvent(
                                        RegisterUiEvent.TypeDocumentChanged(it)
                                    )
                                },
                                label = "Tipo",
                                placeholder = "Tipo",
                                modifier = Modifier.weight(0.35f),
                                enabled = uiState.formState !is UiState.Loading,
                                imeAction = ImeAction.Next
                            )

                            TimeMoneyTextField(
                                value = uiState.numberDocument,
                                onValueChange = {
                                    viewModel.onEvent(
                                        RegisterUiEvent.NumberDocumentChanged(it)
                                    )
                                },
                                label = "Número Documento",
                                placeholder = "Número Documento",
                                modifier = Modifier.weight(0.65f),
                                enabled = uiState.formState !is UiState.Loading,
                                keyboardType = KeyboardType.Number,
                                imeAction = ImeAction.Next,
                                isError = uiState.numberDocumentError != null,
                                errorMessage = uiState.numberDocumentError ?: ""
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Dirección
                        TimeMoneyTextField(
                            value = uiState.address,
                            onValueChange = { viewModel.onEvent(RegisterUiEvent.AddressChanged(it)) },
                            label = "Function…",
                            placeholder = "Dirección",
                            enabled = uiState.formState !is UiState.Loading,
                            imeAction = ImeAction.Next,
                            isError = uiState.addressError != null,
                            errorMessage = uiState.addressError ?: ""
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // SECCIÓN: INFORMACIÓN DE CUENTA
                        Text(
                            text = "INFORMACIÓN DE CUENTA",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFD4AF37),
                            letterSpacing = 1.sp,
                            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                        )

                        // Contraseña
                        TimeMoneyPasswordField(
                            value = uiState.password,
                            onValueChange = { viewModel.onEvent(RegisterUiEvent.PasswordChanged(it)) },
                            label = "Contraseña",
                            placeholder = "Contraseña",
                            enabled = uiState.formState !is UiState.Loading,
                            imeAction = ImeAction.Next,
                            isError = uiState.passwordError != null,
                            errorMessage = uiState.passwordError ?: ""
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Confirmar Contraseña
                        TimeMoneyPasswordField(
                            value = uiState.passwordConfirmation,
                            onValueChange = {
                                viewModel.onEvent(
                                    RegisterUiEvent.PasswordConfirmationChanged(it)
                                )
                            },
                            label = "Confirmar Contraseña",
                            placeholder = "Confirmar Contraseña",
                            enabled = uiState.formState !is UiState.Loading,
                            imeAction = ImeAction.Done,
                            isError = uiState.passwordConfirmationError != null,
                            errorMessage = uiState.passwordConfirmationError ?: ""
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        // ESTADOS DEL FORMULARIO
                        when (val state = uiState.formState) {
                            is UiState.Success -> {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(vertical = 16.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Éxito",
                                        tint = Color(0xFF4CAF50),
                                        modifier = Modifier.size(64.dp)
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "¡Registro Exitoso!",
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF4CAF50)
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "Bienvenido ${uiState.names}",
                                        fontSize = 16.sp,
                                        color = Color(0xFF757575)
                                    )
                                }
                            }

                            is UiState.Loading -> {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(vertical = 16.dp)
                                ) {
                                    CircularProgressIndicator(
                                        color = Color(0xFFD4AF37), modifier = Modifier.size(48.dp)
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "Creando tu cuenta...",
                                        fontSize = 16.sp,
                                        color = Color(0xFF757575)
                                    )
                                }
                            }

                            is UiState.Error -> {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(vertical = 16.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Error,
                                        contentDescription = "Error",
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(48.dp)
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = state.message ?: "Ocurrió un error",
                                        fontSize = 16.sp,
                                        color = MaterialTheme.colorScheme.error,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }

                            is UiState.Idle -> {
                                // Botón Crear Cuenta
                                Button(
                                    onClick = { viewModel.onEvent(RegisterUiEvent.RegisterClicked) },
                                    modifier = Modifier.fillMaxWidth().height(56.dp),
                                    enabled = uiState.isFormValid,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF1E3A5F),
                                        contentColor = Color.White,
                                        disabledContainerColor = Color(0xFFE0E0E0),
                                        disabledContentColor = Color(0xFF9E9E9E)
                                    ),
                                    shape = RoundedCornerShape(28.dp)
                                ) {
                                    Text(
                                        text = "Crear Cuenta",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 0.5.sp
                                    )
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // Volver al Login
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "¿Ya tienes cuenta? ",
                                        fontSize = 14.sp,
                                        color = Color(0xFF757575)
                                    )
                                    Text(
                                        text = "Inicia Sesión",
                                        fontSize = 14.sp,
                                        color = Color(0xFF1E3A5F),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.clickable {
                                            viewModel.onEvent(RegisterUiEvent.CancelClicked)
                                        })
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}
