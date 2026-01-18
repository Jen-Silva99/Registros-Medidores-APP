package com.example.registros_medidores_app.view
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.registros_medidores_app.R
import com.example.registros_medidores_app.viewmodel.MedidorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListado(navController: NavController, viewModel: MedidorViewModel) {
    val listaRegistros by viewModel.listaRegistros.collectAsState(initial = emptyList())

    Scaffold(
        topBar = { TopAppBar(title = { Text("Listado de Mediciones") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("registro") }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(listaRegistros) { registro ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val icono = when (registro.medidor) {
                            "Agua" -> R.drawable.ic_agua
                            "Luz" -> R.drawable.ic_luz
                            "Gas" -> R.drawable.ic_gas
                            else -> R.drawable.ic_agua
                        }

                        Image(
                            painter = painterResource(id = icono),
                            contentDescription = null,
                            modifier = Modifier.size(40.dp)
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {
                            Text(text = registro.medidor.uppercase(), style = MaterialTheme.typography.titleMedium)
                            Text(text = "Valor: ${registro.valor}", fontSize = 14.sp)
                            Text(text = "Fecha: ${registro.fecha}", fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
            }
        }
    }
}