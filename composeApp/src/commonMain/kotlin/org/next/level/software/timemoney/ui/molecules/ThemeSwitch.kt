package org.next.level.software.timemoney.ui.molecules

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.next.level.software.timemoney.ui.atoms.LabelSize
import org.next.level.software.timemoney.ui.atoms.TimeMoneyLabel
import org.next.level.software.timemoney.ui.theme.ThemeManager

/**
 * Molecule: Theme Switch
 * Componente para cambiar entre tema claro y oscuro
 */
@Composable
fun ThemeSwitch(
    modifier: Modifier = Modifier
) {
    val isDarkTheme by ThemeManager.isDarkTheme.collectAsState()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Label
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = if (isDarkTheme) Icons.Default.DarkMode else Icons.Default.LightMode,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            TimeMoneyLabel(
                text = "Tema ${if (isDarkTheme) "Oscuro" else "Claro"}",
                size = LabelSize.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        // Switch
        Switch(
            checked = isDarkTheme,
            onCheckedChange = { ThemeManager.toggleTheme() },
            colors = SwitchDefaults.colors(
                checkedThumbColor = MaterialTheme.colorScheme.primary,
                checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
                uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
                uncheckedTrackColor = MaterialTheme.colorScheme.outline
            )
        )
    }
}