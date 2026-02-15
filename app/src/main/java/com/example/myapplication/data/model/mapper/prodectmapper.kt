package com.example.myapplication.data.model.mapper

import com.example.myapplication.data.model.product.ProductEntity
import com.example.myapplication.data.model.product.ProductPojo


fun ProductPojo.toEntity(): ProductEntity {
    return ProductEntity(
        id = this.id ?: 0,
        title = this.title,
        description = this.description,
        category = this.category,
        price = this.price,
        discountPercentage = this.discountPercentage,
        rating = this.rating,
        stock = this.stock,
        brand = this.brand,
        thumbnail = this.thumbnail,
        availabilityStatus = this.availabilityStatus
    )
}