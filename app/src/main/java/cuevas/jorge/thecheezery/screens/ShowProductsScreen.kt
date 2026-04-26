package cuevas.jorge.thecheezery.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cuevas.jorge.thecheezery.R
import cuevas.jorge.thecheezery.domain.Product
import cuevas.jorge.thecheezery.ui.theme.Pinky
import cuevas.jorge.thecheezery.viewmodel.ProductsViewModel

@Composable
fun ShowProductsScreen(innerPadding: PaddingValues, type: String, viewModel: ProductsViewModel) {
    val products by remember(type) {
        mutableStateOf(viewModel.getProductsByType(type))
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
    ) {
        Text(
            text = type,
            color = Pinky,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
        if (products.isEmpty()) {
            Text(
                text = "No products found for this category.",
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(products) { product ->
                    ProductItem(product)
                }
            }
        }
    }
}

@Composable
fun ProductItem(product: Product) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.muffin),
            contentDescription = "muffin",
            modifier = Modifier.size(60.dp)
        )
        Column(modifier = Modifier.fillMaxWidth(0.7f)) {
            Text(text = "${product.name}", fontWeight = FontWeight.SemiBold)
            Text(text = "${product.description}", fontSize = 13.sp)
        }
        Text(text = "$${product.price}", fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun ProductItemPreview() {
    ProductItem(Product(1, "Latte", 45f, null, "Rich espresso with steamed milk", "Hot drinks"))
}
