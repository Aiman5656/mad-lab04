package com.example.cupcakeapp.ui.cupcake

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PickupScreen(
    selectedDate: String,
    onDateSelected: (String) -> Unit,
    onNext: () -> Unit
) {

    val dates = listOf(
        "Today",
        "Tomorrow",
        "In 3 Days"
    )

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Choose Pickup Date")

        dates.forEach { date ->

            Row {
                RadioButton(
                    selected = selectedDate == date,
                    onClick = { onDateSelected(date) }
                )

                Text(date)
            }
        }

        Button(onClick = onNext) {
            Text("Next")
        }
    }
}