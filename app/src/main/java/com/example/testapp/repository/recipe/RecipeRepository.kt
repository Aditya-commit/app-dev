package com.example.testapp.repository.recipe

import com.example.testapp.api.Http
import com.example.testapp.dto.recipe.Recipe
import com.example.testapp.dto.recipe.RecipeList
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

interface RecipeRepoInterface {
    suspend fun getRecipes() : Result<List<Recipe>>
}

class RecipeRepository @Inject constructor(
    private val client : HttpClient // THIS WILL AUTOMATICALLY INSERT THE HTTP CLIENT FROM getHttpClient
) : RecipeRepoInterface{

    override suspend fun getRecipes() : Result<List<Recipe>> = withContext(Dispatchers.IO){
        try {
            val response : HttpResponse = client.get("/recipes")
            val status = response.status.value

            if(status == 200){
                val body = response.body<RecipeList>()
                Result.success(body.recipes)
            }
            else{
                Result.failure(Exception("Failed to load data"))
            }
        }
        catch (e : CancellationException){
            throw e
        }
        catch (e : Exception){
            Result.failure(e)
        }
    }
}