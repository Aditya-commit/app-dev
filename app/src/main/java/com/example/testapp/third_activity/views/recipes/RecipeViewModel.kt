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

data class RecipeState(
    val loading: Boolean = true,
    val result: List<Recipe> = emptyList<Recipe>(),
    val error: String? = null
)

data class TagsState(
    val loading: Boolean = true,
    val result: List<String> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class RecipeViewModel @Inject constructor(private val repository: RecipeRepoInterface) :
    ViewModel() {
    private val _recipes = MutableStateFlow(RecipeState())
    private val _tags = MutableStateFlow(TagsState())
    private val _selectedTag = MutableStateFlow("")
    val recipeState: StateFlow<RecipeState> = _recipes.asStateFlow()
    val tagsState: StateFlow<TagsState> = _tags.asStateFlow()

    val selectedTag: StateFlow<String> = _selectedTag.asStateFlow()

    init {
        loadTags()
        loadData()
    }

    fun loadData(search : String? = "") {

        _recipes.update { state ->
            state.copy(
                loading = true,
                result = emptyList(),
                error = null
            )
        }

        viewModelScope.launch {
            val result = repository.getRecipes(search as String)
            result.onSuccess { recipe ->
                _recipes.update { state ->
                    state.copy(
                        loading = false,
                        result = recipe,
                        error = null
                    )
                }
            }

            result.onFailure { e ->
                _recipes.update { state ->
                    state.copy(
                        loading = false,
                        result = emptyList(),
                        error = e.message
                    )
                }
            }
        }
    }

    fun loadTags() {

        _tags.update { state ->
            state.copy(
                loading = true,
                error = null,
            )
        }

        viewModelScope.launch {
            val result = repository.getTags()

            result
                .onSuccess { data ->
                    _tags.update { state ->
                        state.copy(
                            loading = false,
                            result = data,
                            error = null
                        )
                    }
                }
                .onFailure { error ->
                    _tags.update { state ->
                        state.copy(
                            loading = false,
                            error = error.message
                        )
                    }
                }
        }
    }

    fun selectUnselectTag(tag: String) {

        if(_selectedTag.value == tag){
            loadData()
        }
        else{
            _recipes.update { state ->
                state.copy(
                    loading = true,
                    result = emptyList(),
                    error = null
                )
            }

            viewModelScope.launch {
                val result = repository.getRecipesByTags(tag)
                result
                    .onSuccess { data ->
                        _recipes.update { state ->
                            state.copy(
                                loading = false,
                                result = data,
                                error = null
                            )
                        }
                    }
                    .onFailure { error ->
                        _recipes.update { state ->
                            state.copy(
                                loading = false,
                                error = error.message
                            )
                        }
                    }
            }
        }
        _selectedTag.update { state ->
            if (_selectedTag.value == tag) "" else tag
        }
    }
}