package com.example.login

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.login.util.PreferencesManager
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext

/*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
*/



@Composable
fun HomeScreen(nombre: String, apellido: String, navController: NavController){
    val context = LocalContext.current
    val preferencesManager = PreferencesManager(context)
    val scope = rememberCoroutineScope()

    Column (
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("Bienvenido(a) $nombre $apellido", fontSize = 40.sp)

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            scope.launch {
                preferencesManager.setLoggedIn(false)
            }

            navController.navigate("login") {
                popUpTo("home/${nombre}/${apellido}") { inclusive = true }
            }
        }){
            Text("Cerrar sesión")
        }

    }
}