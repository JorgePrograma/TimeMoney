package org.next.level.software.timemoney.ui.atoms

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import org.next.level.software.timemoney.ui.tokens.color.ColorTokens

/**
 * Atom: Text Field
 * Componente básico de campo de texto con colores TimeMoney
 */
@Composable
fun TimeMoneyTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    isError: Boolean = false,
    errorMessage: String = "",
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    singleLine: Boolean = true,
    enabled: Boolean = true
) {
    val colors = ColorTokens.current()

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            TimeMoneyLabel(
                text = label,
                size = LabelSize.Medium,
                color = if (isError) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.primary
                }
            )
        },
        placeholder = {
            TimeMoneyBody(
                text = placeholder,
                size = BodySize.Medium,
                color = MaterialTheme.colorScheme.primary
            )
        },
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp),  // ✅ Cambiado de height a heightIn para que crezca con el error
        isError = isError,
        supportingText = if (isError && errorMessage.isNotEmpty()) {
            { TimeMoneyErrorText(text = errorMessage) }
        } else null,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),
        singleLine = singleLine,
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            // Colores cuando está enfocado
            focusedBorderColor = Color(0xFFD4AF37),        // Dorado
            focusedLabelColor = Color(0xFFD4AF37),         // Dorado
            focusedTextColor = colors.textPrimary,         // ✅ Texto visible (azul oscuro en claro, dorado en oscuro)
            cursorColor = Color(0xFFD4AF37),               // Cursor dorado

            // Colores cuando NO está enfocado
            unfocusedBorderColor = colors.inputBorder,
            unfocusedLabelColor = colors.textHint,
            unfocusedTextColor = colors.textPrimary,       // ✅ Texto visible

            // Colores cuando está deshabilitado
            disabledBorderColor = colors.borderLight,
            disabledLabelColor = colors.textHint,
            disabledTextColor = colors.textHint,

            // Colores de error
            errorBorderColor = MaterialTheme.colorScheme.error,
            errorLabelColor = MaterialTheme.colorScheme.error,
            errorCursorColor = MaterialTheme.colorScheme.error,
            errorTextColor = colors.textPrimary,           // ✅ Texto visible incluso con error

            // Colores de fondo - ✅ Muy opaco para que se vea el fondo real
            focusedContainerColor = colors.inputBackground.copy(alpha = 0.05f),
            unfocusedContainerColor = colors.inputBackground.copy(alpha = 0.03f),
            disabledContainerColor = colors.inputBackground.copy(alpha = 0.02f),
            errorContainerColor = colors.inputBackground.copy(alpha = 0.05f),
        )
    )
}

/**
 * Atom: Password Text Field
 * Componente básico de campo de contraseña con colores TimeMoney
 */
@Composable
fun TimeMoneyPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    isError: Boolean = false,
    errorMessage: String = "",
    imeAction: ImeAction = ImeAction.Done,
    enabled: Boolean = true
) {
    val colors = ColorTokens.current()
    var passwordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            TimeMoneyLabel(
                text = label,
                size = LabelSize.Medium,
                color = if (isError) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.primary
                }
            )
        },
        placeholder = {
            TimeMoneyBody(
                text = placeholder,
                size = BodySize.Medium,
                color = colors.textHint
            )
        },
        visualTransformation = if (passwordVisible) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        trailingIcon = {
            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Icon(
                    imageVector = if (passwordVisible) {
                        Icons.Filled.Visibility
                    } else {
                        Icons.Filled.VisibilityOff
                    },
                    contentDescription = if (passwordVisible) {
                        "Ocultar contraseña"
                    } else {
                        "Mostrar contraseña"
                    },
                    tint = Color(0xFFD4AF37)  // Ícono dorado
                )
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp),  // ✅ Cambiado de height a heightIn
        isError = isError,
        supportingText = if (isError && errorMessage.isNotEmpty()) {
            { TimeMoneyErrorText(text = errorMessage) }
        } else null,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = imeAction
        ),
        singleLine = true,
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            // Colores cuando está enfocado
            focusedBorderColor = Color(0xFFD4AF37),        // Dorado
            focusedLabelColor = Color(0xFFD4AF37),         // Dorado
            focusedTextColor = colors.textPrimary,         // ✅ Texto visible
            cursorColor = Color(0xFFD4AF37),               // Cursor dorado

            // Colores cuando NO está enfocado
            unfocusedBorderColor = colors.inputBorder,
            unfocusedLabelColor = colors.textHint,
            unfocusedTextColor = colors.textPrimary,       // ✅ Texto visible

            // Colores cuando está deshabilitado
            disabledBorderColor = colors.borderLight,
            disabledLabelColor = colors.textHint,
            disabledTextColor = colors.textHint,

            // Colores de error
            errorBorderColor = MaterialTheme.colorScheme.error,
            errorLabelColor = MaterialTheme.colorScheme.error,
            errorCursorColor = MaterialTheme.colorScheme.error,
            errorTextColor = colors.textPrimary,           // ✅ Texto visible

            // Colores de fondo - ✅ Muy opaco
            focusedContainerColor = colors.inputBackground.copy(alpha = 0.05f),
            unfocusedContainerColor = colors.inputBackground.copy(alpha = 0.03f),
            disabledContainerColor = colors.inputBackground.copy(alpha = 0.02f),
            errorContainerColor = colors.inputBackground.copy(alpha = 0.05f),
        )
    )
}