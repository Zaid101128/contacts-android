package com.example.recuperacion.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recuperacion.ui.add.AddContactScreen
import com.example.recuperacion.ui.contacts.ContactsScreen
import com.example.recuperacion.ui.detail.ContactDetailScreen
import com.example.recuperacion.ui.detail.EditContactScreen
import com.example.recuperacion.viewmodel.ContactViewModel

@Composable
fun NavGraph(viewModel: ContactViewModel) {

    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "list") {

        composable("list") {
            ContactsScreen(viewModel, nav)
        }

        composable("add") {
            AddContactScreen(viewModel, nav)
        }

        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: return@composable
            ContactDetailScreen(viewModel, nav, id)
        }

        composable(
            route = "edit/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: return@composable
            EditContactScreen(viewModel, nav, id)
        }
    }
}



