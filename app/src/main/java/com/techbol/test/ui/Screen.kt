package com.techbol.test.ui

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object TaskList : Screen("task_list")
    object UserDetail : Screen("user/{userId}") {
        fun createRoute(userId: String) = "user/$userId"
    }
}
