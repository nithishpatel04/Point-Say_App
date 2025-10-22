package com.example.pointandsay.nav

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Camera : Screen("camera")
    data object Summary : Screen("summary")
    data object Settings : Screen("settings")
}