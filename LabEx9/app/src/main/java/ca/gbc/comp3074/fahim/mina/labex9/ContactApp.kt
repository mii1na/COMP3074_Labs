package ca.gbc.comp3074.fahim.mina.labex9

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import ca.gbc.comp3074.fahim.mina.labex9.ui.ContactListScreen
import ca.gbc.comp3074.fahim.mina.labex9.ui.ContactDetailsScreen


// =====================================
// APPLICATION NAVIGATION
// =====================================

@Composable
fun ContactApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "contacts"
    ) {

        // CONTACT LIST SCREEN

        composable("contacts") {

            ContactListScreen(
                onContactClick = { userId ->

                    navController.navigate("details/$userId")
                }
            )
        }


        // CONTACT DETAILS SCREEN

        composable(
            route = "details/{userId}"
        ) { backStackEntry ->

            val userId = backStackEntry.arguments
                ?.getString("userId")
                ?.toIntOrNull()

            ContactDetailsScreen(
                userId = userId,

                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}