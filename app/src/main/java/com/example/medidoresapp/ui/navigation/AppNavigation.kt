package com.example.medidoresapp.ui.navigation
// Paquete encargado de centralizar la navegación de la app

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
// Permite definir funciones @Composable

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
// Componentes de Navigation para Compose

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.medidoresapp.data.database.MedidoresDatabase
// Permite obtener ViewModels ligados al lifecycle correcto

import com.example.medidoresapp.ui.screens.ListaMedicionesScreen
import com.example.medidoresapp.ui.screens.RegistroMedicionScreen
import com.example.medidoresapp.viewmodel.MedicionViewModel
import com.example.medidoresapp.viewmodel.MedicionViewModelFactory

// Importamos las pantallas y el ViewModel que vamos a compartir

@Composable
fun AppNavigation() {

    // Controlador de navegación
    val navController = rememberNavController()

    // Contexto Android
    val context = LocalContext.current

    // Base de datos (singleton)
    val database = MedidoresDatabase.getDatabase(context)

    // Factory que sabe cómo crear MedicionViewModel
    val factory = MedicionViewModelFactory(database)

    // ViewModel creado CORRECTAMENTE usando Factory
    val medicionViewModel: MedicionViewModel =
        viewModel(factory = factory)

    // Grafo de navegación
    NavHost(
        navController = navController,
        startDestination = Routes.LISTA
    ) {

        composable(Routes.LISTA) {
            ListaMedicionesScreen(
                viewModel = medicionViewModel,
                onAgregarClick = {
                    navController.navigate(Routes.REGISTRO)
                }
            )
        }

        composable(Routes.REGISTRO) {
            RegistroMedicionScreen(
                viewModel = medicionViewModel,
                onGuardarClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}


