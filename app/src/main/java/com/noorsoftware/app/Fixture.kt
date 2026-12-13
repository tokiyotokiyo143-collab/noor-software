package com.noorsoftware.app

/**
 * Preview fixture. Shapes and category names copied from the shop's own data so the screens
 * look like the app he knows. No shop identity is baked in: a shop's name, address and logo
 * arrive as data after sign-in.
 */
object Fixture {
    const val buildLabel = "native-2"

    const val todaySales = 12450.0
    const val todayProfit = 3180.0
    const val openingBalance = 4841.0
    const val pendingDues = 2350.0
    const val websiteOrders = 2

    val categories = listOf("Back Cover", "Tempered Glass", "Accessories", "Service")

    val quickActions = listOf(
        "Make Bill", "New Purchase", "Add Service", "New Expense", "Expenses", "Update"
    )

    val modules = listOf(
        "Billing", "Purchases", "Stock", "Service Jobs", "Expenses",
        "Parties", "Cash & Bank", "Reports", "Website", "Settings"
    )
}
