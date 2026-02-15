package com.example.myapplication.data.model.product

data class ProductResponse(
    val products: List<ProductPojo>,
    val total: Int,
    val skip: Int,
    val limit: Int
)