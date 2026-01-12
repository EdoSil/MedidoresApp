package com.example.medidoresapp.ui.state
import com.example.medidoresapp.model.Medicion

data class MedicionUiState(
    val mediciones: List<Medicion> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)