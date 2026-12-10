package com.example.testapp.platform.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.testapp.SecondActivity
import java.net.URI
import androidx.core.net.toUri
import coil3.compose.AsyncImage
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import io.ktor.util.collections.setValue

@Composable
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showSystemUi = true, showBackground = true)
fun SettingsScreen(){
    val context : Context = LocalContext.current
    var previewImgUrl by rememberSaveable { mutableStateOf("".toUri()) }

    // USE THIS WHEN YOU WANT TO GET THE DATA FROM THE ACTIVITY YOU LAUNCHED
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()){
        result ->
        val data = result.data
        println(data)
        print(data?.type)
        println(data?.data)

        previewImgUrl = data?.data ?: "".toUri()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        TopAppBar(
            title = { Text("Settings") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black,
                titleContentColor = Color.LightGray
            )
        )
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    val intent = Intent(context , SecondActivity::class.java).apply {
                        data = "https://picsum.photos/200/300".toUri()
                        // YOU SHOULD USE THE TYPE WITH IMPLICIT INTENT . WITH EXPLICIT INTENT ANDROID ALREADY KNOWS WHICH ACTIVITY SHOULD RECIEVE THE INTENT
                    } // EXPLICIT INTENT
                    try{
                        context.startActivity(intent)
                    }
                    catch (e : Exception){
                        println("Exception occured")
                        println(e.message)
                    }
                }
            ) {
                Text(text="Customer Care")
            }
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_MAIN)
                    intent.setPackage("com.google.android.apps.maps")
                    try{
                        context.startActivity(intent)
                    }
                    catch(e : Exception){
                        println(e.message)
                    }
                }
            ) {
                Text(text="Open Maps")
            }
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_MAIN) // THIS TELL THE ANDROID THAT OPEN YOUTUBE AS MAIN ACTIVITY (STARTING POINT OF YOUTUBE)
                    intent.setPackage("com.google.android.youtube")
                    try{
                        context.startActivity(intent)
                    }
                    catch(e : Exception){
                        println(e.message)
                    }
                }
            ) {
                Text(text="Open Youtube")
            }

            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        data = Uri.parse("https://youtu.be/J1TSjYi0pyg?list=RDJ1TSjYi0pyg")
                        setPackage("com.google.android.youtube") // FORCE TO OPEN YOUTUBE APP ONLY AND NOT THE BROWSER
                    } // THIS TELL THE ANDROID THAT OPEN YOUTUBE TO VIEW ANY VIDEO (WHICH IS KNOWN BY THE DATA HERE)

                    try{
                        context.startActivity(intent)
                    }
                    catch(e : Exception){
                        println(e.message)
                    }
                }
            ) {
                Text(text="Open Youtube Video")
            }

            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                        type="image/*"
                    }

                    try{
                        launcher.launch(intent) // USE THIS WHEN YOU WANT TO GET THE DATA FROM THE ACTIVITY YOU LAUNCHED
                    }
                    catch(e : Exception){
                        println(e.message)
                    }
                }
            ) {
                Text(text="Select Image")
            }

            if(previewImgUrl != "".toUri()){
                AsyncImage(
                    modifier = Modifier.size(400.dp , 400.dp),
                    model = previewImgUrl,
                    contentDescription = "Recieved image from gallery"
                )
            }
        }
    }
}

/*

INTENTS ARE OF TWO TYPES

1) EXPLICIT INTENTS - THEY ARE USED TO START A COMPONENT IN YOUR OWN APP BECUASE YOU KNOW THE CLASS NAME OR THE SERVICE YOU WANT TO START
2) IMPLICIT INTENTS - DO NOT NAME THE ACTUAL COMPONENT BECUASE YOU DON'T KNOW RATHER THAN YOU DECLARE A GENERAL ACTION TO PERFORM , WHICH ALLOWS A COMPONENT FROM ANOTHER APP TO HANDLE IT



An ACTION describes WHAT you want to do.

For example:

Action               Meaning
------               -------

ACTION_VIEW         Show/open something
ACTION_SEND         Send/share something
ACTION_DIAL         Open the phone dialer
ACTION_PICK         Let the user pick an item
ACTION_GET_CONTENT  Let the user select content
ACTION_EDIT         Edit something
ACTION_INSERT       Insert something


ACTION vs DATA vs TYPE vs EXTRAS
--------------------------------
--------------------------------


Intent property                  What it answers
---------------                  ---------------

ACTION                           What do I want to do?
DATA                             Which particular thing do I want to operate on?
TYPE                             What kind of data is it?
EXTRAS                           What additional information should I pass?


*/