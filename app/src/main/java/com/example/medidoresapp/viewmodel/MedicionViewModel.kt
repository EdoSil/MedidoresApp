package com.example.medidoresapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.medidoresapp.data.database.MedidoresDatabase
import com.example.medidoresapp.data.entity.MedicionEntity
import com.example.medidoresapp.data.repository.MedicionRepository
import com.example.medidoresapp.model.Medicion
import com.example.medidoresapp.ui.state.MedicionUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/**
 * ViewModel principal de Mediciones.
 *
 * - Mantiene el estado de la UI
 * - Se comunica SOLO con el Repository
 * - NO conoce Room directamente
 * - NO usa datos fake
 */
class MedicionViewModel(
    database: MedidoresDatabase
) : ViewModel() {

    /**
     * Repository que encapsula el acceso a Room.
     * El ViewModel nunca usa el DAO directamente.
     */
    private val repository = MedicionRepository(
        database.medicionDao()
    )

    /**
     * Estado interno mutable.
     * Solo el ViewModel puede modificarlo.
     */
    private val _uiState = MutableStateFlow(MedicionUiState())

    /**
     * Estado expuesto a la UI (solo lectura).
     * Compose observa este StateFlow.
     */
    val uiState: StateFlow<MedicionUiState> = _uiState.asStateFlow()

    /**
     * init se ejecuta una sola vez cuando se crea el ViewModel.
     * Aquí comenzamos a observar los datos reales de Room.
     */
    init {
        observarMediciones()
    }

    /**
     * Observa el Flow que viene desde Room a través del Repository.
     * Cada cambio en la base de datos actualiza automáticamente la UI.
     */
    private fun observarMediciones() {
        viewModelScope.launch {

            repository.obtenerMediciones()
                .collectLatest { lista ->

                    _uiState.value = MedicionUiState(
                        mediciones = lista,
                        cargando = false,
                        error = null
                    )
                }
        }
    }

    /**
     * Inserta una nueva medición en la base de datos.
     * Al insertarse, Room emite el cambio y la UI se actualiza sola.
     */
    fun agregarMedicion(medicion: Medicion) {
        viewModelScope.launch {
            repository.insertar(medicion)
        }
    }


}



