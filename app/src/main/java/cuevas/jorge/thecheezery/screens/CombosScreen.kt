package cuevas.jorge.thecheezery.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cuevas.jorge.thecheezery.ui.theme.Pinky
import cuevas.jorge.thecheezery.viewmodel.CombosViewModel

@Composable
fun CombosScreen(
    innerPadding: PaddingValues,
    combosViewModel: CombosViewModel,
    onAddCombo: () -> Unit
) {
    val combos = combosViewModel.combosListState

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Combos", color = Pinky, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Button(
                onClick = onAddCombo,
                colors = ButtonDefaults.buttonColors(containerColor = Pinky)
            ) {
                Text("+ Add combo", color = Color.White)
            }
        }
        HorizontalDivider()
        if (combos.isEmpty()) {
            Text(
                text = "No combos yet. Add one!",
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(combos) { combo ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(combo.name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                        Text("$${combo.price}", color = Pinky, fontWeight = FontWeight.Bold)
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}
