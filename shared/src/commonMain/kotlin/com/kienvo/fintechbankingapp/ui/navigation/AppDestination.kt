package com.kienvo.fintechbankingapp.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.ui.graphics.vector.ImageVector


sealed class AppDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Home: AppDestination(
        route = "home",
        label = "Trang chủ",
        icon = Icons.Outlined.Home
    )

    data object Transactions : AppDestination(
        route = "transactions",
        label = "Giao dịch",
        icon = Icons.Outlined.ReceiptLong
    )

    data object Cards : AppDestination(
        route = "cards",
        label = "Thẻ",
        icon = Icons.Outlined.CreditCard
    )

    data object Profile : AppDestination(
        route = "profile",
        label = "Cá nhân",
        icon = Icons.Outlined.AccountCircle
    )
}

val topLevelDestinations = listOf(
    AppDestination.Home,
    AppDestination.Transactions,
    AppDestination.Cards,
    AppDestination.Profile
)