package com.example.medidoresapp
// Paquete principal de la aplicación

import android.os.Bundle // Manejo del ciclo de vida de la Activity
import androidx.activity.ComponentActivity // Activity base para Compose
import androidx.activity.compose.setContent // Permite definir UI con Compose
import androidx.activity.enableEdgeToEdge // Habilita el uso de pantalla completa
import androidx.compose.foundation.layout.fillMaxSize // Ocupa todo el tamaño disponible
import androidx.compose.material3.MaterialTheme // Acceso a colores y estilos del tema
import androidx.compose.material3.Surface // Contenedor base para la UI
import androidx.compose.runtime.Composable // Marca funciones composables
import androidx.compose.ui.Modifier // Permite modificar tamaño y layout
import com.example.medidoresapp.ui.navigation.AppNavigation // Controla la navegación de la app
import com.example.medidoresapp.ui.theme.MedidoresAPPTheme // Tema visual de la aplicación

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Permite que la app use toda la pantalla disponible
        setContent {
            MedidoresAPPTheme {
                // Punto de entrada de la UI en Compose
                MedidoresAPP()
            }
        }
    }
}

@Composable
fun MedidoresAPP() {
    // Contenedor raíz de la aplicación
    Surface(
        modifier = Modifier.fillMaxSize(), // La app ocupa toda la pantalla
        color = MaterialTheme.colorScheme.background // Color de fondo según el tema
    ) {
        // Se carga el sistema de navegación de la aplicación
        AppNavigation()
    }
}



