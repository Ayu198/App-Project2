package com.example.mywishlistapp

sealed class Screen(val route : String) {
    object HomeScreen : Screen("home_Screen")
    object editScreen : Screen("add_Screen")
}