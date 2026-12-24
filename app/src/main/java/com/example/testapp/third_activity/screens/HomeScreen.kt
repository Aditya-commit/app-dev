package com.example.testapp.third_activity.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.testapp.third_activity.views.recipes.RecipeViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

@Composable
fun HomeScreen(
    recipeViewModel: RecipeViewModel = hiltViewModel()
) {

    val initialRender = remember { MutableStateFlow(false) }

    val recipeState by recipeViewModel.recipeState.collectAsStateWithLifecycle()
    val tagState by recipeViewModel.tagsState.collectAsStateWithLifecycle()
    val selectedTag by recipeViewModel.selectedTag.collectAsStateWithLifecycle()

    val searchState = rememberTextFieldState("")

    LaunchedEffect(searchState.text) {
        if(initialRender.value){
            if(!recipeState.loading){
                recipeViewModel.loadData(searchState.text.toString().trim())
            }
        }
        else{
            initialRender.update { _ -> true }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Recipes", fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 26.sp)
            Icon(
                imageVector = Icons.Outlined.FilterList,
                contentDescription = "Recipes"
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                searchState,
                modifier = Modifier.fillMaxWidth(),
                lineLimits = TextFieldLineLimits.SingleLine,
                placeholder = { Text("Search Recipes or cuisines...") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "Search Recipes , Cuisines"
                    )
                },
                shape = RoundedCornerShape(1000f),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.hsl(
                        0f,
                        0f,
                        0.96f
                    ),
                    focusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.hsl(142f, 0.79f, 0.27f),
                    unfocusedIndicatorColor = Color.hsl(
                        0f,
                        0f,
                        0.86f),
                    cursorColor = Color.hsl(142f, 0.79f, 0.27f)
                )
            )
            Row(
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .horizontalScroll(rememberScrollState())
            ) {
                when {
                    tagState.loading -> Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        for (i in 1..6) {
                            Box(
                                modifier = Modifier
                                    .width(100.dp)
                                    .height(30.dp)
                                    .background(
                                        Color.LightGray,
                                        shape = RoundedCornerShape(10000.dp)
                                    )
                            )
                        }
                    }

                    tagState.error is String -> Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            "Failed to load tags",
                            fontWeight = FontWeight.W400,
                            color = Color.Red,
                            fontSize = 14.sp
                        )
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = "Reload Tags",
                            tint = Color.Red,
                            modifier = Modifier
                                .size(18.dp)
                                .clickable(
                                    onClick = { recipeViewModel.loadTags() },
                                    indication = null,
                                    interactionSource = null
                                )
                        )
                    }
                    tagState.result.isNotEmpty() -> Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        for(i in 0..9){
                            val btnText = tagState.result.get(i)

                            when{
                                btnText == selectedTag -> Button (
                                    onClick = { recipeViewModel.selectUnselectTag(btnText) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.hsl(142f , 0.59f , 0.27f))
                                ) {
                                    Text(btnText)
                                }
                                else -> OutlinedButton (
                                    onClick = { recipeViewModel.selectUnselectTag(btnText) },
                                    colors = ButtonDefaults.buttonColors(contentColor = Color.Black , containerColor = Color.Transparent)
                                ) {
                                    Text(btnText)
                                }
                            }


                        }
                    }
                }
            }
        }

        when {
            recipeState.loading -> Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator()
            }

            recipeState.error is String -> Text(recipeState.error as String)
            recipeState.result.isNotEmpty() -> LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(recipeState.result) {
                    Box (
                        modifier = Modifier
                            .height(164.dp)
                            .background(
                                Color.hsl(96f, 0.14f, 0.93f),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clip(
                                RoundedCornerShape(16.dp)
                            )
                            .fillMaxSize()
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("Photo" , color = Color.hsl(213f , 0.05f , 0.39f) , fontSize = 12.sp)
                        }
                        AsyncImage(
                            model = "${it.image}",
                            contentDescription = it.name,
                            modifier = Modifier.fillMaxWidth(),
                            contentScale = ContentScale.Crop

                        )
                    }
                }
            }
            recipeState.result.isEmpty() -> Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No recipe found for ${searchState.text}" , color = Color.Gray)
            }
        }
    }
}