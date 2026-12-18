package com.example.testapp

import android.app.usage.NetworkStatsManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.testapp.second_activity.screen.ActivityDisplay
import com.example.testapp.second_activity.screen.ImageViewer
import com.example.testapp.second_activity.views.IntentViewModel
import com.example.testapp.ui.theme.TestAppTheme
import dagger.hilt.android.AndroidEntryPoint
import io.ktor.http.ContentType

class SecondActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val context : Context = this
        val network_manager = context.getSystemService(NETWORK_STATS_SERVICE) as NetworkStatsManager // USING CONTEXT WE CAN GET INFORMATION ABOUT THE APPLICATION OR THE ANDROID SYSTEM LIKE THIS

        val imageUrl = intent?.data?.toString() ?: ""

        setContent {
            TestAppTheme() {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ImageViewer(imageUrl)
                    Button(
                        onClick = {
                            val intent = Intent(context , MainActivity::class.java)
                            try{
                                startActivity(intent)
                            }
                            catch (e: Exception){
                                println(e.message)
                            }
                        }
                    ) {
                        Text("Move Forward to Main Activity")
                    }
                    Button(
                        onClick = {
                            val intent = Intent(context , ThirdActivity::class.java)
                            try{
                                startActivity(intent)
                            }
                            catch (e : Exception){
                                println(e.message)
                                println("Failed to start this activity")
                            }
                        }
                    ) {
                        Text("Third Activity")
                    }
                    Button(
                        onClick = {
                            finish()

                            // Closes only the current Activity and returns to whatever Activity was behind it in the stack.
                        }
                    ) {
                        Text("Back To main Activity")
                    }
                    Button(
                        onClick = {
                            finishAffinity()

                            // Closes the current Activity and every Activity below it in the same task that shares the same taskAffinity (usually your entire app's stack).
                            // WHEN TO USE:
                            // ------------
                            // Exiting the whole app (e.g., an "Exit App" button) or clearing a multi-Activity onboarding/checkout flow so pressing Back doesn't return to earlier screens.
                        }
                    ) {
                        Text("Close App")
                    }
                    Button(
                        onClick = {
                            finishAndRemoveTask()
                            // Closes the current Activity, finishes all Activities in the task, and removes the app's preview card from the Android Recents screen.
                        }
                    ) {
                        Text("Close App and Remove from Recent Screen")
                    }
                    ActivityDisplay()
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        // RUNS IF ACTIVITY IS ALREADY OPEN
        super.onNewIntent(intent)
    }

    override fun onStart() {
        super.onStart()
        println("Activity started")
    }

    override fun onStop() {
        super.onStop()
        println("Activity stopped")
    }
}