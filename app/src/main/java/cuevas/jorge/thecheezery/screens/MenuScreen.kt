package cuevas.jorge.thecheezery.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cuevas.jorge.thecheezery.R
import cuevas.jorge.thecheezery.ui.theme.Brighter_Pink
import cuevas.jorge.thecheezery.ui.theme.Less_Purple
import cuevas.jorge.thecheezery.ui.theme.Pinky
import cuevas.jorge.thecheezery.ui.theme.Very_purple

@Composable
fun MenuScreen(
    onHotDrinks: () -> Unit,
    onColdDrinks: () -> Unit,
    onSalties: () -> Unit,
    onSweets: () -> Unit,
    onCombos: () -> Unit,
    onAddProduct: () -> Unit
) {
    val firstGradient = Brush.verticalGradient(listOf(Brighter_Pink, Pinky))
    val secondGradient = Brush.verticalGradient(listOf(Pinky, Less_Purple))
    val thirdGradient = Brush.verticalGradient(listOf(Less_Purple, Very_purple))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.grupo2),
            contentDescription = "The Cheezery",
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(160.dp)
                .padding(top = 8.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(Modifier.height(8.dp))

        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
            Row(modifier = Modifier.fillMaxWidth().height(90.dp).padding(4.dp)) {
                MenuButton("Hot drinks", firstGradient, Modifier.weight(1f), onHotDrinks)
                Spacer(Modifier.width(10.dp))
                MenuButton("Cold drinks", firstGradient, Modifier.weight(1f), onColdDrinks)
            }
            Row(modifier = Modifier.fillMaxWidth().height(90.dp).padding(4.dp)) {
                MenuButton("Salties", secondGradient, Modifier.weight(1f), onSalties)
                Spacer(Modifier.width(10.dp))
                MenuButton("Sweets", secondGradient, Modifier.weight(1f), onSweets)
            }
            Row(modifier = Modifier.fillMaxWidth().height(90.dp).padding(4.dp)) {
                MenuButton("Combos", thirdGradient, Modifier.weight(1f), onCombos)
                Spacer(Modifier.width(10.dp))
                MenuButton("Add new product", thirdGradient, Modifier.weight(1f), onAddProduct)
            }
        }
    }
}

@Composable
private fun MenuButton(
    label: String,
    gradient: Brush,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .background(gradient)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
    MenuScreen(
        onHotDrinks = {},
        onColdDrinks = {},
        onSalties = {},
        onSweets = {},
        onCombos = {},
        onAddProduct = {}
    )
}
