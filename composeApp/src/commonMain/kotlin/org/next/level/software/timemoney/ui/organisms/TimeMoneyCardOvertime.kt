package org.next.level.software.timemoney.ui.organisms

import androidx.compose.foundation.layout.Box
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
import io.ktor.util.date.WeekDay
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun TimeMoneyCardOvertime(
    modifier: Modifier = Modifier,
    name: String,
    day: WeekDay,
    hourStart: String,
    hourEnd: String,
    hourTotal: String
) {
    Card(
        modifier = modifier, colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        ), elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        )
    ) {
        Row {
            Column {
                Text("${day}")
                Row {
                    Text(name)
                    Text("$hourStart - $hourEnd")
                }
            }
            Box {
                Text(hourTotal)
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun TimeMoneyCardOvertimePreview() {
    MaterialTheme {
        CardInfo(
            modifier = Modifier.padding(16.dp), label = "Horas extras", value = "6.5h"
        )
    }
}