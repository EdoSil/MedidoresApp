package com.example.medidoresapp.model

data class Medicion(
    val id: Long = 0L,
    val valor: Double,
    val fecha: Long,
    val tipo: String,
    val observacion: String? = null
)