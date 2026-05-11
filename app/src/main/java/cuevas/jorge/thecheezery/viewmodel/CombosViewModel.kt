package cuevas.jorge.thecheezery.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cuevas.jorge.thecheezery.data.database.entity.ComboEntity
import cuevas.jorge.thecheezery.data.database.entity.ProductComboEntity
import cuevas.jorge.thecheezery.data.repository.CheezeryRepository
import cuevas.jorge.thecheezery.domain.Combo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CombosViewModel(
    private val repository: CheezeryRepository,
    private val context: Context
) : ViewModel() {

    var combosListState by mutableStateOf(value = listOf<Combo>())

    init {
        viewModelScope.launch {
            repository.getAllCombos().collect { entities ->
                combosListState = entities.map { it.toCombo() }
            }
        }
    }

    fun saveCombo(combo: Combo, productIds: List<Int>) {
        viewModelScope.launch(Dispatchers.IO) {
            val newComboId = repository.insertCombo(combo.toEntity())
            if (newComboId != -1L) {
                productIds.forEach { productId ->
                    repository.insertProductCombo(
                        ProductComboEntity(
                            productId = productId,
                            comboId = newComboId.toInt()
                        )
                    )
                }
                launch(Dispatchers.Main) {
                    Toast.makeText(context, "Combo guardado", Toast.LENGTH_SHORT).show()
                }
            } else {
                launch(Dispatchers.Main) {
                    Toast.makeText(context, "Hubo un error al guardar el combo", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // Mapper helpers

    private fun ComboEntity.toCombo() = Combo(id, name, price)

    private fun Combo.toEntity() = ComboEntity(id = id, name = name, price = price)
}
