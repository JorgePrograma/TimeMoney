package org.next.level.software.timemoney.ui.organisms

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CardInfo(modifier: Modifier = Modifier, label: String, value: String) {
    Card(
        modifier = modifier, colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        ), elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = value, style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.W600, fontSize = 18.sp
                ), color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                text = label, style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.W600, fontSize = 14.sp
                ), color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun CardInfoPreview() {
    MaterialTheme {
        CardInfo(
            modifier = Modifier.padding(16.dp), label = "Horas extras", value = "6.5h"
        )
    }
}