package com.example.exafin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.exafin.ui.theme.ExafinTheme
import com.example.exafin.navigation.Routes
import com.example.exafin.ui.screens.MenuScreen
import com.example.exafin.ui.screens.CreateScreen
import com.example.exafin.ui.screens.ListScreen
import com.example.exafin.ui.screens.ProfileScreen
import com.example.exafin.ui.screens.AdminScreen
import com.example.exafin.data.repository.SampleRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExafinTheme {
                App()
            }
        }
    }
}

@Composable
fun App() {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val repo = SampleRepository.getInstance(context)

            val seeds = listOf(
                1L to "The Matrix",
                2L to "Inception",
                3L to "Interstellar",
                4L to "The Dark Knight",
                5L to "Pulp Fiction"
            )
            for ((id, name) in seeds) {
                val exists = repo.getById(id).first() != null
                if (!exists) repo.add(id, name)
            }
        }
    }
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.Menu) {
        composable(Routes.Menu) {
            MenuScreen(
                onOpen = { route -> navController.navigate(route) }
            )
        }
        composable(Routes.Screen1) { CreateScreen(navController) }
        composable(Routes.Screen2) { ListScreen(navController) }
        composable(Routes.Profile) { ProfileScreen(navController) }
        composable(Routes.Admin) { AdminScreen(navController) }
    }
}