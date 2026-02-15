package com.example.myapplication.data.datasource.local

import android.content.Context
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.dp.ProductDataBase
import com.example.myapplication.data.model.product.ProductEntity
import kotlinx.coroutines.flow.Flow


class LocalDataSource(private val context: Context) {

    suspend fun insertAllProducts(products: List<ProductEntity>) {
        ProductDataBase.getInstance(context)
            .productDao()
            .insertAllProducts(products)
    }

     fun getAllProducts(): Flow<List<ProductEntity>> {
        return ProductDataBase.getInstance(context)
            .productDao()
            .getAllProductsFlow()
    }

    fun getProductById(productId: Int): Flow<ProductEntity?> {
        return ProductDataBase.getInstance(context)
            .productDao()
            .getProductByIdFlow(productId)
    }

    suspend fun insertFavourite(product: ProductEntity)
    {
        ProductDataBase.getInstance(context).productDao().insertFavourite(product)
    }

    suspend fun deleteFavourite(productId: Int){
        ProductDataBase.getInstance(context).productDao().deleteFavourite(productId)
    }
    fun getAllFavourites(): Flow<List<ProductEntity>>
    {
        return ProductDataBase.getInstance(context).productDao().getAllFavourites()
    }

    suspend fun updateFavourite(productId: Int, value: Boolean)
    {
        return ProductDataBase.getInstance(context).productDao().updateFavourite(productId,value)
    }

}



