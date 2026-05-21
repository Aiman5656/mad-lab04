package com.example.cupcakeapp.ui.cupcake

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FlavorScreen(
    selectedFlavor: String,
    onFlavorSelected: (String) -> Unit,
    onNext: () -> Unit
) {

    val flavors = listOf("Vanilla", "Chocolate", "Red Velvet")

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Choose Flavor")

        flavors.forEach { flavor ->

            Row {
                RadioButton(
                    selected = selectedFlavor == flavor,
                    onClick = { onFlavorSelected(flavor) }
                )

                Text(flavor)
            }
        }

        Button(onClick = onNext) {
            Text("Next")
        }
    }
}