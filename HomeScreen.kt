package com.example.cupcakeapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    name: String,
    onNameChange: (String) -> Unit,
    onGreetClick: () -> Unit,
    onStartOrderClick: () -> Unit,
    onSettingsClick: () -> Unit
) {

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onSettingsClick) {
                Text("⚙")
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                label = { Text("Enter Name") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = onGreetClick) {
                Text("Greet")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = onStartOrderClick) {
                Text("Start Cupcake Order")
            }
        }
    }
}