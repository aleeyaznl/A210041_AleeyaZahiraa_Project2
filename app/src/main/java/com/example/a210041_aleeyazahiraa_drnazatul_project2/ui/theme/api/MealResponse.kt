package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.api

import com.google.gson.annotations.SerializedName

data class MealResponse(

    @SerializedName("meals")
    val meals: List<Meal>
)

data class Meal(

    @SerializedName("strMeal")
    val mealName: String,

    @SerializedName("strCategory")
    val category: String,

    @SerializedName("strMealThumb")
    val imageUrl: String,

    @SerializedName("strInstructions")
    val instructions: String
)