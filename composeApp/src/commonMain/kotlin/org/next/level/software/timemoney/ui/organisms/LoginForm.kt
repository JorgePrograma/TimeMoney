package org.next.level.software.timemoney.ui.organisms

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import org.next.level.software.timemoney.ui.atoms.HeadingSize
import org.next.level.software.timemoney.ui.atoms.TimeMoneyHeading
import org.next.level.software.timemoney.ui.atoms.TimeMoneyPrimaryButton
import org.next.level.software.timemoney.ui.molecules.InputField
import org.next.level.software.timemoney.ui.theme.TimeMoneySpacing

/**
 * Organism: Login Form
 * Formulario completo de login que combina múltiples molecules
 */
@Composable
fun LoginForm(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    isLoading: Boolean = false,
    emailError: String = "",
    passwordError: String = "",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = TimeMoneySpacing.Space16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(TimeMoneySpacing.Space16.dp)
    ) {
        // Title
        TimeMoneyHeading(
            text = "Bienvenido",
            size = HeadingSize.Large
        )

        Spacer(modifier = Modifier.height(TimeMoneySpacing.Space32.dp))

        // Email Input
        InputField(
            value = email,
            onValueChange = onEmailChange,
            label = "Correo electrónico",
            placeholder = "Ingresa tu email",
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next,
            isError = emailError.isNotEmpty(),
            errorMessage = emailError,
            enabled = !isLoading
        )

        // Password Input
        InputField(
            value = password,
            onValueChange = onPasswordChange,
            label = "Contraseña",
            placeholder = "Ingresa tu contraseña",
            isPassword = true,
            imeAction = ImeAction.Done,
            isError = passwordError.isNotEmpty(),
            errorMessage = passwordError,
            enabled = !isLoading
        )

        Spacer(modifier = Modifier.height(TimeMoneySpacing.Space16.dp))

        // Login Button
        TimeMoneyPrimaryButton(
            text = if (isLoading) "Iniciando sesión..." else "Iniciar Sesión",
            onClick = onLoginClick,
            enabled = !isLoading && email.isNotEmpty() && password.isNotEmpty()
        )
    }
}