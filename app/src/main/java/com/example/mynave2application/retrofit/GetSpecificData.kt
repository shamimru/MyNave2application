package com.example.mynave2application.retrofit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mynave2application.Screen
import kotlinx.coroutines.launch

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GetSpecificDataById(

){
    Column (modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ){

     MyTextFieldUI()
    }

}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyTextFieldUI() {
    var textFieldData by remember { mutableStateOf("") }
    var post by remember { mutableStateOf<PostResponseItem?>(null) }
    val apiService = remember { RetrofitInstance.getApiService() }
    val coroutineScope = rememberCoroutineScope() // ✅ Needed for API call on button click

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = textFieldData,
            onValueChange = { textFieldData = it },
            label = { Text("Enter Post Id") }
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                val id = textFieldData.toIntOrNull()
                if (id != null) {
                    coroutineScope.launch {
                        try {
                            post = apiService.getSpecificDataById(id)
                        } catch (e: Exception) {
                            println("Error: ${e.localizedMessage}")
                        }
                    }
                }
            }
        ) {
            Text("Get Data")
        }

        Spacer(Modifier.height(20.dp))

        post?.let {
            LazyColumn {
                item {
                    Text("ID: ${it.id}")
                    Text("Title: ${it.title}")
                    Text("Body: ${it.body}")
                }
            }
        }
    }
}
