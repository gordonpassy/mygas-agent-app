package com.weetkit.mygasagent.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.weetkit.mygasagent.ui.view.LoginScreen
import com.weetkit.mygasagent.ui.view.ShopFormScreen
import com.weetkit.mygasagent.viewmodel.StaticInfoViewModel
import com.weetkit.mygasagent.viewmodel.ViewModelFactory

@Composable
fun RootNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("main") {
            BottomNavigationBar()
        }
    }
}