package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.screen//room guna flow and compose observe guna collectasstate

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.UserViewModel

@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: UserViewModel
) {

    val user = viewModel.user

    val donations by viewModel // ambik data dari viewmodel
        .donations
        .collectAsState() //observe data in real-time, so that bila data berubah ui akan update automatically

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
                    selected = false,
                    onClick = {
                        navController.navigate("donate")
                    },
                    icon = {
                        Icon(Icons.Filled.Favorite, null)
                    },
                    label = {
                        Text("Donate")
                    }
                )

                NavigationBarItem(
                    selected = true,
                    onClick = {},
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
                .padding(horizontal = 16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            item {

                Card(
                    modifier = Modifier
                        .fillMaxWidth(),

                    shape = RoundedCornerShape(24.dp),

                    elevation =
                        CardDefaults.cardElevation(8.dp)
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),

                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = null,
                            modifier = Modifier.size(90.dp)
                        )

                        Spacer(
                            modifier = Modifier.height(14.dp)
                        )

                        Text(
                            user?.username ?: "",
                            style =
                                MaterialTheme.typography.headlineSmall
                        )

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        HorizontalDivider()

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        Text(
                            "Phone: ${user?.phone}"
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            "Email: ${user?.email}"
                        )
                    }
                }
            }

            item {

                Text(
                    "Donation History",
                    style =
                        MaterialTheme.typography.headlineSmall
                )
            }

            if (donations.isEmpty()) {

                item {

                    Text(
                        "No donation history yet."
                    )
                }
            }

            items(donations) { //loop through donation list, semua donation card akn display

                Card(
                    modifier = Modifier
                        .fillMaxWidth(),

                    shape = RoundedCornerShape(24.dp),

                    elevation =
                        CardDefaults.cardElevation(6.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            "Campaign",
                            style =
                                MaterialTheme.typography.labelMedium
                        )

                        Text(
                            it.campaign,
                            style =
                                MaterialTheme.typography.titleMedium
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            "Amount: RM ${it.amount}"
                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(
                            "Payment: ${it.paymentMethod}"
                        )
                    }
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