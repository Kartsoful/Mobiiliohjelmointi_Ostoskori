package com.example.ostoskori.model

import kotlinx.coroutines.delay
import com.example.ostoskori.model.Product

class ProductModel {
    suspend fun getProducts(): List<Product> {
//        delay(3000)
        return RetrofitClient.api.getProducts()

//        listOf(
//            Product(1, "Coffee", 3.5),
//            Product(2, "Milk", 1.8)
//        )
    }
}