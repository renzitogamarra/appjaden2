package com.jaden.appjaden.network

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val category: String,
    val thumbnail: String
)

data class ProductResponse(
    val products: List<Product>
)
