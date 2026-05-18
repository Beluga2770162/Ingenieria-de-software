package com.example.appinventario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appinventario.data.local.database.AppDatabase
import com.example.appinventario.data.local.session.SessionManager
import com.example.appinventario.data.remote.RetrofitClient
import com.example.appinventario.data.repository.EmbarqueRepository
import com.example.appinventario.data.repository.ProductoRepository
import com.example.appinventario.data.repository.ProveedorRepository
import com.example.appinventario.ui.*
import com.example.appinventario.ui.navigation.Screen
import com.example.appinventario.viewmodel.EmbarqueViewModel
import com.example.appinventario.viewmodel.ProductoViewModel
import com.example.appinventario.viewmodel.ProveedorViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inicialización de la Base de Datos y Repositorios
        val database = AppDatabase.getDatabase(this)
        val apiService = RetrofitClient.instance

        val productoRepo = ProductoRepository(database.productoDao(), apiService)
        val proveedorRepo = ProveedorRepository(database.proveedorDao())
        val embarqueRepo = EmbarqueRepository(database.embarqueDao())

        val sessionManager = SessionManager(this)

        // Sincronización inicial de productos
        lifecycleScope.launch {
            productoRepo.sincronizarConServidor()
        }

        setContent {
            val navController = rememberNavController()
            val isLoggedIn by sessionManager.isLoggedIn.collectAsState(initial = null)
            val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
            val scope = rememberCoroutineScope()

            // Color institucional del sistema GEDS
            val navalBlue = Color(0xFF1B365D)

            if (isLoggedIn != null) {
                if (isLoggedIn == false) {
                    // Flujo de Login (Fuera del Drawer por seguridad)
                    LoginScreen(onLoginSuccess = {
                        lifecycleScope.launch {
                            sessionManager.setLoggedIn(true)
                            navController.navigate(Screen.Inventario.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    })
                } else {
                    // App Principal con Menú Lateral (Drawer)
                    ModalNavigationDrawer(
                        drawerState = drawerState,
                        drawerContent = {
                            ModalDrawerSheet(
                                drawerContainerColor = navalBlue, // SOLUCIÓN AL ERROR DE MATERIAL 3
                                modifier = Modifier.width(300.dp)
                            ) {
                                Spacer(Modifier.height(24.dp))
                                Text(
                                    "PANEL DE CONTROL GEDS",
                                    modifier = Modifier.padding(16.dp),
                                    color = Color.White,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                HorizontalDivider(color = Color.White.copy(alpha = 0.2f))

                                // Items del Menú (Llaman a la función Composable de abajo)
                                DrawerItem("Inventario", Icons.Default.Inventory) {
                                    navController.navigate(Screen.Inventario.route)
                                    scope.launch { drawerState.close() }
                                }
                                DrawerItem("Proveedores", Icons.Default.Business) {
                                    navController.navigate(Screen.Proveedores.route)
                                    scope.launch { drawerState.close() }
                                }
                                DrawerItem("Recepciones", Icons.Default.LocalShipping) {
                                    navController.navigate(Screen.Recepciones.route)
                                    scope.launch { drawerState.close() }
                                }

                                Spacer(Modifier.weight(1f))

                                // Botón de Salida / Cerrar Sesión
                                NavigationDrawerItem(
                                    label = { Text("Cerrar Sesión", color = Color.White) },
                                    selected = false,
                                    onClick = {
                                        lifecycleScope.launch {
                                            sessionManager.setLoggedIn(false)
                                            scope.launch { drawerState.close() }
                                        }
                                    },
                                    icon = { Icon(Icons.Default.Logout, null, tint = Color.White) },
                                    colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent),
                                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                                )
                            }
                        }
                    ) {
                        // NavHost Principal con las tres pantallas conectadas al menú hamburguesa
                        NavHost(
                            navController = navController,
                            startDestination = Screen.Inventario.route
                        ) {
                            composable(Screen.Inventario.route) {
                                val vm: ProductoViewModel = viewModelFactory { ProductoViewModel(productoRepo) }
                                InventarioScreen(
                                    viewModel = vm,
                                    onLogout = { lifecycleScope.launch { sessionManager.setLoggedIn(false) } },
                                    onMenuClick = { scope.launch { drawerState.open() } }
                                )
                            }

                            composable(Screen.Proveedores.route) {
                                val vm: ProveedorViewModel = viewModelFactory { ProveedorViewModel(proveedorRepo) }
                                ProveedorScreen(
                                    viewModel = vm,
                                    onMenuClick = { scope.launch { drawerState.open() } }
                                )
                            }

                            composable(Screen.Recepciones.route) {
                                val vm: EmbarqueViewModel = viewModelFactory { EmbarqueViewModel(embarqueRepo) }
                                RecepcionListScreen(
                                    viewModel = vm,
                                    onNuevoEmbarque = { /* Navegar a formulario más adelante */ },
                                    onMenuClick = { scope.launch { drawerState.open() } }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Función auxiliar @Composable para dibujar las opciones del menú lateral
    @Composable
    private fun DrawerItem(
        label: String,
        icon: androidx.compose.ui.graphics.vector.ImageVector,
        onClick: () -> Unit
    ) {
        NavigationDrawerItem(
            label = { Text(label, color = Color.White) },
            selected = false,
            onClick = onClick,
            icon = { Icon(icon, null, tint = Color.White) },
            colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent),
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
    }

    // Helper para inyectar Repositorios en ViewModels limpiamente desde Compose
    @Suppress("UNCHECKED_CAST")
    @Composable
    private inline fun <reified T : ViewModel> viewModelFactory(crossinline creator: () -> T): T {
        return ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T = creator() as T
        })[T::class.java]
    }
}