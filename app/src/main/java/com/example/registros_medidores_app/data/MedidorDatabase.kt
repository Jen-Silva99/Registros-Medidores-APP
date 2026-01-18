package com.example.registros_medidores_app.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.registros_medidores_app.model.RegistroMedidor

@Database(entities = [RegistroMedidor::class], version = 1, exportSchema = false)
abstract class MedidorDatabase : RoomDatabase() {

    abstract fun medidorDao(): MedidorDao

        companion object {
        @Volatile
        private var INSTANCE: MedidorDatabase? = null

        fun getDatabase(context: Context): MedidorDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MedidorDatabase::class.java,
                    "medidor_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}