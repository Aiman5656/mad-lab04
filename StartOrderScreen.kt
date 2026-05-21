package com.example.cupcakeapp.ui.cupcake

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StartOrderScreen(
    onQuantitySelected: (Int) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Choose Quantity")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { onQuantitySelected(1) }) {
            Text("1 Cupcake")
        }

        Button(onClick = { onQuantitySelected(6) }) {
            Text("6 Cupcakes")
        }

        Button(onClick = { onQuantitySelected(12) }) {
            Text("12 Cupcakes")
        }
    }
}