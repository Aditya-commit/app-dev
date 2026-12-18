package com.example.testapp.dto.recipe

import kotlinx.serialization.Serializable

@Serializable
data class RecipeList(
    val recipes : List<Recipe>
)
