package com.example.ostoskori.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun CoffeeItem(
    price: Double,
    coffeeCount: Int, onCoffeeCountChange: (Int) -> Unit
) {
    // var count by remember { mutableIntStateOf(0) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Kahvi %.2f".format(price))
        Text("Määrä: $coffeeCount")
        Button(onClick = { onCoffeeCountChange(coffeeCount + 1) }) {
            Text("+")
        }
        Button(
            onClick = { onCoffeeCountChange(coffeeCount - 1) },
            enabled = coffeeCount > 0
        ) {
            Text("-")
        }
    }
}