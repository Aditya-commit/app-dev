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
    suspend fun getRecipes(search : String) : Result<List<Recipe>>
    suspend fun getTags() : Result<List<String>>
    suspend fun getRecipesByTags(tag : String) : Result<List<Recipe>>
    suspend fun getRecipeById(id : String) : Result<Recipe>
}

class RecipeRepository @Inject constructor(
    private val client : HttpClient // THIS WILL AUTOMATICALLY INSERT THE HTTP CLIENT FROM getHttpClient
) : RecipeRepoInterface{

    override suspend fun getRecipes(search: String) : Result<List<Recipe>> = withContext(Dispatchers.IO){
        try {

            val urlString = if (search.trim() == "") "/recipes" else "/recipes/search?q=${search.trim()}"

            println(urlString)

            val response : HttpResponse = client.get(urlString)
            val status = response.status.value

            if(status == 200){
                val body = response.body<RecipeList>()
                Result.success(body.recipes)
            }
            else{
                Result.failure(Exception("Failed to load recipes"))
            }
        }
        catch (e : CancellationException){
            throw e
        }
        catch (e : Exception){
            Result.failure(e)
        }
    }

    override suspend fun getTags(): Result<List<String>> = withContext(Dispatchers.IO) {
        try {
            val response : HttpResponse = client.get("/recipes/tags")
            val status = response.status.value

            if(status == 200){
                val data : List<String> = response.body()
                Result.success(data)
            }
            else{
                throw Exception("Failed to load recipes")
            }
        }
        catch (e : CancellationException){
            throw e
        }
        catch (e : Exception){
            Result.failure(e)
        }
    }

    override suspend fun getRecipesByTags(tag : String) : Result<List<Recipe>> = withContext(Dispatchers.IO){
        try {
            val response : HttpResponse = client.get("/recipes/tag/$tag")
            val status = response.status.value

            if(status == 200){
                val body = response.body<RecipeList>()
                Result.success(body.recipes)
            }
            else{
                Result.failure(Exception("Failed to load recipes"))
            }
        }
        catch (e : CancellationException){
            throw e
        }
        catch (e : Exception){
            Result.failure(e)
        }
    }

    override suspend fun getRecipeById(id : String) : Result<Recipe> = withContext(Dispatchers.IO) {
        try {
            val response : HttpResponse = client.get("/recipes/$id")
            val status = response.status.value

            if(status == 200){
                val body = response.body<Recipe>()
                Result.success(body)
            }
            else{
                Result.failure(Exception("Failed to load recipe details"))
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