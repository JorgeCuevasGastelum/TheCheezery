package cuevas.jorge.thecheezery.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import cuevas.jorge.thecheezery.data.CombosDAO
import cuevas.jorge.thecheezery.domain.Combo
import cuevas.jorge.thecheezery.domain.ComboWithProducts
import cuevas.jorge.thecheezery.domain.ProductsCombo

class CombosViewModel(private val dao: CombosDAO, private val context: Context) : ViewModel() {

    var combosListState by mutableStateOf(value = listOf<Combo>())
    var selectedComboWithProducts by mutableStateOf<ComboWithProducts?>(null)

    init {
        getAllCombos()
    }

    fun saveCombo(combo: Combo, productIds: List<Int>) {
        val newComboId = dao.insertCombo(combo)
        if (newComboId != -1L) {
            productIds.forEach { productId ->
                dao.insertProductCombo(ProductsCombo(productId = productId, comboId = newComboId.toInt()))
            }
            Toast.makeText(context, "Combo guardado", Toast.LENGTH_SHORT).show()
            getAllCombos()
        } else {
            Toast.makeText(context, "Hubo un error al guardar el combo", Toast.LENGTH_SHORT).show()
        }
    }

    fun getAllCombos() {
        combosListState = dao.getAllCombos()
    }

    fun loadComboWithProducts(comboId: Int) {
        selectedComboWithProducts = dao.getComboWithProducts(comboId)
    }
}
