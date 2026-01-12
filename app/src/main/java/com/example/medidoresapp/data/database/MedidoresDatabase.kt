package com.example.medidoresapp.data.database

// Importaciones de Room
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Importamos la Entity y el DAO que formarán parte de la BD
import com.example.medidoresapp.data.entity.MedicionEntity
import com.example.medidoresapp.data.dao.MedicionDao

/**
 * @Database
 * - entities: lista de tablas que tendrá la base de datos
 * - version: versión del esquema (se incrementa si cambia la estructura)
 * - exportSchema: false evita generar archivos extra (ok para proyectos académicos)
 */
@Database(
    entities = [MedicionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MedidoresDatabase : RoomDatabase() {

    /**
     * Este método le dice a Room:
     * "Esta base de datos tiene un DAO llamado MedicionDao"
     *
     * Room genera automáticamente la implementación.
     */
    abstract fun medicionDao(): MedicionDao

    companion object {

        // Instancia única (Singleton)
        // Volatile garantiza visibilidad entre hilos
        @Volatile
        private var INSTANCE: MedidoresDatabase? = null

        /**
         * Devuelve la instancia única de la base de datos.
         * Si no existe, la crea.
         */
        fun getDatabase(context: Context): MedidoresDatabase {
            return INSTANCE ?: synchronized(this) {

                // Crea la base de datos usando Room
                val instance = Room.databaseBuilder(
                    context.applicationContext,   // Contexto de aplicación
                    MedidoresDatabase::class.java, // Clase de la BD
                    "medidores_database"           // Nombre del archivo físico
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
