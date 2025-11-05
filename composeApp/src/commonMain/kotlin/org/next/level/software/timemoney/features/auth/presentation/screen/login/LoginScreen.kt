package org.next.level.software.timemoney.features.auth.presentation.screen.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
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
import org.koin.compose.koinInject
import org.next.level.software.timemoney.features.auth.presentation.screen.login.state.LoginUiEvent
import org.next.level.software.timemoney.features.core.presentation.UiState
import org.next.level.software.timemoney.ui.atoms.*

object LoginScreen : Screen {
    @Composable
    override fun Content() {
        val viewModel: LoginViewModel = koinInject()
        val uiState by viewModel.uiState.collectAsState()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    // Fondo azul oscuro como el onboarding
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.background, // Azul oscuro
                            MaterialTheme.colorScheme.background.copy(alpha = 0.8f)  // Azul oscuro más claro
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(60.dp))

                // ====== LOGO Y TÍTULO ======
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Logo
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color.White.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "⏱",
                            fontSize = 48.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "TIMEMONEY",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD4AF37), // Dorado
                        letterSpacing = 3.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "¡Bienvenido de vuelta!",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.9f),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(48.dp))

                // ====== FORMULARIO ======
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Campo Email/Usuario
                    TimeMoneyTextField(
                        value = uiState.email,
                        onValueChange = { viewModel.onEvent(LoginUiEvent.EmailChanged(it)) },
                        label = "Usuario",
                        placeholder = "Usuario o Email",
                        modifier = Modifier.fillMaxWidth(),
                        enabled = uiState.formState !is UiState.Loading,
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next,
                        isError = uiState.emailError != null,
                        errorMessage = uiState.emailError ?: ""
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Campo Password
                    TimeMoneyPasswordField(
                        value = uiState.password,
                        onValueChange = { viewModel.onEvent(LoginUiEvent.PasswordChanged(it)) },
                        label = "Contraseña",
                        placeholder = "Contraseña",
                        modifier = Modifier.fillMaxWidth(),
                        enabled = uiState.formState !is UiState.Loading,
                        imeAction = ImeAction.Done,
                        isError = uiState.passwordError != null,
                        errorMessage = uiState.passwordError ?: ""
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Remember me y Forgot password
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = false,
                                onCheckedChange = { },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = Color(0xFFD4AF37),
                                    uncheckedColor = Color.White.copy(alpha = 0.6f),
                                    checkmarkColor = Color(0xFF1E3A5F)
                                )
                            )
                            Text(
                                text = "Recuérdame",
                                fontSize = 13.sp,
                                color = Color.White.copy(alpha = 0.8f),
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Text(
                            text = "¿Olvidaste tu contraseña?",
                            fontSize = 13.sp,
                            color = Color(0xFFD4AF37),
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.clickable { }
                        )
                    }

                    // Mostrar mensaje de error general si existe
                    if (uiState.errorMessage != null && uiState.isFormValid) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = uiState.errorMessage!!,
                            fontSize = 13.sp,
                            color = Color(0xFFFF6B6B),
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Botón Login
                    if (uiState.isLoading) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = Color(0xFFD4AF37),
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    } else {
                        Button(
                            onClick = { viewModel.onEvent(LoginUiEvent.LoginUiClicked) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            enabled = uiState.isFormValid,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFD4AF37), // Dorado
                                contentColor = Color(0xFF1E3A5F), // Texto azul oscuro
                                disabledContainerColor = Color.White.copy(alpha = 0.3f),
                                disabledContentColor = Color.White.copy(alpha = 0.5f)
                            ),
                            shape = RoundedCornerShape(28.dp)
                        ) {
                            Text(
                                text = "Iniciar Sesión",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Nuevo usuario
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "¿No tienes cuenta? ",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                        Text(
                            text = "Regístrate",
                            fontSize = 14.sp,
                            color = Color(0xFFD4AF37),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {
                                viewModel.onEvent(LoginUiEvent.RegisterClicked)
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Divider con OR
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Divider(
                            modifier = Modifier.weight(1f),
                            color = Color.White.copy(alpha = 0.3f),
                            thickness = 1.dp
                        )
                        Text(
                            text = " O ",
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.6f),
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                        Divider(
                            modifier = Modifier.weight(1f),
                            color = Color.White.copy(alpha = 0.3f),
                            thickness = 1.dp
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Iconos de redes sociales
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SocialIconButton(
                            icon = "🐦",
                            backgroundColor = Color(0xFF1DA1F2)
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        SocialIconButton(
                            icon = "in",
                            backgroundColor = Color(0xFF0077B5)
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        SocialIconButton(
                            icon = "f",
                            backgroundColor = Color(0xFF1877F2)
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        SocialIconButton(
                            icon = "G",
                            backgroundColor = Color(0xFFDB4437)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Inicia sesión con otra cuenta",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.6f),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun SocialIconButton(
    icon: String,
    backgroundColor: Color,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = icon,
            fontSize = 22.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}