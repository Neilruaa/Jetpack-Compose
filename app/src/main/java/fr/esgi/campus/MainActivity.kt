package fr.esgi.campus

import android.os.Bundle
import android.util.Log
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
import fr.esgi.campus.ui.theme.JetcpackComposeCourseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // si je met val capacity: Int = "12" j'ai une erreur de compilation Initializer type mismatch: expected 'Int', actual 'String'.
        // si je met val capacity = "douze".toInt() j'ai une erreur d'execution FATAL EXCEPTION: main at fr.esgi.campus.MainActivity.onCreate(MainActivity.kt:19)
        val capacity = "douze".toIntOrNull()
        val TAG = "Campus"
        Log.d(TAG, "Places : $capacity")
        // 2026-11-26 11:00:20.215  5777-5777  Campus fr.esgi.campus D  Places : null
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetcpackComposeCourseTheme {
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
    JetcpackComposeCourseTheme {
        Greeting("Android")
    }
}