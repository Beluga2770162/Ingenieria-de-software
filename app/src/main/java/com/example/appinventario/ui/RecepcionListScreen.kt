package com.example.appinventario.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appinventario.data.local.entity.EmbarqueEntity
import com.example.appinventario.viewmodel.EmbarqueViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecepcionListScreen(
    viewModel: EmbarqueViewModel,
    onNuevoEmbarque: () -> Unit,
    onMenuClick: () -> Unit // Parámetro para abrir el Drawer
) {
    val embarques by viewModel.listaEmbarques.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "HISTORIAL DE RECEPCIONES",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    // Botón para abrir el menú lateral
                    IconButton(onClick = onMenuClick) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = NavalBlue // Se asume definido en InventarioScreen.kt
                )
            )
        },
        floatingActionButton = {
            LargeFloatingActionButton(
                onClick = onNuevoEmbarque,
                containerColor = IndustrialOrange, // Se asume definido en InventarioScreen.kt
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Nueva Recepción")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (embarques.isEmpty()) {
                EmptyState(mensaje = "No hay embarques registrados aún")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(embarques) { embarque ->
                        EmbarqueCard(embarque)
                    }
                }
            }
        }
    }
}

@Composable
fun EmbarqueCard(embarque: EmbarqueEntity) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "GUÍA: ${embarque.numeroGuia}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = NavalBlue
                )
                Text(
                    text = "Fecha: ${embarque.fecha}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

            Surface(
                color = IndustrialOrange.copy(alpha = 0.1f),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = embarque.estado,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    color = IndustrialOrange,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
 fun EmptyState(mensaje: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.Inventory,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = Color.LightGray
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = mensaje, color = Color.Gray)
    }
}