package cuevas.jorge.thecheezery.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cuevas.jorge.thecheezery.data.database.entity.ProductEntity
import cuevas.jorge.thecheezery.data.repository.CheezeryRepository
import cuevas.jorge.thecheezery.domain.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProductsViewModel(
    private val repository: CheezeryRepository,
    private val context: Context
) : ViewModel() {

    var productsListState by mutableStateOf(value = listOf<Product>())

    init {
        viewModelScope.launch {
            repository.getAllProducts().collect { entities ->
                productsListState = entities.map { it.toProduct() }
            }
        }
    }

    fun saveProduct(product: Product) {
        viewModelScope.launch(Dispatchers.IO) {
            val newId = repository.insertProduct(product.toEntity())
            launch(Dispatchers.Main) {
                if (newId != -1L) {
                    Toast.makeText(context, "Producto guardado", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Hubo un error al guardar", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun getProductsByType(type: String): List<Product> {
        return productsListState.filter { it.type == type }
    }

    // Mapper helpers

    private fun ProductEntity.toProduct() = Product(id, name, price, image, description, type)

    private fun Product.toEntity() = ProductEntity(
        id = id, name = name, price = price,
        image = image, description = description, type = type
    )
}
