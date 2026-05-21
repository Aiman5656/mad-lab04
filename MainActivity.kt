package com.example.cupcakeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.cupcakeapp.ui.*
import com.example.cupcakeapp.ui.cupcake.*
import com.example.cupcakeapp.ui.settings.SettingsScreen
import com.example.cupcakeapp.ui.theme.CupCakeAppTheme
import com.example.cupcakeapp.viewmodel.OrderViewModel
import com.example.cupcakeapp.viewmodel.ThemeViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            val themeViewModel: ThemeViewModel = viewModel()
            val darkTheme by themeViewModel.isDark.collectAsState()

            CupCakeAppTheme(
                darkTheme = darkTheme
            ) {

                val navController = rememberNavController()

                var name by remember {
                    mutableStateOf("")
                }

                val orderViewModel: OrderViewModel = viewModel()
                val uiState by orderViewModel.uiState.collectAsState()

                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {

                    composable("home") {

                        HomeScreen(
                            name = name,
                            onNameChange = {
                                name = it
                            },
                            onGreetClick = {
                                navController.navigate("greeting/$name")
                            },
                            onStartOrderClick = {
                                navController.navigate("start")
                            },
                            onSettingsClick = {
                                navController.navigate("settings")
                            }
                        )
                    }

                    composable(
                        route = "greeting/{name}"
                    ) { backStackEntry ->

                        val userName =
                            backStackEntry.arguments?.getString("name") ?: ""

                        GreetingScreen(
                            name = userName,
                            onBack = {
                                navController.navigateUp()
                            }
                        )
                    }

                    composable("settings") {

                        SettingsScreen(
                            darkTheme = darkTheme,
                            onToggleTheme = {
                                themeViewModel.toggleTheme()
                            }
                        )
                    }

                    composable("start") {

                        StartOrderScreen(
                            onQuantitySelected = {
                                orderViewModel.setQuantity(it)
                                navController.navigate("flavor")
                            }
                        )
                    }

                    composable("flavor") {

                        FlavorScreen(
                            selectedFlavor = uiState.flavor,
                            onFlavorSelected = {
                                orderViewModel.setFlavor(it)
                            },
                            onNext = {
                                navController.navigate("pickup")
                            }
                        )
                    }

                    composable("pickup") {

                        PickupScreen(
                            selectedDate = uiState.pickupDate,
                            onDateSelected = {
                                orderViewModel.setPickupDate(it)
                            },
                            onNext = {
                                navController.navigate("summary")
                            }
                        )
                    }

                    composable("summary") {

                        SummaryScreen(
                            uiState = uiState
                        )
                    }
                }
            }
        }
    }
}