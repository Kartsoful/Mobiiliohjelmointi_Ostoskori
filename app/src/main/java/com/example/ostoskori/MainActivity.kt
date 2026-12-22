package com.example.ostoskori

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ostoskori.model.Product
import com.example.ostoskori.ui.ShoppingCartApp
import com.example.ostoskori.ui.components.CoffeeItem
import com.example.ostoskori.ui.components.MilkItem
import com.example.ostoskori.ui.theme.OstoskoriTheme
import com.example.ostoskori.ui.viewmodel.ShoppingCartViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OstoskoriTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                ShoppingCartApp(
                    modifier = Modifier.fillMaxSize()
                )
                /*Greeting(
                    name = "Android",
                    modifier = Modifier.padding(innerPadding)
                )
                 */
//                }
            }
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(product.title)
            Text("Price ${product.price} e")
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    modifier: Modifier,
    cartViewModel: ShoppingCartViewModel
//    coffeeCount: Int,
//    milkCount: Int,
//    totalPrice: Float
) {

//    val totalItems: Int = coffeeCount + milkCount
//    val coffeePrice: Double = coffeeCount * 5.0
//    val milkPrice: Double = milkCount * 1.5

    val coffeeCount = cartViewModel.coffeeCount
    val milkCount = cartViewModel.milkCount
    val totalPrice = cartViewModel.totalPrice

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.navigateUp()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text("Shopping cart")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),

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

//            Text("Coffee: $coffeeCount")

            CoffeeItem(
                price = cartViewModel.coffeePrice,
                coffeeCount = coffeeCount,
                onCoffeeCountChange = { newCount ->
                    cartViewModel.changeCoffeeCount(newCount)
                }
            )

            Text("Milk: $milkCount")
            Text("Total price: $totalPrice euros")
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingCartScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    cartViewModel: ShoppingCartViewModel
) {
//    var coffeeCount by rememberSaveable { mutableIntStateOf(0) }
//    var milkCount by rememberSaveable { mutableIntStateOf(0) }
    val coffeeCount = cartViewModel.coffeeCount
    val milkCount = cartViewModel.milkCount

//    val subtotal = coffeeCount * 5.0 + milkCount * 1.5
    val subtotal = cartViewModel.subtotal

//    var deliveryPrice by remember { mutableDoubleStateOf(0.0) }
    var deliveryPrice = cartViewModel.deliveryPrice

//    var totalPrice by remember { mutableDoubleStateOf(0.0) }
    var totalPrice = cartViewModel.totalPrice

    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,

        topBar = {
            TopAppBar(

                navigationIcon = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open Menu"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            expanded = !expanded
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Open submenu"
                        )
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = {
                            expanded = false
                        }
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text("Shopping cart")
                            },
                            onClick = {
                                expanded = false
                                navController.navigate(
//                                    "cart/$coffeeCount/$milkCount/$totalPrice"
                                    "cart"
                                )
                            }
                        )
                        DropdownMenuItem(
                            text = {
                                Text("Info")
                            },
                            onClick = {
                                expanded = false
                                navController.navigate("info")
                            }
                        )
                    }
                },
                title = {
                    Text("Shopping")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Ostoskorisovellus",
                style = MaterialTheme.typography.headlineMedium
            )
            CoffeeItem(
                price = cartViewModel.coffeePrice,
                coffeeCount = coffeeCount,
                onCoffeeCountChange = { newCount ->
//                    coffeeCount = newCount
                    cartViewModel.changeCoffeeCount(newCount)
                }
            )
            MilkItem(
                price = cartViewModel.milkPrice,
                milkCount = milkCount,
                onMilkCountChange = { newCount ->
                    cartViewModel.changeMilkCount(newCount)
                }
            )
            Text("Ostoskorin välisumma: %.2f e".format(subtotal))

            DeliverySelector(
                selectedText = cartViewModel.selectedDelivery,
                onDeliveryPriceChange = { option ->
                    cartViewModel.changeDelivery(option)
                }
            )
            Text("Toimitus: %.2f e".format(deliveryPrice))
            Button(
                onClick = {
//                    cartViewModel = 0
//                    cartViewModel.changeCoffeeCount(0)
                    cartViewModel.clearCart()
                }
            ) {
                Text("Tyhjennä ostoskori")
            }
            CalculateTotal(
//                subtotal = subtotal,
//                deliveryPrice = deliveryPrice,
//                onResultChange = { newResult ->
//                    totalPrice = newResult
//                }
                onCalculate = {
                    cartViewModel.calculateTotal()
                }
            )
            Text(
                text = "Loppusumma: %.2f e".format(totalPrice),
                style = MaterialTheme.typography.titleLarge
            )
            Button(
                onClick = {
                    navController.navigate(
//                        "cart/$coffeeCount/$milkCount/$totalPrice"
                        route = "cart"
                    )
                }
            ) {
                Text("View shopping cart")
            }
            Button(
                onClick = {
                    cartViewModel.loadProducts()
                },
                enabled = !cartViewModel.isLoading
            ) {
                Text("Load products")
            }
//            Text(cartViewModel.productInfo)
            Text("Products: ${cartViewModel.products.size}")
            if (cartViewModel.errorMessage != null) {
                Text(
                    text = cartViewModel.errorMessage ?: "",
                    color = MaterialTheme.colorScheme.error
                )
            }

            if (
                cartViewModel.isLoading &&
                cartViewModel.products.isEmpty()
            ) {
                CircularProgressIndicator()
            } else {

                PullToRefreshBox(
                    isRefreshing = cartViewModel.isLoading,
                    onRefresh = {
                        cartViewModel.loadProducts()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                }

//            cartViewModel.products.forEach { product ->
//                Text("Product: ${product.title}, Price: ${product.price}")
//            }
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(cartViewModel.products) { product ->
                        //Text("${product.title} - ${product.price} e")
                        ProductCard(product = product)
                    }
                }
            }
        }
    }
}


@Composable
fun CalculateTotal(
//    subtotal: Double,
//    deliveryPrice: Double,
//    onResultChange: (Double) -> Unit
    onCalculate: () -> Unit
) {
    Button(
        onClick = {
//            val result = subtotal + deliveryPrice
//            onResultChange(result)
            onCalculate()
        }
    ) {
        Text("Laske loppusumma")
    }
}

@Composable
fun DeliverySelector(
    selectedText: String,
    onDeliveryPriceChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
//    var selectedText by remember { mutableStateOf("Nouto") }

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
                DropdownMenuItem(
                    text = {
                        Text(option)
                    },
                    onClick = {
//                        val price = when (option) {
//                            "Nouto" -> 0.0
//                            "Normaali toimitus" -> 4.9
//                            "Pika toimitus" -> 9.9
//                            else -> 0.0
//                        }
                        onDeliveryPriceChange(option)
//                        selectedText = option
                        expanded = false
                    }
                )
            }
        }
    }
}