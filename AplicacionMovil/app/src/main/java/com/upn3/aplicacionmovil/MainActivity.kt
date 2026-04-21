package com.upn3.aplicacionmovil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Message
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.upn3.aplicacionmovil.ui.theme.AplicacionMovilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AplicacionMovilTheme {
                // Controlador de navegación principal
                val navController = rememberNavController()
                
                // Definición de las 4 pantallas (Enrutamiento)
                NavHost(navController = navController, startDestination = "principal") {
                    composable("principal") { PantallaPrincipal(navController) }
                    composable("home") { PantallaHome(navController) }
                    composable("formulario") { PantallaFormulario(navController) }
                    // Pantalla de resultado recibe un argumento
                    composable("resultado/{texto}") { backStackEntry ->
                        val texto = backStackEntry.arguments?.getString("texto") ?: ""
                        PantallaResultado(navController, texto)
                    }
                }
            }
        }
    }
}

// 1. PANTALLA PRINCIPAL
@Composable
fun PantallaPrincipal(navController: NavHostController) {
    Scaffold { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { navController.navigate("home") }) {
                Text("Home")
            }
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = { navController.navigate("formulario") }) {
                Text("Formulario")
            }
        }
    }
}

// 2. PANTALLA HOME (Control de Estado interno)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaHome(navController: NavHostController) {
    // Estado local para el mensaje central
    var mensaje by remember { mutableStateOf("Hola Mundo") }
    var indiceSeleccionado by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = indiceSeleccionado == 0,
                    onClick = { 
                        indiceSeleccionado = 0
                        mensaje = "Hola Mundo" 
                    },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Izquierda") }
                )
                NavigationBarItem(
                    selected = indiceSeleccionado == 1,
                    onClick = { 
                        indiceSeleccionado = 1
                        mensaje = "Adiós Mundo"
                    },
                    icon = { Icon(Icons.Default.Message, contentDescription = null) },
                    label = { Text("Derecha") }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            Text(mensaje, fontSize = 30.sp)
        }
    }
}

// 3. PANTALLA FORMULARIO
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFormulario(navController: NavHostController) {
    var textoIngresado by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Formulario") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = textoIngresado,
                onValueChange = { textoIngresado = it },
                label = { Text("Escribe algo aquí") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {
                if (textoIngresado.isNotBlank()) {
                    navController.navigate("resultado/$textoIngresado")
                }
            }) {
                Text("Enviar")
            }
        }
    }
}

// 4. PANTALLA DE RESULTADO
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaResultado(navController: NavHostController, textoRecibido: String) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resultado") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            Text("Hola $textoRecibido", fontSize = 24.sp)
        }
    }                                                                                                                         
}
