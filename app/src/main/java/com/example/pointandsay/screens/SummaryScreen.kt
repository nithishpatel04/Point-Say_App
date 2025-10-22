package com.example.pointandsay.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun SummaryScreen(onDone: () -> Unit) {
    val stickers = listOf("🍎 Apple", "🐶 Dog", "🚗 Car") // placeholder


    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Great job!", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text("You found ${stickers.size} items this session.")
        Spacer(Modifier.height(16.dp))


        LazyColumn(Modifier.weight(1f)) {
            items(stickers) { s ->
                Card(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                    Text(s, modifier = Modifier.padding(16.dp))
                }
            }
        }


        Button(onClick = onDone, modifier = Modifier.fillMaxWidth()) {
            Text("Back to Home")
        }
    }
}