package com.example.foodorderapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.foodorderapp.ui.theme.FoodOrderAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodOrderAppTheme {
                FoodOrderApp()
            }
        }
    }
}

@Composable
fun FoodOrderApp() {
    val navController = rememberNavController()

    // State utama - mutableStateListOf agar reactive
    val menuItems: SnapshotStateList<MenuItem> = remember {
        mutableStateListOf(*dummyMenuItems.toTypedArray())
    }

    // Fungsi increase quantity
    fun increaseQuantity(id: Int) {
        val index = menuItems.indexOfFirst { it.id == id }
        if (index != -1) {
            menuItems[index] = menuItems[index].copy(quantity = menuItems[index].quantity + 1)
        }
    }

    // Fungsi decrease quantity (tidak boleh negatif)
    fun decreaseQuantity(id: Int) {
        val index = menuItems.indexOfFirst { it.id == id }
        if (index != -1 && menuItems[index].quantity > 0) {
            menuItems[index] = menuItems[index].copy(quantity = menuItems[index].quantity - 1)
        }
    }

    NavHost(navController = navController, startDestination = "menu") {

        composable("menu") {
            MenuListScreen(
                menuItems = menuItems,
                onItemClick = { item ->
                    navController.navigate("detail/${item.id}")
                },
                onIncrease = { id -> increaseQuantity(id) },
                onDecrease = { id -> decreaseQuantity(id) }
            )
        }

        composable("detail/{itemId}") { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId")?.toIntOrNull()
            val item = menuItems.find { it.id == itemId }
            if (item != null) {
                MenuDetailScreen(
                    item = item,
                    onIncrease = { increaseQuantity(item.id) },
                    onDecrease = { decreaseQuantity(item.id) },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}