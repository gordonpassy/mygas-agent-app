package com.weetkit.mygasagent.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.weetkit.mygasagent.ui.view.HomeScreen
import com.weetkit.mygasagent.ui.view.OrderScreen
import com.weetkit.mygasagent.ui.view.ProfileScreen
import com.weetkit.mygasagent.ui.view.ShopFormScreen
import com.weetkit.mygasagent.viewmodel.ShopViewModel
import com.weetkit.mygasagent.viewmodel.StaticInfoViewModel
import com.weetkit.mygasagent.viewmodel.ViewModelFactory

@Composable
fun BottomNavigationBar(
    staticInfoViewModel: StaticInfoViewModel = viewModel(factory = ViewModelFactory),
    shopViewModel: ShopViewModel = viewModel(factory = ViewModelFactory)
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                BottomNavigationItem().bottomNavigationItems().forEachIndexed { _, navigationItem ->
                    NavigationBarItem(
                        selected = navigationItem.route == currentDestination?.route,
                        label = {
                            Text(navigationItem.label)
                        },
                        icon = {
                            Icon(
                                navigationItem.icon,
                                contentDescription = navigationItem.label
                            )
                        },
                        onClick = {
                            navController.navigate(navigationItem.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screens.Home.route,
            modifier = Modifier.padding(paddingValues = paddingValues)) {
            composable(Screens.Home.route) {
                HomeScreen(
                    shopViewModel,
                    navController
                )
            }
            composable(Screens.Order.route) {
                OrderScreen(
                    navController
                )
            }
            composable(Screens.Profile.route) {
                ProfileScreen(
                    navController
                )
            }
            composable(route = Screens.ShopForm.route) {
                ShopFormScreen(
                    staticInfoViewModel,
                    shopViewModel,
                    navController
                )
            }
        }
    }
}