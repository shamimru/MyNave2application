package com.example.mynave2application

sealed class Screen(val route:String){
    object Home:Screen("Home")
    object Details:Screen("Details")
}