package org.next.level.software.timemoney.features.settings.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import org.next.level.software.timemoney.navigation.Navigation
import org.next.level.software.timemoney.ui.atoms.HeadingSize
import org.next.level.software.timemoney.ui.atoms.LabelSize
import org.next.level.software.timemoney.ui.atoms.TimeMoneyHeading
import org.next.level.software.timemoney.ui.atoms.TimeMoneyLabel
import org.next.level.software.timemoney.ui.atoms.TimeMoneySecondaryButton
import org.next.level.software.timemoney.ui.molecules.ThemeSwitch
import org.next.level.software.timemoney.ui.templates.ScreenTemplate

data object SettingsScreen : Screen {

    @Composable
    override fun Content() {

        ScreenTemplate(
            title = "Configuración",
            showBackButton = true,
            onBackClick = { Navigation.goBack() },
            content = { paddingValues ->
                Column(
                    modifier = Modifier.fillMaxSize().padding(paddingValues)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    // Header
                    TimeMoneyHeading(
                        text = "Preferencias de la App", size = HeadingSize.Medium
                    )

                    // Theme Switch
                    Card(
                        modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ), elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        )
                    ) {
                        ThemeSwitch()
                    }

                    // Notifications
                    Card(
                        modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ), elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth()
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
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                TimeMoneyLabel(
                                    text = "Notificaciones",
                                    size = LabelSize.Medium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

/*                            // Switch
                            Switch(
                                checked = notifications, onCheckedChange = {
                                    notifications = it
                                    preferencesManager.saveBoolean("notifications", it)
                                }, colors = SwitchDefaults.colors(
                                    checkedThumbColor = MaterialTheme.colorScheme.primary,
                                    checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
                                    uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    uncheckedTrackColor = MaterialTheme.colorScheme.outline
                                )
                            )
  */                      }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    // Save Button
                    TimeMoneySecondaryButton(
                        text = "Guardar y Volver",
                        onClick = { Navigation.goBack() },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            })
    }
}