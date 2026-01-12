package com.example.medidoresapp.ui.screens
// Paquete que contiene las pantallas (screens) de la aplicación

import androidx.compose.foundation.layout.fillMaxSize // Permite que un componente ocupe toda la pantalla
import androidx.compose.foundation.layout.padding // Aplica márgenes internos
import androidx.compose.foundation.lazy.LazyColumn // Lista vertical eficiente
import androidx.compose.material3.ExperimentalMaterial3Api // Permite usar APIs experimentales de Material 3
import androidx.compose.material3.FloatingActionButton // Botón flotante de acción
import androidx.compose.material3.Scaffold // Estructura base de la pantalla
import androidx.compose.material3.Text // Componente para mostrar texto
import androidx.compose.material3.TopAppBar // Barra superior de la pantalla
import androidx.compose.runtime.Composable // Marca funciones que dibujan UI
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier // Permite modificar tamaño, padding y posición
import androidx.compose.ui.tooling.preview.Preview // Permite previsualizar la pantalla sin ejecutar la app
import com.example.medidoresapp.ui.theme.MedidoresAPPTheme // Tema visual de la aplicación
import com.example.medidoresapp.viewmodel.MedicionViewModel
import androidx.compose.foundation.lazy.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.example.medidoresapp.data.database.MedidoresDatabase
import com.example.medidoresapp.viewmodel.MedicionViewModelFactory



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaMedicionesScreen(
    viewModel: MedicionViewModel,
    onAgregarClick: () -> Unit) {
    // Estado observado por Compose (viene del ViewModel compartido)
    val state by viewModel.uiState.collectAsState()
    val dateFormatter = remember {
        java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Historial de Mediciones") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAgregarClick) {
                Text("+")
            }
        }
    ) { innerPadding ->

        when {
            state.cargando -> {
                Text(
                    text = "Cargando...",
                    modifier = Modifier.padding(innerPadding)
                )
            }

            state.error != null -> {
                Text(
                    text = "Error: ${state.error}",
                    modifier = Modifier.padding(innerPadding)
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    items(state.mediciones) { medicion ->
                        MedicionItem(
                            tipo = medicion.tipo,
                            valor = medicion.valor.toString(),
                            fecha = dateFormatter.format(java.util.Date(medicion.fecha))
                        )
                    }
                }
            }
        }
    }
}




@Preview(showBackground = true) // Previsualización de la pantalla sin ejecutar la app
@Composable
fun ListaMedicionesScreenPreview() {
    MedidoresAPPTheme { // Aplica el tema visual real de la aplicación
        ListaMedicionesScreen(
            viewModel = viewModel(),
            onAgregarClick = {} // Acción vacía solo para el Preview
        )
    }
}
