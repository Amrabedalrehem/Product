package com.example.myapplication.presentation.product.viewmodel.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.Repository
import com.example.myapplication.data.model.product.ProductEntity
import com.example.myapplication.data.model.product.ProductResponse
import com.example.myapplication.presentation.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collectLatest

class ProductViewModel(
    private val repository: Repository
) : ViewModel() {

    private val _favourite = MutableStateFlow<UiState<List<ProductEntity>>>(UiState.Loading)
    val favourite: StateFlow<UiState<List<ProductEntity>>> = _favourite

    private val _product =
        MutableStateFlow<UiState<ProductResponse>>(UiState.Loading)
    val product: StateFlow<UiState<ProductResponse>> = _product

    //-------------------

    private val _products =
        MutableStateFlow<UiState<List<ProductEntity>>>(UiState.Loading)
    val products: StateFlow<UiState<List<ProductEntity>>> = _products

    fun allProducts() {
        viewModelScope.launch {
            repository.getAllProducts().collectLatest { list ->
                _products.value = if (list.isEmpty()) {
                    UiState.Error("No products found")
                } else {
                    UiState.Success(list)
                }
            }
        }
    }

    fun addFavourites(product: ProductEntity) {
        viewModelScope.launch {
            repository.insertFavourite(product)
        }
    }

    fun deleteFavourite(productId: Int) {
        viewModelScope.launch {
            repository.deleteFavourite(productId)
        }

    }

    fun getAllFavourites() {
        viewModelScope.launch {
            repository.getAllFavourites().collectLatest { list ->
                _favourite.value = if (list.isEmpty()) {
                    UiState.Error("No favourites found")
                } else {
                    UiState.Success(list)
                }
            }
        }
    }

    fun getProductsFromApi() {
        viewModelScope.launch {
            _product.value = UiState.Loading
            val response = repository.getProducts()
            _product.value = if (response != null) {
                UiState.Success(response)
            } else {
                UiState.Error("Error fetching products")
            }
        }
    }

    fun updateFavourite(productId: Int, value: Boolean) {
        viewModelScope.launch {
            repository.updateFavourite(productId, value)
        }

    }


    fun insertAllProducts(products: List<ProductEntity>) {
        viewModelScope.launch {
            repository.insertAllProducts(products)
        }
    }


    init {
        allProducts()
        getAllFavourites()
    }
}

class ProductFactory(private val repository: Repository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ProductViewModel(repository) as T
    }
}


