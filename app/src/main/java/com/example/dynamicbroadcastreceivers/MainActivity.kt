package com.example.dynamicbroadcastreceivers

import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.dynamicbroadcastreceivers.ui.theme.DynamicBroadcastReceiversTheme


// Dynamic Broadcast Receiver to listen for Airplane Mode changes: When our application is running and the user toggles Airplane Mode on or off, our receiver will log the current state to Logcat. if application is not running, it won't receive the broadcast.
class MainActivity : ComponentActivity() {

    val airplaneModeChangedReceiver = AirplaneModeChangedReceiver()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DynamicBroadcastReceiversTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        // Register the receiver to listen for airplane mode changes
        registerReceiver(airplaneModeChangedReceiver, IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED))
    }

    // Unregister the receiver when the activity is destroyed to prevent memory leaks
    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(airplaneModeChangedReceiver)
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DynamicBroadcastReceiversTheme {
        Greeting("Android")
    }
}