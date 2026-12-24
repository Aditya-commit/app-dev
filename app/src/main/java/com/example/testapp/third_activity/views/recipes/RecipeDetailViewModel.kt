package com.example.testapp.third_activity.views.recipes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testapp.dto.recipe.Recipe
import com.example.testapp.repository.recipe.RecipeRepoInterface
import com.example.testapp.repository.recipe.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import javax.inject.Inject

@Serializable
data class RecipeDetailState(
    val loading : Boolean = true,
    val result : Recipe? = null,
    val error : String? = null,
)

@HiltViewModel
class RecipeDetailViewModel @Inject constructor(
    private val repository: RecipeRepoInterface
) : ViewModel() {

    private val _recipeDetail = MutableStateFlow(RecipeDetailState())

    init {
        getRecipeDetail()
    }

    fun getRecipeDetail(){

        _recipeDetail.update { state ->
            state.copy(
                loading=true,
                error = null
            )
        }

        viewModelScope.launch {
            val result = repository.getRecipeById("1")

            result
                .onSuccess { data ->
                    _recipeDetail.update { state ->
                        state.copy(
                            loading=false,
                            result = data,
                            error = null,
                        )
                    }
                }
                .onFailure { error ->
                    _recipeDetail.update { state ->
                        state.copy(
                            loading=false,
                            result = null,
                            error = error.message,
                        )
                    }
                }
        }
    }

}