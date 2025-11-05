package org.next.level.software.timemoney.ui.molecules

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import org.next.level.software.timemoney.ui.atoms.TimeMoneyTextField
import org.next.level.software.timemoney.ui.atoms.TimeMoneyPasswordField
import org.next.level.software.timemoney.ui.theme.TimeMoneySpacing

/**
 * Molecule: Input Field
 * Combina TextField con validación y estados
 */
@Composable
fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    isError: Boolean = false,
    errorMessage: String = "",
    enabled: Boolean = true
) {
    Column(modifier = modifier) {
        if (isPassword) {
            TimeMoneyPasswordField(
                value = value,
                onValueChange = onValueChange,
                label = label,
                placeholder = placeholder,
                isError = isError,
                errorMessage = errorMessage,
                imeAction = imeAction,
                enabled = enabled
            )
        } else {
            TimeMoneyTextField(
                value = value,
                onValueChange = onValueChange,
                label = label,
                placeholder = placeholder,
                isError = isError,
                errorMessage = errorMessage,
                keyboardType = keyboardType,
                imeAction = imeAction,
                enabled = enabled
            )
        }

        if (isError && errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(TimeMoneySpacing.Space4.dp))
            // Error message is already shown in the TextField supportingText
        }
    }
}