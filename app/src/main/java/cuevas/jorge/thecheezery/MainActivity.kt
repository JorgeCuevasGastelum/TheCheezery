package cuevas.jorge.thecheezery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cuevas.jorge.thecheezery.data.CombosDAO
import cuevas.jorge.thecheezery.data.DatabaseHelper
import cuevas.jorge.thecheezery.data.ProductDAO
import cuevas.jorge.thecheezery.screens.AddComboScreen
import cuevas.jorge.thecheezery.screens.AddProductScreen
import cuevas.jorge.thecheezery.screens.CombosScreen
import cuevas.jorge.thecheezery.screens.MenuScreen
import cuevas.jorge.thecheezery.screens.ShowProductsScreen
import cuevas.jorge.thecheezery.screens.WelcomeScreen
import cuevas.jorge.thecheezery.ui.theme.TheCheezeryTheme
import cuevas.jorge.thecheezery.viewmodel.CombosViewModel
import cuevas.jorge.thecheezery.viewmodel.ProductsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dbHelper = DatabaseHelper(this)
        val productDAO = ProductDAO(dbHelper)
        val combosDAO = CombosDAO(dbHelper)
        val productsViewModel = ProductsViewModel(productDAO, this)
        val combosViewModel = CombosViewModel(combosDAO, this)

        enableEdgeToEdge()
        setContent {
            TheCheezeryTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(navController = navController, startDestination = "welcome") {
                        composable("welcome") {
                            WelcomeScreen(onGetStarted = { navController.navigate("menu") })
                        }
                        composable("menu") {
                            MenuScreen(
                                onHotDrinks = { navController.navigate("products/Hot drinks") },
                                onColdDrinks = { navController.navigate("products/Cold drinks") },
                                onSalties = { navController.navigate("products/Salties") },
                                onSweets = { navController.navigate("products/Sweets") },
                                onCombos = { navController.navigate("combos") },
                                onAddProduct = { navController.navigate("addProduct") }
                            )
                        }
                        composable("products/{type}") { backStackEntry ->
                            val type = backStackEntry.arguments?.getString("type") ?: "Hot drinks"
                            ShowProductsScreen(
                                innerPadding = innerPadding,
                                type = type,
                                viewModel = productsViewModel
                            )
                        }
                        composable("addProduct") {
                            AddProductScreen(
                                innerPadding = innerPadding,
                                viewModel = productsViewModel
                            )
                        }
                        composable("combos") {
                            CombosScreen(
                                innerPadding = innerPadding,
                                combosViewModel = combosViewModel,
                                onAddCombo = { navController.navigate("addCombo") }
                            )
                        }
                        composable("addCombo") {
                            AddComboScreen(
                                innerPadding = innerPadding,
                                productsViewModel = productsViewModel,
                                combosViewModel = combosViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}
