package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.UserViewModel

@Composable
fun MealRecommendationScreen(
    navController: NavController,
    viewModel: UserViewModel
) {

    val meal = viewModel.meal

    LaunchedEffect(Unit) {
        viewModel.fetchRandomMeal()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement.spacedBy(16.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        item {

            Text(
                text = "NutriLink Meal Ideas 🍽️",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        item {

            Button(
                onClick = {
                    viewModel.fetchRandomMeal()
                }
            ) {

                Text("Get Another Meal")
            }
        }

        meal?.let { currentMeal ->

            item {

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        AsyncImage(
                            model = currentMeal.imageUrl,
                            contentDescription = currentMeal.mealName,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp)
                        )

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        Text(
                            text = currentMeal.mealName,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = "Category: ${currentMeal.category}"
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Divider()

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = "Suggested Sponsorship"
                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(
                            text = "RM 12 per meal",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = "Target Audience"
                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(
                            text = "Homeless Individuals"
                        )

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        Text(
                            text = "Instructions"
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = currentMeal.instructions
                        )

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        Button(
                            onClick = {

                                navController.navigate(
                                    "calculation/${currentMeal.mealName}"
                                )
                            },

                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Text("Sponsor Meals")
                        }

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        OutlinedButton(
                            onClick = {
                                navController.navigate("home")
                            },

                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Text("Back To Home")
                        }
                    }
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