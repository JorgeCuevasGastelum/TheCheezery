package cuevas.jorge.thecheezery.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cuevas.jorge.thecheezery.domain.Combo
import cuevas.jorge.thecheezery.ui.theme.Pinky
import cuevas.jorge.thecheezery.viewmodel.CombosViewModel
import cuevas.jorge.thecheezery.viewmodel.ProductsViewModel

@Composable
fun AddComboScreen(
    innerPadding: PaddingValues,
    productsViewModel: ProductsViewModel,
    combosViewModel: CombosViewModel
) {
    var comboName by remember { mutableStateOf("") }
    var comboPrice by remember { mutableStateOf("") }
    val allProducts = productsViewModel.productsListState
    val selectedProductIds = remember { mutableStateOf(setOf<Int>()) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Add a new combo", color = Pinky, fontSize = 26.sp)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = comboName,
            onValueChange = { comboName = it },
            label = { Text("Combo name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = comboPrice,
            onValueChange = { comboPrice = it },
            label = { Text("Price") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        Text("Select products for this combo:", fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        allProducts.forEach { product ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = selectedProductIds.value.contains(product.id),
                    onCheckedChange = { checked ->
                        selectedProductIds.value = if (checked) {
                            selectedProductIds.value + product.id
                        } else {
                            selectedProductIds.value - product.id
                        }
                    }
                )
                Text("${product.name} — $${product.price}")
            }
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                val combo = Combo(
                    name = comboName,
                    price = comboPrice.toFloatOrNull() ?: 0f
                )
                combosViewModel.saveCombo(combo, selectedProductIds.value.toList())
                comboName = ""
                comboPrice = ""
                selectedProductIds.value = emptySet()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Pinky)
        ) {
            Text("Save Combo", color = Color.White)
        }
    }
}
