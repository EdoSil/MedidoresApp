package com.example.medidoresapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.medidoresapp.data.database.MedidoresDatabase

/**
 * Factory para crear MedicionViewModel.
 *
 * Se usa porque el ViewModel tiene parámetros
 * (en este caso, la base de datos).
 */
class MedicionViewModelFactory(
    private val database: MedidoresDatabase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(MedicionViewModel::class.java)) {
            return MedicionViewModel(database) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
