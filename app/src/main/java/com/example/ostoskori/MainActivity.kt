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
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ostoskori.ui.theme.OstoskoriTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OstoskoriTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShoppingCartApp(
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
fun ShoppingCartApp(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") {
            ShoppingCartScreen(
                navController = navController,
                modifier = modifier
            )
        }
        composable(
            route = "cart/{coffeeCount}/{milkCount}/{totalPrice}",
            arguments = listOf(
                navArgument("coffeeCount") {
                    type = NavType.IntType
                },
                navArgument("milkCount") {
                    type = NavType.IntType
                },
                navArgument("totalPrice") {
                    type = NavType.FloatType
                }
            ))
        { backStackEntry: NavBackStackEntry ->

            val coffeeCount:Int =
                backStackEntry.arguments?.getInt("coffeeCount") ?: 0

            val milkCount: Int =
                backStackEntry.arguments?.getInt("milkCount") ?: 0

            val totalPrice: Float =
                backStackEntry.arguments?.getInt("totalPrice") ?: 0f

//            val coffeeCount:String? =
//                backStackEntry.arguments?.getString("coffeeCount")
//
//            val milkCount:String? =
//                backStackEntry.arguments?.getString("milkCount")
//
//            val totalPrice:String? =
//                backStackEntry.arguments?.getString("totalPrice")
            CartScreen(
                navController = navController,
                modifier = modifier,
                coffeeCount = coffeeCount,
                milkCount = milkCount,
                totalPrice = totalPrice
            )
        }
    }
}

@Composable
fun CartScreen(
    navController: NavController,
    modifier: Modifier,
    coffeeCount: Int,
    milkCount: Int,
    totalPrice: Float) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Shopping cart details")
        Button(
            onClick = {
                navController.navigate("home")
            }
        ) {
            Text("Return to home")
        }
        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Pop back stack")
        }

        Text("Coffee: $coffeeCount")
        Text("Milk: $milkCount")
        Text("Total price: $totalPrice euros")
    }
}

@Composable
fun ShoppingCartScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var coffeeCount by rememberSaveable { mutableIntStateOf(0) }
    var milkCount by rememberSaveable { mutableIntStateOf(0) }
    val subtotal = coffeeCount * 5.0 + milkCount * 1.5
    var deliveryPrice by remember { mutableDoubleStateOf(0.0) }
    var totalPrice by remember { mutableDoubleStateOf(0.0) }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Ostoskorisovellus",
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
        Text("Ostoskorin välisumma: %.2f e".format(subtotal))

        DeliverySelector (
            onDeliveryPriceChange = { newPrice ->
                deliveryPrice = newPrice
            }
        )
        Text("Toimitus: %.2f e".format(deliveryPrice))
        Button(
            onClick = {
                coffeeCount = 0
                milkCount = 0
            }
        ) {
            Text("Tyhjennä ostoskori")
        }
        CalculateTotal(
            subtotal = subtotal,
            deliveryPrice = deliveryPrice,
            onResultChange = { newResult ->
                totalPrice = newResult
            }
        )
        Text(
            text = "Loppusumma: %.2f e".format(totalPrice),
            style = MaterialTheme.typography.titleLarge
        )
        Button(
            onClick = {
                navController.navigate("cart/$coffeeCount/$milkCount/$totalPrice")
            }
        ) {
            Text("View shopping cart")
        }
    }
}


@Composable
fun CalculateTotal (
    subtotal: Double,
    deliveryPrice: Double,
    onResultChange: (Double) -> Unit
) {
    Button (
        onClick = {
            val result = subtotal + deliveryPrice
            onResultChange(result)
        }
    ) {
        Text("Laske loppusumma")
    }
}
@Composable
fun DeliverySelector (
    onDeliveryPriceChange: (Double) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("Nouto") }
    var deliveryOptions = listOf(
        "Nouto",
        "Normaali toimitus",
        "Pika toimitus"
    )

    Column {
        Button(
            onClick = {
                expanded = true
            }
        ) {
            Text(selectedText)
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {
            deliveryOptions.forEach { option ->
                DropdownMenuItem (
                    text = {
                        Text(option)
                    },
                    onClick = {
                        val price = when(option) {
                            "Nouto" -> 0.0
                            "Normaali toimitus" -> 4.9
                            "Pika toimitus" -> 9.9
                            else -> 0.0
                        }
                        onDeliveryPriceChange(price)
                        selectedText = option
                        expanded = false
                    }
                )
            }
        }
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
        Button (
            onClick = {onCoffeeCountChange(coffeeCount - 1)},
            enabled = coffeeCount > 0) {
            Text("-")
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
        Button (
            onClick = {onMilkCountChange(milkCount - 1)},
            enabled = milkCount > 0) {
            Text("-")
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