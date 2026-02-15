package com.example.myapplication.presentation

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.example.myapplication.data.Repository
import com.example.myapplication.data.datasource.local.LocalDataSource
import com.example.myapplication.presentation.product.view.details.ProductDetailsScreen
import com.example.myapplication.presentation.product.view.fav.FavMoviesScreen
import com.example.myapplication.presentation.product.view.product.ProductListScreen
import com.example.myapplication.presentation.product.viewmodel.product.ProductFactory
import com.example.myapplication.presentation.product.viewmodel.product.ProductViewModel
import com.example.myapplication.presentation.theme.MyApplicationTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    lateinit var viewModel: ProductViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val localDataSource = LocalDataSource(context = applicationContext)
            val repository = Repository(localDataSource)
            val factory = ProductFactory(repository)
            viewModel  = viewModel(factory = factory)
            MyApplicationTheme {
                val navController = rememberNavController() //1

                Scaffold(modifier = Modifier.Companion.fillMaxSize()) { innerPadding ->
                    NavHost(   //2
                        navController = navController,
                        startDestination = "productList",
                        modifier = Modifier.Companion.padding(innerPadding)
                    ) {
                        composable("productList") {
                            ProductListScreen(
                                viewModel = viewModel,
                                onProductClick = { productId ->
                                    navController.navigate("productDetails/$productId")
                                },
                                onProductClickFavourites = {
                              navController.navigate("favourite")
                                }

                            )
                        }
                        composable("favourite")
                        {
                            FavMoviesScreen(
                                viewModel = viewModel,

                                )
                        }

                        composable("productDetails/{productId}") { backStackEntry ->
                            val productId =
                                backStackEntry.arguments?.getString("productId")?.toIntOrNull()
                            productId?.let {
                                ProductDetailsScreen(
                                    viewModel = viewModel,
                                    productId = it,
                                    onBackClick = { navController.popBackStack() },
                                 )
                            }
                        }

                        }
                    }
                }
            }


        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val myRequest: OneTimeWorkRequest =
            OneTimeWorkRequestBuilder<MyWorker>()
                .setConstraints(constraints)
                .build()

        WorkManager.Companion.getInstance(this).enqueueUniqueWork(
            "getProduct",
            ExistingWorkPolicy.KEEP,
            myRequest
        )

        WorkManager.Companion.getInstance(this)
            .getWorkInfoByIdLiveData(myRequest.id)
            .observe(this) { workInfo ->
                if (workInfo?.state == WorkInfo.State.SUCCEEDED) {
                    Log.i("datainh", "Worker succeeded, loading data...")

                    lifecycleScope.launch(Dispatchers.IO) {
                        viewModel.allProducts()

/*
                        val productsFromLocal = ProductDataBase.Companion.getInstance(applicationContext)
                            .productDao()
                            .getAllProducts()
                       // val productsFromRemote  = ProductR
*/
                       /*
                        withContext(Dispatchers.Main) {

                            /*
                            productState.clear()
                            productState.addAll(productsFromLocal)*/

                        }

                        */
                    }
                }
            }


    }
}