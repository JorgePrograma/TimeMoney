package org.next.level.software.timemoney.ui.atoms

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.next.level.software.timemoney.ui.tokens.color.ColorTokens

/**
 * Atom: Primary Button
 * Botón principal con el color primario de la aplicación
 * Se adapta automáticamente al tema (claro/oscuro)
 */
@Composable
fun TimeMoneyPrimaryButton(
    text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true
) {
    val colors = ColorTokens.current()

    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(48.dp),
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.buttonPrimary,
            contentColor = colors.buttonText,
            disabledContainerColor = colors.inputBorder,
            disabledContentColor = colors.textHint
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 2.dp, pressedElevation = 4.dp, disabledElevation = 0.dp
        )
    ) {
        Text(
            text = text, style = MaterialTheme.typography.labelLarge
        )
    }
}

/**
 * Atom: Secondary Button
 * Botón secundario con borde y fondo transparente
 * Se adapta automáticamente al tema (claro/oscuro)
 */
@Composable
fun TimeMoneySecondaryButton(
    text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true
) {
    val colors = ColorTokens.current()

    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(48.dp),
        enabled = enabled,
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = colors.buttonSecondary,
            contentColor = colors.buttonTextSecondary,
            disabledContainerColor = colors.surface,
            disabledContentColor = colors.textHint
        ),
        border = ButtonDefaults.outlinedButtonBorder.copy(
            width = 1.5.dp
        )
    ) {
        Text(
            text = text, style = MaterialTheme.typography.labelLarge
        )
    }
}

/**
 * Atom: Text Button
 * Botón de texto sin fondo ni borde
 * Se adapta automáticamente al tema (claro/oscuro)
 */
@Composable
fun TimeMoneyTextButton(
    text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true
) {
    val colors = ColorTokens.current()

    TextButton(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        enabled = enabled,
        colors = ButtonDefaults.textButtonColors(
            contentColor = colors.buttonTextSecondary, disabledContentColor = colors.textHint
        )
    ) {
        Text(
            text = text, style = MaterialTheme.typography.labelLarge
        )
    }
}