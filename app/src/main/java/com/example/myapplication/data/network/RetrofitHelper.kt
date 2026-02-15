package com.example.myapplication.data.network

import com.example.myapplication.data.datasource.remote.ProductService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitHelper {
    const val BASE_URL = "https://dummyjson.com/"

    private val retrofit = Retrofit.Builder().addConverterFactory(GsonConverterFactory.create())
        .baseUrl(BASE_URL).build()


    val retrofitService: ProductService = retrofit.create<ProductService>(ProductService::class.java)

}