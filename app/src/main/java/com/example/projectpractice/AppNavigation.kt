package com.example.projectpractice

import TransactionHistory
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projectpractice.TransactionDeatils.DetailScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        // SCREEN 1: The Transaction List
        composable("home") {
            // We pass a function to handle the click
            TransactionHistory(
                onTransactionClick = { transaction ->
                    // Navigate to the detail screen passing data
                    // Example: "detail/Netflix/499"
                    navController.navigate("detail/${transaction.name}/${transaction.amount}")
                }
            )
        }

        // SCREEN 2: The Detail Screen
        // We tell it to expect two arguments: {name} and {amount}
        composable(
            route = "detail/{name}/{amount}",
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("amount") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            // Extract the data from the URL
            val name = backStackEntry.arguments?.getString("name") ?: "Unknown"
            val amount = backStackEntry.arguments?.getString("amount") ?: "0"

            DetailScreen(
                name = name,
                amount = amount,
                onBackClick = { navController.popBackStack() } // Go back
            )
        }
    }
}