package com.example.workmate_randomuser.presentation.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.workmate_randomuser.presentation.details.UserDetailsScreen
import com.example.workmate_randomuser.presentation.details.UserDetailsViewModel
import com.example.workmate_randomuser.presentation.main.MainScreen
import com.example.workmate_randomuser.presentation.main.MainViewModel

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object Details : Screen("details/{userId}") {
        fun open(id: String) = "details/$id"
    }
}

@ExperimentalMaterial3Api
@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()) {

    NavHost(navController = navController, startDestination = Screen.Main.route) {

        composable(Screen.Main.route) {
            val vm: MainViewModel = hiltViewModel()
            MainScreen(
                vm,
                onOpenDetails = { id -> navController.navigate(Screen.Details.open(id)) }
            )
        }

        composable(Screen.Details.route) { backStack ->
            val userId = backStack.arguments?.getString("userId") ?: return@composable
            val vm: UserDetailsViewModel = hiltViewModel()
            UserDetailsScreen(
                vm,
                userId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
