package com.example.myapplication.data.datasource.remote

import com.example.myapplication.data.model.product.ProductResponse
import com.example.myapplication.data.network.RetrofitHelper

object RemoteDataSource {
    private val productService: ProductService = RetrofitHelper.retrofitService
    suspend fun getProducts(): ProductResponse? {
        try {
            val product: ProductResponse = productService.getProducts()
            return product
        } catch (e: Exception) {
            return null
           // throw  e
        }
    }

}