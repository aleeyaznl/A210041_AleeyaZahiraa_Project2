package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.data.DonationDatabase
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.data.DonationRepository
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.theme.Project2Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Project2Theme {

                val navController = rememberNavController()

                val database =
                    DonationDatabase.getDatabase(this)

                val repository =
                    DonationRepository(
                        database.donationDao()
                    )

                val viewModel: UserViewModel =
                    viewModel(
                        factory = UserViewModelFactory(repository)
                    )

                AppNavigation(
                    navController = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}