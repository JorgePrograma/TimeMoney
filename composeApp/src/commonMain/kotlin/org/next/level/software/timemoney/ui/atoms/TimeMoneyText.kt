package org.next.level.software.timemoney.ui.atoms

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

/**
 * Atom: Heading Text
 * Componente básico para títulos y encabezados
 */
@Composable
fun TimeMoneyHeading(
    text: String,
    modifier: Modifier = Modifier,
    size: HeadingSize = HeadingSize.Medium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    textAlign: TextAlign = TextAlign.Start
) {
    val fontSize = when (size) {
        HeadingSize.Large -> MaterialTheme.typography.headlineLarge.fontSize
        HeadingSize.Medium -> MaterialTheme.typography.headlineMedium.fontSize
        HeadingSize.Small -> MaterialTheme.typography.headlineSmall.fontSize
    }

    Text(
        text = text, modifier = modifier, style = TextStyle(
            fontSize = fontSize, fontWeight = FontWeight.Bold, color = color
        ), textAlign = textAlign
    )
}

enum class HeadingSize {
    Large, Medium, Small
}

/**
 * Atom: Body Text
 * Componente básico para texto del cuerpo
 */
@Composable
fun TimeMoneyBody(
    text: String,
    modifier: Modifier = Modifier,
    size: BodySize = BodySize.Medium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    textAlign: TextAlign = TextAlign.Start
) {
    val fontSize = when (size) {
        BodySize.Large -> MaterialTheme.typography.bodyLarge.fontSize
        BodySize.Medium -> MaterialTheme.typography.bodyMedium.fontSize
        BodySize.Small -> MaterialTheme.typography.bodySmall.fontSize
    }

    Text(
        text = text, modifier = modifier, style = TextStyle(
            fontSize = fontSize, color = color
        ), textAlign = textAlign
    )
}

enum class BodySize {
    Large, Medium, Small
}

/**
 * Atom: Label Text
 * Componente básico para etiquetas y textos pequeños
 */
@Composable
fun TimeMoneyLabel(
    text: String,
    modifier: Modifier = Modifier,
    size: LabelSize = LabelSize.Medium,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    textAlign: TextAlign = TextAlign.Start
) {
    val fontSize = when (size) {
        LabelSize.Large -> MaterialTheme.typography.labelLarge.fontSize
        LabelSize.Medium -> MaterialTheme.typography.labelMedium.fontSize
        LabelSize.Small -> MaterialTheme.typography.labelSmall.fontSize
    }

    Text(
        text = text, modifier = modifier, style = TextStyle(
            fontSize = fontSize, color = color
        ), textAlign = textAlign
    )
}

enum class LabelSize {
    Large, Medium, Small
}

/**
 * Atom: Error Text
 * Componente básico para mensajes de error
 */
@Composable
fun TimeMoneyErrorText(
    text: String, modifier: Modifier = Modifier, textAlign: TextAlign = TextAlign.Start
) {
    Text(
        text = text, modifier = modifier, style = TextStyle(
            fontSize = MaterialTheme.typography.bodySmall.fontSize,
            color = MaterialTheme.colorScheme.error
        ), textAlign = textAlign
    )
}