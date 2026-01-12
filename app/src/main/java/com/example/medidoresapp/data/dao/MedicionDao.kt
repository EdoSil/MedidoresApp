package com.example.medidoresapp.data.dao

// Importaciones necesarias para Room
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.medidoresapp.data.entity.MedicionEntity
import kotlinx.coroutines.flow.Flow

// @Dao indica que esta interfaz define operaciones sobre la base de datos
@Dao
interface MedicionDao {

    // Inserta una nueva medición en la tabla "mediciones"
    // suspend → se ejecuta en una corrutina (no bloquea la UI)
    @Insert
    suspend fun insertar(medicion: MedicionEntity)

    // Consulta que obtiene todas las mediciones ordenadas por fecha (más reciente primero)
    // Retorna un Flow para que la UI se actualice automáticamente cuando cambian los datos
    @Query("SELECT * FROM mediciones ORDER BY fecha DESC")
    fun obtenerMediciones(): Flow<List<MedicionEntity>>
}
