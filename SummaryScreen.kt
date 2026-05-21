package com.example.cupcakeapp.ui.cupcake

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cupcakeapp.data.OrderUiState

@Composable
fun SummaryScreen(
    uiState: OrderUiState
) {

    val context = LocalContext.current

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("Order Summary")

        Text("Quantity: ${uiState.quantity}")
        Text("Flavor: ${uiState.flavor}")
        Text("Pickup: ${uiState.pickupDate}")
        Text("Price: ${uiState.price}")

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    val orderDetails = """
                        Cupcake Order
                        Quantity: ${uiState.quantity}
                        Flavor: ${uiState.flavor}
                        Pickup: ${uiState.pickupDate}
                        Price: ${uiState.price}
                        """.trimIndent()
                    putExtra(Intent.EXTRA_TEXT, orderDetails)
                }

                context.startActivity(
                    Intent.createChooser(intent, "Send Order")
                )
                
                // Print to console
                println("""
                    Printing Order...
                    Quantity: ${uiState.quantity}
                    Flavor: ${uiState.flavor}
                    Pickup: ${uiState.pickupDate}
                    Price: ${uiState.price}
                """.trimIndent())
            }
        ) {
            Text("Print / Send")
        }
    }
}