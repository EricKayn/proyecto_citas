package mx.upiicsa.ipn.practica_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import mx.upiicsa.ipn.practica_5.ui.theme.TechFixTheme
// Importa todas tus pantallas aquí
import mx.upiicsa.ipn.practica_5.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TechFixTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    // El navController es el objeto que gestiona el cambio entre pantallas
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "pantallalogo" // La aplicación siempre iniciará en el Logo
    ) {
        // --- FLUJO DE ACCESO ---
        composable("pantallalogo") { Pantallalogo(navController) }

        composable("login") { Login(navController) }

        composable("registrar") { Registrar(navController) }

        // --- FLUJO DE RECUPERACIÓN DE CONTRASEÑA ---
        composable("recuperarpass") { Recuperarpass(navController) }

        composable("codigopass") { Codigo(navController) }

        composable("actualpass") { Actualizarpass(navController) }

        // --- FLUJO PRINCIPAL Y PERFIL ---
        composable("inicio") { Inicio(navController) }

        composable("perfil") { Perfil(navController) }

        composable("miscitas") { Miscitas(navController) }

        // --- FLUJO DE AGENDAR SERVICIO ---
        composable("agendar") { Agendar(navController) }

        composable("selectec") { TechnicianSelectScreen(navController) }

        composable("cita") { ScheduleScreen(navController) }
    }
}