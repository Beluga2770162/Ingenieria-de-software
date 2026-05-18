package com.example.appinventario.ui.navigation

// En ui.navigation.Screen.kt
sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Inventario : Screen("inventario")
    object Proveedores : Screen("proveedores") // <--- NUEVA
    object Recepciones : Screen("recepciones") // <--- NUEVA
}
