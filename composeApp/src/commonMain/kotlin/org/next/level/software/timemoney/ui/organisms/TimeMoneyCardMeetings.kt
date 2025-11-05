package org.next.level.software.timemoney.ui.organisms

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun TimeMoneyCardMeeting(
    modifier: Modifier = Modifier,
    title: String,
    label: String,
    hour: String,
) {
    Card(
        modifier = modifier, colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        ), elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        )
    ) {
        Row {
            Text(hour)
            Column {
                Text(title)
                Text(label)
            }

        }
    }
}

@Composable
@Preview(showBackground = true)
fun TimeMoneyCardMeetingPreview() {
    MaterialTheme {
        CardInfo(
            modifier = Modifier.padding(16.dp), label = "Horas extras", value = "6.5h"
        )
    }
}