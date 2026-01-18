package com.example.registros_medidores_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.registros_medidores_app.model.RegistroMedidor
import kotlinx.coroutines.flow.Flow

@Dao
interface MedidorDao {

    @Query("SELECT * FROM registros_table ORDER BY id DESC")
    fun obtenerRegistros(): Flow<List<RegistroMedidor>>

    @Insert
    suspend fun insertarRegistro(registro: RegistroMedidor)
}