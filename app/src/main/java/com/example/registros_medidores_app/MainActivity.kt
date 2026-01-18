package com.example.registros_medidores_app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.registros_medidores_app.view.PantallaListado
import com.example.registros_medidores_app.view.PantallaRegistro
import com.example.registros_medidores_app.viewmodel.MedidorViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val viewModel: MedidorViewModel = viewModel()
            NavHost(navController = navController, startDestination = "inicio") {
                composable("inicio") {
                    PantallaListado(navController, viewModel)
                }
                composable("registro") {
                    PantallaRegistro(navController, viewModel)
                }
            }
        }
    }
}