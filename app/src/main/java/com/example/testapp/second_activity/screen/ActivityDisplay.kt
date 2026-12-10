package com.example.testapp.second_activity.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.currentStateAsState

/*

In Jetpack's Lifecycle class, there is no STOPPED or PAUSED state in the Lifecycle.State enum.


The 5 Lifecycle.State Values vs. The 7 Lifecycle.Event Callbacks
----------------------------------------------------------------

Android's Lifecycle.State enum only has five possible values:

1. DESTROYED

2. INITIALIZED

3. CREATED

4. STARTED

5. RESUMED


Because there is no STOPPED state, Android treats Events as transitions between those five States:

ON_CREATE (Event) moves the state UP from INITIALIZED --> CREATED.
ON_START (Event) moves the state UP from CREATED --> STARTED.
ON_RESUME (Event) moves the state UP from STARTED --> RESUMED.
ON_PAUSE (Event) moves the state DOWN from RESUMED --> STARTED.
ON_STOP (Event) moves the state DOWN from STARTED --> CREATED.
ON_DESTROY (Event) moves the state DOWN from CREATED --> DESTROYED.



2. Why Your Own Logcat Screenshot Proved This
----------------------------------------------


Look back at your Logcat output when you left SecondActivity:

Plaintext
LIfecycle --------
CREATED
LIfecycle --------

When SecondActivity went into the background, onStop() ran—and lifecycleOwner.lifecycle.currentState literally became Lifecycle.State.CREATED! That is why your own println(currentLifecycleState.value) printed CREATED instead of STOPPED


*/

@Composable
fun ActivityDisplay(){
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentLifecycleState = lifecycleOwner.lifecycle.currentStateAsState()

    println()
    println("LIfecycle --------")
    println(currentLifecycleState.value)
    println("LIfecycle --------")
    println()

    // The onStopOrDispose block is always required for a LifecycleStartEffect. If your operation doesn't actually require cleanup, use LifecycleEventEffect instead, passing in Lifecycle.Event.ON_START.
    LifecycleStartEffect(Unit) {
        println("Inside lifecycle start effect")
        onStopOrDispose {
            println("Ran on stop or dispose")
        }
    }

    LifecycleEventEffect(Lifecycle.Event.ON_START) {
        println("the application has started")
    }

    Text("Hi")
}