package com.example.ostoskori.model

class ShoppingCartModel {

    val coffeePrice = 10.0
    val milkPrice = 2.5

    fun validateCount(count:Int): Int {
        return count.coerceAtLeast(0)
    }

    fun calculateSubTotal(
        coffeeCount: Int,
        milkCount: Int): Double {
        return coffeeCount * coffeePrice +
                milkCount * milkPrice
    }

    fun getDeliveryPrice(option: String): Double {
        return when (option) {
            "Nouto" -> 0.0
            "Normaali toimitus" -> 4.5
            "Pika toimitus" -> 9.9
            else -> 0.0
        }
    }

    fun calculateTotal(
        coffeeCount: Int,
        milkCount: Int,
        deliveryOption: String
    ): Double {
        return calculateSubTotal(
            coffeeCount,
            milkCount
        ) + getDeliveryPrice(deliveryOption)
    }
}