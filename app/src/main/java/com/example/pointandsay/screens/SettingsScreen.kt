package com.example.pointandsay.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pointandsay.components.LabeledSwitch


@Composable
fun SettingsScreen(onBack: () -> Unit) {
    var bilingual by remember { mutableStateOf(true) }
    var speechRate by remember { mutableStateOf(1.0f) }
    var quietMode by remember { mutableStateOf(false) }


    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Preferences", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))


        LabeledSwitch(title = "Bilingual Mode", checked = bilingual, onCheckedChange = { bilingual = it })
        Spacer(Modifier.height(12.dp))


        Text("Speech Rate: ${String.format("%.1f", speechRate)}x")
        Slider(value = speechRate, onValueChange = { speechRate = it }, valueRange = 0.7f..1.5f)
        Spacer(Modifier.height(12.dp))


        LabeledSwitch(title = "Quiet Mode (no TTS)", checked = quietMode, onCheckedChange = { quietMode = it })


        Spacer(Modifier.weight(1f))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Done") }
    }
}