package org.next.level.software.timemoney.ui.templates

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import org.next.level.software.timemoney.ui.atoms.HeadingSize
import org.next.level.software.timemoney.ui.atoms.TimeMoneyHeading

/**
 * Template: Screen Template
 * Estructura base para todas las pantallas con Scaffold
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenTemplate(
    title: String,
    showBackButton: Boolean = false,
    onBackClick: (() -> Unit)? = null,
    actions: @Composable (() -> Unit) = {},
    content: @Composable ((PaddingValues) -> Unit),
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    TimeMoneyHeading(
                        text = title,
                        size = HeadingSize.Medium
                    )
                },
                navigationIcon = if (showBackButton && onBackClick != null) {
                    {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Volver",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                } else {
                    {}
                },
                actions = { actions() }
            )
        }
    ) { paddingValues ->
        content(paddingValues)
    }
}

/**
 * Template: Auth Screen Template
 * Template específico para pantallas de autenticación (sin top bar)
 */
@Composable
fun AuthScreenTemplate(
    content: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        content()
    }
}