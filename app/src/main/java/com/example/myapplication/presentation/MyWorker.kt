package com.example.myapplication.presentation

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.myapplication.data.dp.ProductDataBase
import com.example.myapplication.data.model.mapper.toEntity
import com.example.myapplication.data.model.product.ProductPojo
import com.example.myapplication.data.model.product.ProductResponse
import com.example.myapplication.data.model.product.ProductEntity
import com.example.myapplication.data.network.RetrofitHelper

class MyWorker(context: Context, workerParams: WorkerParameters) :
    CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {

            val response = getProducts()

            val entities = response.products.map { it.toEntity() }

             saveDataBase(applicationContext, entities)
            Result.success()

        } catch (e: Exception) {
             e.printStackTrace()

            if (runAttemptCount < 3) {
                 Result.retry()
            } else {
                 Result.failure()
            }
        }
    }
}

suspend fun getProducts(): ProductResponse {
    val response = RetrofitHelper.retrofitService.getProducts()
     return response
}

suspend fun saveDataBase(context: Context, products: List<ProductEntity>) {
    ProductDataBase.getInstance(context).productDao().insertAllProducts(products)
}

