package com.jaden.appjaden.network

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    // limit=0 -> dummyjson devuelve TODOS los productos (194) y no solo los 30 por defecto
    @GET("products")
    suspend fun getProducts(@Query("limit") limit: Int = 0): ProductResponse
}
