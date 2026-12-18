package com.example.testapp.modules

import com.example.testapp.repository.recipe.RecipeRepoInterface
import com.example.testapp.repository.recipe.RecipeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RecipeModule {
    @Binds
    @Singleton
    abstract fun buildRecipeRepository(
        impl : RecipeRepository
    ) : RecipeRepoInterface
}