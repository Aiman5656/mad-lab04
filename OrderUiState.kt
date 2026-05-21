package com.example.cupcakeapp.data

data class OrderUiState(
    val quantity: Int = 0,
    val flavor: String = "",
    val pickupDate: String = "",
    val price: String = ""
)