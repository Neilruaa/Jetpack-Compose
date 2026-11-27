package fr.esgi.campus

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
        
        val events = listOf(
            Event(title = "Atelier Jetpack Compose", category = "TECH", location = "Salle 101", capacity = 20),
            Event(title = "Introduction au Machine Learning", category = "DATA", location = "Amphi A", capacity = 50),
            Event(title = "Hackathon GreenTech", category = "INNOVATION", location = null, capacity = 100),
            Event(title = "Séminaire Cybersécurité", category = "SECURITY", location = "Salle 204", capacity = 0),
            Event(title = "Design System avec Figma", category = "DESIGN", location = "Salle 302", capacity = 15)
        )

        setContent {
            JetcpackComposeCourseTheme {
                EventListScreen(events = events)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventListScreen(events: List<Event>) {
    var eventList by remember { mutableStateOf(events) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Campus") })
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(eventList) { event ->
                EventCard(
                    event = event,
                    onClick = { Log.d("Campus", "Clic sur la carte : ${event.title}") },
                    onBook = { Log.d("Campus", "Réservation : ${event.title}") },
                    onFavoriteClick = {
                        eventList = eventList.map {
                            if (it == event) it.copy(isFavorite = !it.isFavorite) else it
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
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
    val location: String? = null,
    val capacity: Int,
    val isFavorite: Boolean = false
)

@Composable
fun EventCard(
    event: Event,
    onClick: () -> Unit,
    onBook: () -> Unit,
    onFavoriteClick: () -> Unit,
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
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = event.title,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyLarge
                )
                IconButton(onClick = onFavoriteClick) {
                    Icon(
                        imageVector = if (event.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favori"
                    )
                }
                Text(
                    text = event.category,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            Text(
                text = event.location ?: "Lieu à confirmer",
                style = MaterialTheme.typography.bodyMedium
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Button(
                    onClick = onBook,
                    enabled = event.capacity > 0,
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text("Réserver")
                }
                TextButton(
                    onClick = onClick
                ) {
                    Text(text = "Voir →")
                }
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
                location = "Salle 204",
                capacity = 10,
                isFavorite = true
            ),
            onClick = {},
            onBook = {},
            onFavoriteClick = {}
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
                location = null,
                capacity = 10
            ),
            onClick = {},
            onBook = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EventCardFullPreview() {
    JetcpackComposeCourseTheme {
        EventCard(
            event = Event(
                title = "Séminaire Cybersécurité",
                category = "SECURITY",
                location = "Salle 204",
                capacity = 0
            ),
            onClick = {},
            onBook = {},
            onFavoriteClick = {}
        )
    }
}