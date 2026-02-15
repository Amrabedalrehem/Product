package com.example.myapplication.data.datasource.remote

import com.example.myapplication.data.model.product.ProductResponse
import retrofit2.http.GET

interface ProductService {

    @GET("products")
    suspend fun getProducts(): ProductResponse

}