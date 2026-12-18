package com.example.testapp.third_activity.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.testapp.third_activity.views.recipes.RecipeViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    recipeViewModel: RecipeViewModel = hiltViewModel()
){
    val recipeState by recipeViewModel.recipeState.collectAsStateWithLifecycle()

    when{
        recipeState.loading -> Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator()
        }
        recipeState.error is String -> Text(recipeState.error as String)
        recipeState.result.isNotEmpty() -> LazyColumn(
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            items(recipeState.result){
                Column (
                    modifier = Modifier.background(Color.hsl(0f , 0f , 0.95f)).fillMaxSize().padding(10.dp)
                ){
                    Row(
                    ) {
                        Text("ID = ", fontSize = 13.sp)
                        Text("${it.id}" , fontWeight = FontWeight.SemiBold)
                    }
                    Row(){
                        Text("Name = " , fontSize = 13.sp)
                        Text(it.name, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}