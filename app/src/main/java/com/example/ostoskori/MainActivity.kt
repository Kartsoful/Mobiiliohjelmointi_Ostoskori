package com.example.ostoskori

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ostoskori.ui.theme.OstoskoriTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OstoskoriTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShoppingCartScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                    /*Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                     */
                }
            }
        }
    }
}

@Composable
fun ShoppingCartScreen(
    modifier: Modifier = Modifier
) {
    var coffeeCount by remember { mutableIntStateOf(0) }
    var milkCount by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Ostoskori",
            style = MaterialTheme.typography.headlineMedium
        )
        CoffeeItem(
            coffeeCount = coffeeCount,
            onCoffeeCountChange = { newCount ->
                coffeeCount = newCount
            }
        )
        MilkItem(
            milkCount = milkCount,
            onMilkCountChange = { newCount ->
                milkCount = newCount
            }
        )
        Text("Ostoskorin välisumma")
    }
}

@Composable
fun CoffeeItem(
    coffeeCount: Int,onCoffeeCountChange: (Int) -> Unit
) {
    // var count by remember { mutableIntStateOf(0) }

    Row (
       verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text ("Kahvi 5,00e")
        Text("Määrä: $coffeeCount")
        Button (onClick = {onCoffeeCountChange(coffeeCount + 1)}) {
            Text("+")
        }
    }
}

@Composable
fun MilkItem(
    milkCount: Int,onMilkCountChange: (Int) -> Unit
) {
   // var count by remember { mutableIntStateOf(0) }

    Row (
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text ("Maito 1,50e")
        Text ("Määrä: $milkCount")
        Button (onClick = {onMilkCountChange(milkCount + 1)}) {
            Text("+")
        }
    }
}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    OstoskoriTheme {
        Greeting("Android")
    }
}