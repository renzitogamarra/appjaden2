package com.jaden.appjaden.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jaden.appjaden.network.Product
import com.jaden.appjaden.network.RetrofitClient
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun cargarProductos() {
        if (_products.value != null) return // ya cargados
        _loading.value = true
        _error.value = null
        viewModelScope.launch {
            try {
                val respuesta = RetrofitClient.api.getProducts(0)
                _products.value = respuesta.products.filter { it.price > 100 }
            } catch (e: Exception) {
                _error.value = "No se pudo cargar la información. Revisa tu conexión."
            } finally {
                _loading.value = false
            }
        }
    }
}
