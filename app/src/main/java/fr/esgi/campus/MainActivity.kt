package fr.esgi.campus

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
                    EventCard(
                        event = Event(
                            title = "Conférence Kotlin : Découvrez les nouveautés",
                            category = "TECH",
                            location = "Salle 204"
                        ),
                        onClick = { /* TODO */ },
                        modifier = Modifier.padding(innerPadding).padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun EventHeader(
    title: String,
    category: String,
    modifier: Modifier = Modifier,
    location: String? = null
) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = category,
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = location ?: "Lieu à confirmer",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EventHeaderPreview() {
    JetcpackComposeCourseTheme {
        EventHeader(
            title = "Atelier Jetpack Compose",
            category = "Formation",
            location = null
        )
    }
}

data class Event(
    val title: String,
    val category: String,
    val location: String? = null
)

@Composable
fun EventCard(
    event: Event,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row {
                Text(
                    text = event.title,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = event.category,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            Text(
                text = event.location ?: "Lieu à confirmer",
                style = MaterialTheme.typography.bodyMedium
            )
            TextButton(
                onClick = onClick,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(text = "Voir →")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EventCardLongTitlePreview() {
    JetcpackComposeCourseTheme {
        EventCard(
            event = Event(
                title = "Conférence Kotlin : Découvrez les nouveautés de la version 2.0 et les coroutines avancées",
                category = "TECH",
                location = "Salle 204"
            ),
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EventCardNoLocationPreview() {
    JetcpackComposeCourseTheme {
        EventCard(
            event = Event(
                title = "Conférence Kotlin",
                category = "TECH",
                location = null
            ),
            onClick = {}
        )
    }
}