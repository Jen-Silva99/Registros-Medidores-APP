package com.example.registros_medidores_app.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "registros_table")
data class RegistroMedidor(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val medidor: String,
    val fecha: String,
    val valor: Int
)