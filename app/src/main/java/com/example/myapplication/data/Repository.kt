package com.example.myapplication.data
import com.example.myapplication.data.datasource.local.LocalDataSource
import com.example.myapplication.data.datasource.remote.RemoteDataSource
import com.example.myapplication.data.dp.ProductDataBase
import com.example.myapplication.data.model.product.ProductEntity
import com.example.myapplication.data.model.product.ProductResponse
import kotlinx.coroutines.flow.Flow

class Repository(
    private val local: LocalDataSource
) {

    suspend fun getProducts(): ProductResponse? {
        return RemoteDataSource.getProducts()
    }

    suspend fun insertAllProducts(products: List<ProductEntity>) {
        local.insertAllProducts(products)
    }

    fun getAllProducts(): Flow<List<ProductEntity>> {
        return local.getAllProducts()
    }
    suspend fun deleteFavourite(productId: Int){
        local.deleteFavourite(productId)
    }
    fun getAllFavourites(): Flow<List<ProductEntity>>
    {
     return   local.getAllFavourites()
    }

    suspend fun updateFavourite(productId: Int, value: Boolean)
    {
      return  local.updateFavourite(productId,value)
    }

    suspend fun insertFavourite(product: ProductEntity)
    {
        local.insertFavourite(product)
    }


}
