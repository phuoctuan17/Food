package com.example.lotteriaui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.lotteriaui.ui.screens.account.AccountScreen
import com.example.lotteriaui.ui.screens.history.HistoryScreen
import com.example.lotteriaui.ui.screens.home.HomeScreen
import com.example.lotteriaui.ui.screens.notification.NotificationScreen
import com.example.lotteriaui.ui.screens.order.OrderScreen
import com.example.lotteriaui.ui.theme.SoftBg

@Composable
fun LotteriaApp() {
    val navController = rememberNavController()

    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.History,
        BottomNavItem.Order,
        BottomNavItem.Notification,
        BottomNavItem.Account
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = SoftBg,
        bottomBar = {
            val navBackStackEntry = navController.currentBackStackEntryAsState().value
            val currentRoute = navBackStackEntry?.destination?.route

            NavigationBar {
                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title
                            )
                        },
                        label = {
                            Text(text = item.title)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.route
        ) {
            composable(BottomNavItem.Home.route) { HomeScreen(innerPadding) }
            composable(BottomNavItem.History.route) { HistoryScreen(innerPadding) }
            composable(BottomNavItem.Order.route) { OrderScreen(innerPadding) }
            composable(BottomNavItem.Notification.route) { NotificationScreen(innerPadding) }
            composable(BottomNavItem.Account.route) { AccountScreen(innerPadding) }
        }
    }
}
