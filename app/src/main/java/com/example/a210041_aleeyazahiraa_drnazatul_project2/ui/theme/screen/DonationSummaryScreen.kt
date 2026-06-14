package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.UserViewModel

@Composable
fun DonationSummaryScreen(
    navController: NavController,
    viewModel: UserViewModel,
    campaign: String,
    amount: String,
    total: String,
    payment: String
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),

        verticalArrangement =
            Arrangement.Center,

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Icon(
            Icons.Default.CheckCircle,
            contentDescription = null,
            modifier = Modifier.size(100.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            "Donation Successful!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Card(
            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    "Campaign: $campaign"
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    "Amount: RM $amount"
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    "Total Payment: RM $total"
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    "Payment: $payment"
                )
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Button(
            onClick = {

                viewModel.saveCommunityDonation(
                    campaign = campaign,
                    amount = total.toDoubleOrNull() ?: 0.0,
                    paymentMethod = payment
                )

                navController.navigate("home")
            }
        ) {

            Text("Back to Home")
        }
    }
}