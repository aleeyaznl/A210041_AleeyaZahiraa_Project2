package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.api

import retrofit2.http.GET

interface MealApi {

    @GET("random.php")
    suspend fun getRandomMeal(): MealResponse
}