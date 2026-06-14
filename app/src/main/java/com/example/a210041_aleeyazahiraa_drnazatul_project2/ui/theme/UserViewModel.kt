package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.api.Meal
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.api.MealService
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.data.DonationRepository
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.data.FirestoreRepository
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.model.CommunityDonation
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.model.DonationEntity
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.model.User
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: DonationRepository
) : ViewModel() {

    private val firestoreRepository = FirestoreRepository()

    var user by mutableStateOf<User?>(null)
        private set

    var meal by mutableStateOf<Meal?>(null)
        private set

    var communityDonations by mutableStateOf<List<CommunityDonation>>(emptyList())
        private set

    val donations: StateFlow<List<DonationEntity>> =
        repository.allDonations.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun updateUser(
        username: String,
        password: String,
        phone: String,
        email: String
    ) {
        user = User(
            username = username,
            password = password,
            phone = phone,
            email = email
        )
    }

    fun addDonation(
        campaign: String,
        amount: Double,
        paymentMethod: String
    ) {
        viewModelScope.launch {
            repository.insertDonation(
                DonationEntity(
                    campaign = campaign,
                    amount = amount,
                    paymentMethod = paymentMethod
                )
            )
        }
    }

    fun saveCommunityDonation(
        campaign: String,
        amount: Double,
        paymentMethod: String
    ) {
        viewModelScope.launch {
            try {

                firestoreRepository.addDonation(
                    CommunityDonation(
                        campaign = campaign,
                        amount = amount,
                        paymentMethod = paymentMethod
                    )
                )

                Log.d(
                    "FIRESTORE",
                    "SUCCESS SAVE"
                )

            } catch (e: Exception) {

                Log.e(
                    "FIRESTORE",
                    "ERROR SAVE",
                    e
                )
            }
        }
    }

    fun loadCommunityDonations() {
        viewModelScope.launch {

            try {

                communityDonations =
                    firestoreRepository.getDonations()

                Log.d(
                    "FIRESTORE",
                    "LOAD SUCCESS"
                )

            } catch (e: Exception) {

                Log.e(
                    "FIRESTORE",
                    "LOAD ERROR",
                    e
                )
            }
        }
    }

    fun fetchRandomMeal() {
        viewModelScope.launch {
            try {

                meal = MealService
                    .api
                    .getRandomMeal()
                    .meals
                    .firstOrNull()

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
}

class UserViewModelFactory(
    private val repository: DonationRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(UserViewModel::class.java)) {

            @Suppress("UNCHECKED_CAST")
            return UserViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}