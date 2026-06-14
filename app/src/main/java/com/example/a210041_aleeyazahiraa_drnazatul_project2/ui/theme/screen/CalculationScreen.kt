package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.screen

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.UserViewModel

@Composable
fun CalculationScreen(
    navController: NavController,
    viewModel: UserViewModel,
    campaign: String
) {

    val quickAmounts = listOf(
        5,
        10,
        20,
        50,
        100
    )

    var selectedAmount by remember {
        mutableStateOf(20)
    }

    var customAmount by remember {
        mutableStateOf("")
    }

    val paymentMethods = listOf(
        "Credit / Debit Card",
        "Online Banking (FPX)",
        "eWallet"
    )

    var selectedPayment by remember {
        mutableStateOf(paymentMethods[0])
    }

    val donationAmount =
        customAmount.toDoubleOrNull()
            ?: selectedAmount.toDouble()

    val processingFee =
        donationAmount * 0.05

    val totalPayment =
        donationAmount + processingFee

    Scaffold(

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("home")
                    },
                    icon = {
                        Icon(Icons.Filled.Home, null)
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Filled.Favorite, null)
                    },
                    label = {
                        Text("Donate")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("profile")
                    },
                    icon = {
                        Icon(Icons.Filled.Person, null)
                    },
                    label = {
                        Text("You")
                    }
                )
            }
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            item {

                Text(
                    "Make a Donation",
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            item {

                OutlinedTextField(
                    value = campaign,
                    onValueChange = {},
                    enabled = false,
                    label = {
                        Text("Campaign")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {

                Text(
                    "Quick Select Amount"
                )
            }

            item {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(8.dp)
                ) {

                    quickAmounts.forEach {

                        FilterChip(
                            selected =
                                selectedAmount == it,

                            onClick = {

                                selectedAmount = it
                                customAmount = ""
                            },

                            label = {
                                Text("RM $it")
                            }
                        )
                    }
                }
            }

            item {

                OutlinedTextField(
                    value = customAmount,
                    onValueChange = {
                        customAmount = it
                    },

                    label = {
                        Text("Custom Amount")
                    },

                    placeholder = {
                        Text("RM 0")
                    },

                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {

                Card(
                    shape = RoundedCornerShape(20.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            "Payment Summary"
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            "Donation: RM %.2f"
                                .format(donationAmount)
                        )

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        Text(
                            "Processing Fee: RM %.2f"
                                .format(processingFee)
                        )

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        Text(
                            "Total Payment: RM %.2f"
                                .format(totalPayment)
                        )
                    }
                }
            }

            item {

                Text(
                    "Payment Method"
                )
            }

            item {

                Column {

                    paymentMethods.forEach {

                        Row(
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            RadioButton(
                                selected =
                                    selectedPayment == it,

                                onClick = {
                                    selectedPayment = it
                                }
                            )

                            Text(it)
                        }
                    }
                }
            }

            item {

                Button(
                    onClick = {

                        viewModel.addDonation(
                            campaign,
                            donationAmount,
                            selectedPayment
                        ) //save donation ke database

                        navController.navigate(
                            "summary/$campaign/$donationAmount/$totalPayment/${
                                Uri.encode(selectedPayment) //untuk encode special character utk passing ke navigation
                            }"
                        )
                    },

                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text("Confirm Donation")
                }
            }

            item {

                OutlinedButton(
                    onClick = {
                        navController.navigate("home")
                    },

                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text("Back To Home")
                }
            }

            item {

                Spacer(
                    modifier = Modifier.height(80.dp)
                )
            }
        }
    }
}