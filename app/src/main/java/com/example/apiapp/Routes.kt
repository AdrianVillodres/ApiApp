package com.example.apiapp

sealed class Routes(val route: String) {
    object list : Routes("list")
    object fav : Routes("fav")
    object settings : Routes("settings")
}