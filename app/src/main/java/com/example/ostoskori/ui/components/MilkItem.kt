package com.example.ostoskori.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun MilkItem(
    price: Double,
    milkCount: Int, onMilkCountChange: (Int) -> Unit
) {
    // var count by remember { mutableIntStateOf(0) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Maito %.2f".format(price))
        Text("Määrä: $milkCount")
        Button(onClick = { onMilkCountChange(milkCount + 1) }) {
            Text("+")
        }
        Button(
            onClick = { onMilkCountChange(milkCount - 1) },
            enabled = milkCount > 0
        ) {
            Text("-")
        }
    }
}