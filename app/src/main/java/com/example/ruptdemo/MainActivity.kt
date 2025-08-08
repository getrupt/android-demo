package com.example.ruptdemo

import android.os.Bundle
import android.widget.Toast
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
import com.example.ruptdemo.ui.theme.RuptDemoTheme
import dev.rupt.rupt.Rupt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Rupt.configure(
            "YOUR_API_KEY_HERE",
            "ACCOUNT_ID",
            "EMAIL",
            "PHONE",
            {
                Toast.makeText(this, "New account", Toast.LENGTH_LONG).show()
            },
            {
                Toast.makeText(this, "Logout this device", Toast.LENGTH_LONG).show()
            },
            {
                Toast.makeText(this, "Limit exceeded", Toast.LENGTH_LONG).show()
            }, {
                Toast.makeText(this, "Challenge completed", Toast.LENGTH_LONG).show()
            })
        Rupt.attach(this, mapOf(Pair("app", "android"))) {
            Toast.makeText(this, "Attach success", Toast.LENGTH_LONG).show()
        }


        enableEdgeToEdge()
        setContent {
            RuptDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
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
    RuptDemoTheme {
        Greeting("Android")
    }
}