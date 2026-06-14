package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.screen.*

@Composable
fun AppNavigation(
    navController: NavHostController,
    viewModel: UserViewModel
) {

    NavHost(
        navController = navController,
        startDestination = "register"
    ) {

        composable("register") {

            RegisterScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("home") {

            HomeScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("donate") {

            DonateScreen(
                navController = navController
            )
        }

        composable(
            route = "calculation/{campaign}"
        ) {

            val campaign =
                it.arguments?.getString("campaign")
                    ?: ""

            CalculationScreen(
                navController = navController,
                viewModel = viewModel,
                campaign = campaign
            )
        }

        composable(
            route = "summary/{campaign}/{amount}/{total}/{payment}"
        ) {

            val campaign =
                it.arguments?.getString("campaign")
                    ?: ""

            val amount =
                it.arguments?.getString("amount")
                    ?: ""

            val total =
                it.arguments?.getString("total")
                    ?: ""

            val payment =
                it.arguments?.getString("payment")
                    ?: ""

            DonationSummaryScreen(
                navController = navController,
                viewModel = viewModel,
                campaign = campaign,
                amount = amount,
                total = total,
                payment = payment
            )
        }

        composable("profile") {

            ProfileScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("community") {

            CommunityDonationScreen(
                navController = navController,
                userViewModel = viewModel
            )
        }

        composable("meal") {

            MealRecommendationScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}