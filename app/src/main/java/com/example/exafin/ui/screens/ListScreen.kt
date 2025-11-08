package com.example.exafin.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.exafin.data.repository.SampleRepository
import com.example.exafin.session.SessionManager
import android.widget.Toast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navController: NavHostController) {
    val context = LocalContext.current
    val repo = SampleRepository.getInstance(context)
    val items by repo.getAll().collectAsState(initial = emptyList())
    val uiScope = rememberCoroutineScope()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Películas disponibles") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            if (items.isEmpty()) {
                Text("No hay registros", modifier = Modifier.padding(vertical = 8.dp))
            } else {
                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    items(items) { item ->
                        Card(
                            modifier = Modifier
                                .padding(vertical = 6.dp)
                                .fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("ID: ${item.id}")
                                Text("Nombre: ${item.name}")
                                Button(
                                    onClick = {
                                        val user = SessionManager.currentUser
                                        val renter = user?.nombre ?: "Invitado"

                                        uiScope.launch(Dispatchers.IO) {
                                            SampleRepository.getInstance(context)
                                                .addRental(item.id, item.name, renter, System.currentTimeMillis())
                                        }
                                        Toast.makeText(context, "Película rentada: ${item.name}", Toast.LENGTH_SHORT).show()
                                    },
                                    modifier = Modifier
                                        .padding(top = 8.dp)
                                        .fillMaxWidth()
                                ) { Text("Rentar") }
                            }
                        }
                    }
                }
            }
        }
    }
}
