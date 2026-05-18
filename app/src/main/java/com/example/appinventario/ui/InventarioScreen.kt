package com.example.appinventario.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appinventario.data.local.entity.ProductoEntity
import com.example.appinventario.viewmodel.ProductoViewModel

// --- COLORES BASE GEDS (Referencia para todo el paquete ui) ---
val NavalBlue = Color(0xFF1B365D)
val IndustrialOrange = Color(0xFFE67E22)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventarioScreen(
    viewModel: ProductoViewModel,
    onLogout: () -> Unit,
    onMenuClick: () -> Unit // Función para abrir el Drawer de la MainActivity
) {
    val productos by viewModel.productos.collectAsState()
    val isSyncing by viewModel.isSyncing.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("SISTEMA GEDS", style = MaterialTheme.typography.titleMedium, color = Color.White)
                        Text("Inventario Central", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.7f))
                    }
                },
                navigationIcon = {
                    // BOTÓN HAMBURGUESA
                    IconButton(onClick = onMenuClick) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú lateral", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.sincronizarManual() }, enabled = !isSyncing) {
                        if (isSyncing) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp)
                        } else {
                            Icon(Icons.Default.Refresh, contentDescription = "Sincronizar", tint = Color.White)
                        }
                    }
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Default.Logout, contentDescription = "Cerrar sesión", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = NavalBlue)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (productos.isEmpty()) {
                EmptyInventarioState()
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(productos) { producto ->
                        ProductoCard(producto)
                    }
                }
            }
        }
    }
}

@Composable
fun ProductoCard(producto: ProductoEntity) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.nombre.uppercase(),
                    fontWeight = FontWeight.ExtraBold,
                    color = NavalBlue,
                    fontSize = 16.sp
                )
                // CORRECCIÓN 1: Cambiamos 'producto.id' por 'producto.sku'
                Text(
                    text = "SKU: ${producto.sku}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                // CORRECCIÓN 2: Cambiamos 'producto.stock' por 'producto.stockActual'
                Text(
                    text = "${producto.stockActual}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (producto.stockActual <= 5) Color.Red else NavalBlue
                )
                Text(
                    text = "UNIDADES",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }
        }
    }
}
@Composable
fun EmptyInventarioState() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.Inventory2,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = Color.LightGray
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "Almacén vacío",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray
        )
        Text(
            "Sincroniza para recibir datos",
            style = MaterialTheme.typography.bodySmall,
            color = Color.LightGray
        )
    }
}