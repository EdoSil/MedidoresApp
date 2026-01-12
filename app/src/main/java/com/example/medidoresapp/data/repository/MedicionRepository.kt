package com.example.medidoresapp.data.repository

import com.example.medidoresapp.data.dao.MedicionDao
import com.example.medidoresapp.data.entity.MedicionEntity
import com.example.medidoresapp.model.Medicion
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Repository:
 * - Encapsula el acceso a Room
 * - Convierte Entity ↔ Modelo de dominio
 * - Es la ÚNICA capa que conoce el DAO
 */
class MedicionRepository(
    private val medicionDao: MedicionDao
) {

    /**
     * Obtiene todas las mediciones desde la BD.
     *
     * Room entrega Flow<List<MedicionEntity>>
     * Aquí lo transformamos a Flow<List<Medicion>>
     * que es lo que usa la UI.
     */
    fun obtenerMediciones(): Flow<List<Medicion>> {
        return medicionDao.obtenerMediciones().map { listaEntity ->

            // Convertimos cada Entity a Medicion
            listaEntity.map { entity ->
                Medicion(
                    id = entity.id,
                    tipo = entity.tipo,
                    valor = entity.valor,
                    fecha = entity.fecha,
                    observacion = entity.observacion
                )
            }
        }
    }

    /**
     * Inserta una nueva medición en la BD.
     * Recibe un modelo de dominio (Medicion),
     * lo convierte a Entity y lo guarda.
     */
    suspend fun insertar(medicion: Medicion) {

        val entity = MedicionEntity(
            id = medicion.id,
            tipo = medicion.tipo,
            valor = medicion.valor,
            fecha = medicion.fecha,
            observacion = medicion.observacion
        )

        medicionDao.insertar(entity)
    }
}
