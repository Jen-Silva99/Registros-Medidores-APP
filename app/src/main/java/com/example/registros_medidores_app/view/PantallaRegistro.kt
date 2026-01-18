package com.example.registros_medidores_app.view
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.registros_medidores_app.R
import com.example.registros_medidores_app.model.RegistroMedidor
import com.example.registros_medidores_app.viewmodel.MedidorViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro(navController: NavController, viewModel: MedidorViewModel) {
    var medidorSeleccionado by remember { mutableStateOf("Agua") }
    var valorLectura by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("2024-01-18") }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Registro Medidor") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Campo de Lectura
            OutlinedTextField(
                value = valorLectura,
                onValueChange = { valorLectura = it },
                label = { Text("Valor del Medidor") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Campo de Fecha
            OutlinedTextField(
                value = fecha,
                onValueChange = { fecha = it },
                label = { Text("Fecha (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text("Medidor de:", fontSize = 18.sp, modifier = Modifier.align(Alignment.Start))

            // 3. Opciones de Radio Button (Agua, Luz, Gas)
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = medidorSeleccionado == "Agua", onClick = { medidorSeleccionado = "Agua" })
                Text("Agua")
                Spacer(modifier = Modifier.width(16.dp))

                RadioButton(selected = medidorSeleccionado == "Luz", onClick = { medidorSeleccionado = "Luz" })
                Text("Luz")
                Spacer(modifier = Modifier.width(16.dp))

                RadioButton(selected = medidorSeleccionado == "Gas", onClick = { medidorSeleccionado = "Gas" })
                Text("Gas")
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 4. Botón de Guardar
            Button(
                onClick = {
                    if (valorLectura.isNotEmpty()) {
                        val nuevoRegistro = RegistroMedidor(
                            medidor = medidorSeleccionado,
                            valor = valorLectura.replace(".", "").toInt(),
                            fecha = fecha
                        )
                        viewModel.agregarRegistro(nuevoRegistro)
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrar medición")
            }
        }
    }
}