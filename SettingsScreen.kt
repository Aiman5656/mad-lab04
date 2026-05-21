package com.example.cupcakeapp.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    darkTheme: Boolean,
    onToggleTheme: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Settings")

        Spacer(modifier = Modifier.height(16.dp))

        Row {

            Text("Dark Theme")

            Switch(
                checked = darkTheme,
                onCheckedChange = {
                    onToggleTheme()
                }
            )
        }
    }
}