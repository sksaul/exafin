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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateScreen(navController: NavHostController) {
    val context = LocalContext.current
    val repo = remember { SampleRepository.getInstance(context) }
    var idText by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }
    val uiScope = rememberCoroutineScope()

    Scaffold(topBar = { TopAppBar(title = { Text("Actualizar") }) }) { innerPadding ->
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
                label = { Text("ID a actualizar") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth(),
                label = { Text("Nuevo nombre") }
            )
            Button(
                onClick = {
                    val id = idText.toLongOrNull()
                    if (id != null && name.isNotBlank()) {
                        uiScope.launch {
                            withContext(Dispatchers.IO) {
                                val current = repo.getById(id).first()
                                if (current != null) {
                                    repo.update(current.copy(name = name.trim()))
                                }
                            }
                            name = ""
                            idText = ""
                            snackbarHostState.showSnackbar("Actualizado exitosamente")
                        }
                    }
                },
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth()
            ) { Text("Actualizar") }
        }
    }
}
