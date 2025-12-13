package com.techbol.test.ui

sealed class Screen(val route: String) {
    object HomeScreen : Screen("home")
    object TaskListScreen : Screen("task_list")
}
