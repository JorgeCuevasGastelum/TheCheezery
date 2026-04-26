package cuevas.jorge.thecheezery.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import cuevas.jorge.thecheezery.data.ProductDAO
import cuevas.jorge.thecheezery.domain.Product

class ProductsViewModel(private val dao: ProductDAO, private val context: Context) : ViewModel() {

    var productsListState by mutableStateOf(value = listOf<Product>())

    init {
        getAllProducts()
    }

    fun saveProduct(product: Product) {
        val newProduct = dao.insertProduct(product)
        if (newProduct != -1L) {
            Toast.makeText(context, "Producto guardado", Toast.LENGTH_SHORT).show()
            getAllProducts()
        } else {
            Toast.makeText(context, "Hubo un error al guardar", Toast.LENGTH_SHORT).show()
        }
    }

    fun getAllProducts() {
        productsListState = dao.getAllProducts()
    }

    fun getProductsByType(type: String): List<Product> {
        return dao.getProductsByType(type)
    }
}
