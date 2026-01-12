package com.example.medidoresapp.data.entity

// Importa las anotaciones de Room
import androidx.room.Entity
import androidx.room.PrimaryKey

// @Entity indica que esta clase representa una tabla en la base de datos
// tableName define el nombre real de la tabla
@Entity(tableName = "mediciones")
data class MedicionEntity(

    // Clave primaria de la tabla
    // autoGenerate = true → Room genera el ID automáticamente
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    // Tipo de medición (Agua, Luz, Gas, etc.)
    val tipo: String,

    // Valor numérico registrado por el medidor
    val valor: Double,

    // Fecha de la medición en formato timestamp (Long)
    val fecha: Long,

    // Observación opcional
    // Puede ser null si el usuario no ingresa comentario
    val observacion: String?
)
