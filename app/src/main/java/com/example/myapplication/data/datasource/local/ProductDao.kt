package com.example.myapplication.data.datasource.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.model.product.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertAllProducts(products: List<ProductEntity>)

    @Query("SELECT * FROM products_table")
    fun getAllProductsFlow(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products_table WHERE id = :productId")
    fun getProductByIdFlow(productId: Int): Flow<ProductEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavourite(product: ProductEntity)

    @Query("DELETE FROM products_table WHERE id = :productId")
    suspend fun deleteFavourite(productId: Int)

    @Query("SELECT * FROM products_table WHERE isFavourite = 1")
    fun getAllFavourites(): Flow<List<ProductEntity>>
    @Query("UPDATE products_table SET isFavourite = :value WHERE id = :productId")
    suspend fun updateFavourite(productId: Int, value: Boolean)


}