package com.example.passwordgenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.passwordgenerator.ui.GeneratorScreen
import com.example.passwordgenerator.ui.HomeScreen
import com.example.passwordgenerator.ui.ReviewScreen
import com.example.passwordgenerator.ui.theme.PasswordGeneratorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PasswordGeneratorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PasswordGeneratorNavHost(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

private const val ROUTE_HOME = "home"
private const val ROUTE_GENERATOR = "generator"
private const val ROUTE_REVIEW = "review"

@Composable
fun PasswordGeneratorNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUTE_HOME,
        modifier = modifier
    ) {
        composable(ROUTE_HOME) {
            HomeScreen(
                onContrasenaClick = {
                    navController.navigate(ROUTE_GENERATOR)
                },
                onRevisarClick = {
                    navController.navigate(ROUTE_REVIEW)
                }
            )
        }
        composable(ROUTE_GENERATOR) {
            GeneratorScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(ROUTE_REVIEW) {
            ReviewScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
