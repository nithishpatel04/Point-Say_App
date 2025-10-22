package com.example.pointandsay.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pointandsay.components.BigButton



@Composable
fun HomeScreen(onStart: () -> Unit, onOpenSettings: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            IconButton(onClick = onOpenSettings) {
                androidx.compose.material3.Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        }


        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
// Placeholder logo area
// Replace painterResource(...) with your logo when ready
// Image(painter = painterResource(R.drawable.ic_logo), contentDescription = "App logo")
            Text("Point-and-Say", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(16.dp))
            Text("See it. Hear it. Say it!", style = MaterialTheme.typography.bodyLarge)
        }


        BigButton(text = "Start", onClick = onStart)
    }
}