package com.example.mynave2application

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.mynave2application.ui.theme.MyNave2ApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyNave2ApplicationTheme {
                val navController= rememberNavController()
                SetUpNavGraph(navController= navController)

            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Home Screen",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                val person = Person("shamim", "ahamed")
                navController.currentBackStackEntry?.savedStateHandle?.set(
                    key = "person",
                    value = person
                )
                navController.navigate(Screen.Details.route)
            }
        ) {
            Text("Go to Details")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {

                navController.navigate(Screen.ApiCall.route)
            }
        ) {
            Text("Go to Api Call")
        }
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                navController.navigate(Screen.GetSpecificData.route)
            }
        ) {
            Text("Go to Specific Data")
        }
    }
}
@Composable
fun DetailsPage(navController: NavHostController) {
    var person by remember { mutableStateOf<Person?>(null) }

    // Get the person data when the screen loads
    LaunchedEffect(Unit) {
        val result = navController
            .previousBackStackEntry?.savedStateHandle?.get<Person>("person")
        person = result
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable {
                // Navigate back to home when clicked
                navController.popBackStack()
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Details Page",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Display the person data
            person?.let { personData ->
                Text(
                    text = "First Name: ${personData.firstName}",
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Last Name: ${personData.lastName}",
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Full Name: ${personData.firstName} ${personData.lastName}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            } ?: Text(
                text = "No person data found",
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Tap to go back",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }


}