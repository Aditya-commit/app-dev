package com.example.testapp.dto.recipe

import kotlinx.serialization.Serializable

@Serializable
data class Recipe(
    val id : Int,
    val name : String,
    val prepTimeMinutes : Int,
    val servings : Int,
    val cuisine : String,
    val tags : List<String>,
    val image : String?
)
