package com.example.lotteriaui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem("home", "Trang chủ", Icons.Default.Home)
    object History : BottomNavItem("history", "Lịch sử", Icons.Default.History)
    object Order : BottomNavItem("order", "Đặt hàng", Icons.Default.RestaurantMenu)
    object Notification : BottomNavItem("notification", "Thông báo", Icons.Default.Notifications)
    object Account : BottomNavItem("account", "Tài khoản", Icons.Default.AccountCircle)
}
