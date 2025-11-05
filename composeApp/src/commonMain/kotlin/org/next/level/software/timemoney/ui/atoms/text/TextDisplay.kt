package org.next.level.software.timemoney.ui.atoms.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

@Composable
fun TextDisplay(
    modifier: Modifier = Modifier, text: String, color: Color = Color.Unspecified, style: TextStyle
) {
    Text(
        modifier = modifier, text = text, color = color, style = style
    )
}