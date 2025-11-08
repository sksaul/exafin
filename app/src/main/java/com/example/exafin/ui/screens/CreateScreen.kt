package com.example.exafin.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.exafin.data.repository.SampleRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.runtime.rememberCoroutineScope
import com.example.exafin.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateScreen(navController: NavHostController) {
    val context = LocalContext.current
    val repo = remember { SampleRepository.getInstance(context) }
    var idText by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val uiScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Registro") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            SnackbarHost(hostState = snackbarHostState)
            OutlinedTextField(
                value = idText,
                onValueChange = { idText = it.filter { c -> c.isDigit() } },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("ID") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth(),
                label = { Text("Nombre") }
            )
            Button(
                onClick = {
                    val id = idText.toLongOrNull()
                    if (id != null && name.isNotBlank()) {

                        navController.navigate(Routes.Profile)
                        uiScope.launch {
                            withContext(Dispatchers.IO) { repo.add(id, name.trim()) }
                            idText = ""
                            name = ""
                            snackbarHostState.showSnackbar("Creado exitosamente")
                        }
                    }
                },
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth()
            ) { Text("Guardar e iniciar sesión") }
        }
    }
}
