package com.example.testapp.third_activity.views.recipes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testapp.dto.recipe.Recipe
import com.example.testapp.repository.recipe.RecipeRepoInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import javax.inject.Inject

data class RecipeState (
    val loading : Boolean = true,
    val result : List<Recipe> = emptyList<Recipe>(),
    val error : String? = null
)

@HiltViewModel
class RecipeViewModel @Inject constructor(private val repository: RecipeRepoInterface) : ViewModel() {
    private val _recipes = MutableStateFlow(RecipeState())
    val recipeState : StateFlow<RecipeState> = _recipes.asStateFlow()

    init {
        loadData()
    }

    fun loadData(){

        _recipes.update { state ->
            state.copy(
                loading = true,
                result = emptyList(),
                error = null
            )
        }

        viewModelScope.launch {
            val result = repository.getRecipes()
            result.onSuccess { recipe ->
                _recipes.update { state ->
                    state.copy(
                        loading=false,
                        result = recipe,
                        error = null
                    )
                }
            }

            result.onFailure { e ->
                _recipes.update { state ->
                    state.copy(
                        loading=false,
                        result=emptyList(),
                        error=e.message
                    )
                }
            }
        }
    }
}