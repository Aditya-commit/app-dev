package com.example.testapp.third_activity.screens

import android.graphics.drawable.Drawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.NetworkWifi3Bar
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.CheckBoxOutlineBlank
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.testapp.R

@Composable
@Preview(showSystemUi = true, showBackground = true)
fun RecipeDetailScreen() {
    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 20.dp).height(85.dp).drawBehind{
                    drawLine(
                        color = Color.LightGray,
                        start = Offset(0.0f , 0.0f),
                        end = Offset(size.width , 0.0f)
                    )
                },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Column(
                ) {
                    Text("Total Time" , fontSize = 11.sp , fontWeight = FontWeight.W300 , color = Color.hsl(213f , 0.05f , 0.39f))
                    Text("35 min" , fontSize = 16.sp , fontWeight = FontWeight.Bold , color=Color.Black)
                }
                Button(
                    onClick={},
                    modifier=Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.hsl(142f , 0.79f , 0.27f) , contentColor = Color.White)
                ) {
                    Text("Start Cooking")
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .background(Color.hsl(0f, 0f, 0.95f))
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .height(300.dp)
                    .fillMaxSize()
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Recipe Photo")
                }
                AsyncImage(
                    model = "https://cdn.dummyjson.com/recipe-images/1.webp",
                    contentDescription = "Pizza",
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.FillWidth
                )
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                )
                {
                    FilledIconButton(
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = Color.White,
                            contentColor = Color.Black,
                            disabledContainerColor = Color.LightGray,
                            disabledContentColor = Color.Gray,
                        ),
                        onClick = {},
                        enabled = true
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        FilledIconButton(
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black,
                                disabledContainerColor = Color.LightGray,
                                disabledContentColor = Color.Gray
                            ),
                            onClick = {},
                            enabled = true
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Share,
                                contentDescription = "Share"
                            )
                        }
                        FilledIconButton(
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black,
                                disabledContainerColor = Color.LightGray,
                                disabledContentColor = Color.Gray
                            ),
                            onClick = {},
                            enabled = true
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FavoriteBorder,
                                contentDescription = "Favourite"
                            )
                        }
                    }
                }
            }
            Column(
                modifier = Modifier
                    .background(Color.White)
                    .padding(15.dp),
            )
            {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                )
                {
                    Text(
                        text = "Class Margherita Pizza",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = "Star",
                            tint = Color.hsl(42f, 1f, 0.47f),
                            modifier = Modifier.size(10.dp)
                        )
                        Text(
                            text = "4.6",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "(3 reviews)",
                            color = Color.hsl(213f, 0.05f, 0.39f),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "·",
                            color = Color.hsl(213f, 0.05f, 0.39f),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Italian",
                            color = Color.hsl(213f, 0.05f, 0.39f),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "·",
                            color = Color.hsl(213f, 0.05f, 0.39f),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Dinner",
                            color = Color.hsl(213f, 0.05f, 0.39f),
                            fontSize = 14.sp
                        )
                    }
                }
                Spacer(
                    modifier = Modifier.height(14.dp)
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(69.dp)
                        .drawBehind {
                            drawLine(
                                start = Offset(0f, 0f),
                                end = Offset(size.width, 0f),
                                color = Color.LightGray,
                                strokeWidth = 0.5.dp.toPx()
                            )
                            drawLine(
                                start = Offset(0f, size.height),
                                end = Offset(size.width, size.height),
                                color = Color.LightGray,
                                strokeWidth = 0.5.dp.toPx()
                            )
                        }
                )
                {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text("Prep", fontSize = 13.sp)
                            Text("20 min", fontWeight = FontWeight.SemiBold)
                        }
                        Column(
                            modifier = Modifier
                                .drawBehind {
                                    drawLine(
                                        start = Offset(0f, 0f),
                                        end = Offset(0f, 100f),
                                        color = Color.LightGray,
                                        strokeWidth = 2f
                                    )
                                }
                                .padding(start = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text("Cook", fontSize = 13.sp)
                            Text("15 min", fontWeight = FontWeight.SemiBold)
                        }
                        Column(
                            modifier = Modifier
                                .drawBehind {
                                    drawLine(
                                        start = Offset(0f, 0f),
                                        end = Offset(0f, 100f),
                                        color = Color.LightGray,
                                        strokeWidth = 2f
                                    )
                                }
                                .padding(start = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text("Servings", fontSize = 13.sp)
                            Text("4", fontWeight = FontWeight.SemiBold)
                        }
                        Column(
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text("Calories", fontSize = 13.sp)
                            Text("300", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                Row(
                    modifier = Modifier.padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .background(
                                color = Color.hsl(142f, 0.77f, 0.96f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 10.dp)
                            .height(32.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(
                            5.dp,
                            Alignment.CenterHorizontally
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.NetworkWifi3Bar,
                            contentDescription = "Effort",
                            modifier = Modifier.size(13.dp),
                            tint = Color.hsl(142f, 0.77f, 0.24f)
                        )
                        Text("Easy", fontSize = 12.sp, color = Color.hsl(142f, 0.77f, 0.24f))
                    }
                    Row(
                        modifier = Modifier
                            .background(
                                color = Color.hsl(206f, 0.06f, 0.93f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 10.dp)
                            .height(32.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(
                            5.dp,
                            Alignment.CenterHorizontally
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AccessTime,
                            contentDescription = "Effort",
                            modifier = Modifier.size(13.dp),
                            tint = Color.hsl(206f, 0.06f, 0.25f)
                        )
                        Text(
                            "35 min total",
                            fontSize = 12.sp,
                            color = Color.hsl(206f, 0.06f, 0.25f)
                        )
                    }
                }
            }
            HorizontalDivider(
                thickness = 8.dp,
                color = Color.hsl(0f, 0f, 0.94f)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(15.dp),
            )
            {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Ingredients",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "6 items",
                        fontSize = 14.sp,
                        color = Color.hsl(213f, 0.05f, 0.39f)
                    )
                }
                Column(
                    modifier = Modifier
                        .padding(top = 7.dp, bottom = 20.dp)
                        .fillMaxWidth(),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawBehind {
                                drawLine(
                                    color = Color.LightGray,
                                    start = Offset(0.0f, size.height),
                                    end = Offset(size.width, size.height)
                                )
                            }
                            .padding(vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckBoxOutlineBlank,
                            contentDescription = "Item",
                            Modifier.size(20.dp),
                            tint = Color.LightGray
                        )
                        Text(
                            "Pizza Dough",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.W300,
                            color = Color.Black
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawBehind {
                                drawLine(
                                    color = Color.LightGray,
                                    start = Offset(0.0f, size.height),
                                    end = Offset(size.width, size.height)
                                )
                            }
                            .padding(vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckBoxOutlineBlank,
                            contentDescription = "Item",
                            Modifier.size(20.dp),
                            tint = Color.LightGray
                        )
                        Text(
                            "Pizza Dough",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.W300,
                            color = Color.Black
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawBehind {
                                drawLine(
                                    color = Color.LightGray,
                                    start = Offset(0.0f, size.height),
                                    end = Offset(size.width, size.height)
                                )
                            }
                            .padding(vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckBoxOutlineBlank,
                            contentDescription = "Item",
                            Modifier.size(20.dp),
                            tint = Color.LightGray
                        )
                        Text(
                            "Pizza Dough",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.W300,
                            color = Color.Black
                        )
                    }
                }
            }
            HorizontalDivider(
                thickness = 8.dp,
                color = Color.hsl(0f, 0f, 0.94f)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(15.dp),
            ) {
                Text(
                    "Instructions",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Column {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawBehind {
                                drawLine(
                                    color = Color.LightGray,
                                    start = Offset(x = 0.0f, y = size.height),
                                    end = Offset(size.width, size.height)
                                )
                            }
                            .padding(vertical = 17.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "Step 1",
                            color = Color.hsl(142f, 0.79f, 0.27f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "Preheat the oven to 475°F (245°C).",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.W400
                        )
                    }
                }
                Row(
                    modifier = Modifier.padding(top = 12.dp, bottom = 24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Column (
                        modifier = Modifier
                            .background(
                                color = Color.hsl(206f, 0.06f, 0.95f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 10.dp)
                            .height(32.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "#Pizza",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.W400
                        )
                    }
                    Column (
                        modifier = Modifier
                            .background(
                                color = Color.hsl(206f, 0.06f, 0.95f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 10.dp)
                            .height(32.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "#Italian",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.W400
                        )
                    }
                }
            }
        }
    }
}