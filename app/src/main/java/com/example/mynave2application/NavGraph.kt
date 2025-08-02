package com.example.mynave2application

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun SetUpNavGraph(navController: NavHostController){
  NavHost(
      navController = navController,
      startDestination = Screen.Home.route
  ){
      composable(route=Screen.Home.route){
          HomeScreen(navController=navController)
      }
      composable(route=Screen.Details.route){
          LaunchedEffect(key1 = it) {
                  val result = navController.previousBackStackEntry?.savedStateHandle?.get<Person>("person")
                  Log.d("DEBUG_TAG", "First Name: ${result?.firstName}")
                  Log.d("DEBUG_TAG", "Last Name: ${result?.lastName}")

          }
          DetailsPage(navController=navController)
      }
  }
}