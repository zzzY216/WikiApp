package com.software.wikiapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.software.wikiapp.ui.home.HomeScreen
import org.koin.compose.KoinContext

@Composable
@Preview
fun App() {
    KoinContext {
        MaterialTheme {
            val navController = rememberNavController()
            val backstackEntry = navController.currentBackStackEntryAsState()
            val currentDestination = backstackEntry.value?.destination
            AppNavHost(
                navController = navController
            )
        }
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController
) {
    NavHost(
        startDestination = HomeScreenRoute,
        navController = navController,
        modifier = Modifier.fillMaxSize(1f)
    ) {
        composable<HomeScreenRoute> {
            HomeScreen()
        }
    }
}