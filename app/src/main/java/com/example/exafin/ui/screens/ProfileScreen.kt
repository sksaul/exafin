package com.example.exafin.ui.screens

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.exafin.navigation.Routes
import com.example.exafin.session.SessionManager
import com.example.exafin.session.UserSession

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavHostController) {
    val context = LocalContext.current
    var nombre by remember { mutableStateOf("") }
    var edadText by remember { mutableStateOf("") }
    var tarjeta by remember { mutableStateOf("") }
    var fotoUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        fotoUri = uri
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Perfil de usuario") }) }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nombre para rentar una pelicula") }
            )
            OutlinedTextField(
                value = edadText,
                onValueChange = { edadText = it.filter { c -> c.isDigit() } },
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth(),
                label = { Text("Edad") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(
                value = tarjeta,
                onValueChange = { tarjeta = it.filter { c -> c.isDigit() } },
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth(),
                label = { Text("No. de tarjeta de crédito") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(Modifier.height(12.dp))
            Button(onClick = { launcher.launch("image/*") }, modifier = Modifier.fillMaxWidth()) {
                Text(if (fotoUri != null) "Cambiar fotografía" else "Cargar fotografía")
            }

            fotoUri?.let { uri ->

                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        BitmapFactory.decodeStream(input)
                    }
                }.getOrNull()?.let { bmp ->
                    Spacer(Modifier.height(12.dp))
                    Image(bitmap = bmp.asImageBitmap(), contentDescription = "Foto de perfil")
                }
            }

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    if (nombre.isNotBlank() && edadText.isNotBlank() && tarjeta.isNotBlank()) {
                        val edad = edadText.toIntOrNull() ?: 0
                        SessionManager.currentUser = UserSession(
                            nombre = nombre.trim(),
                            edad = edad,
                            tarjeta = tarjeta,
                            fotoUri = fotoUri
                        )
                        navController.navigate(Routes.Screen2)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Continuar a lista de películas") }
        }
    }
}
