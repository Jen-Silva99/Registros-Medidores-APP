package com.example.registros_medidores_app.viewmodel
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.registros_medidores_app.data.MedidorDatabase
import com.example.registros_medidores_app.model.RegistroMedidor
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class MedidorViewModel(application: Application) : AndroidViewModel(application) {

    private val database = MedidorDatabase.getDatabase(application)
    private val dao = database.medidorDao()

    val listaRegistros: Flow<List<RegistroMedidor>> = dao.obtenerRegistros()

    fun agregarRegistro(registro: RegistroMedidor) {
        viewModelScope.launch {
            dao.insertarRegistro(registro)
        }
    }
}