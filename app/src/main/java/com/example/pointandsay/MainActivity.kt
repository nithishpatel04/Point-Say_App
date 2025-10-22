package com.example.pointandsay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pointandsay.nav.Screen
import com.example.pointandsay.screens.CameraScreen
import com.example.pointandsay.screens.HomeScreen
import com.example.pointandsay.screens.SettingsScreen
import com.example.pointandsay.screens.SummaryScreen
import com.example.pointandsay.ui.theme.PointAndSayTheme


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PointAndSayTheme {
                val nav = rememberNavController()
                var title by remember { mutableStateOf("Point-and-Say") }
                Scaffold(
                    topBar = {
                        TopAppBar(title = { Text(title) })
                    }
                ) { padding ->
                    NavHost(
                        navController = nav,
                        startDestination = Screen.Home.route,
                        modifier = androidx.compose.ui.Modifier.padding(padding)
                    ) {
                        composable(Screen.Home.route) {
                            title = "Point-and-Say"
                            HomeScreen(
                                onStart = { nav.navigate(Screen.Camera.route) },
                                onOpenSettings = { nav.navigate(Screen.Settings.route) }
                            )
                        }
                        composable(Screen.Camera.route) {
                            title = "Find & Say"
                            CameraScreen(
                                onBack = { nav.popBackStack() },
                                onFinishSession = { nav.navigate(Screen.Summary.route) }
                            )
                        }
                        composable(Screen.Summary.route) {
                            title = "Your Stickers"
                            SummaryScreen(onDone = {
                                nav.popBackStack(Screen.Home.route, inclusive = false)
                            })
                        }
                        composable(Screen.Settings.route) {
                            title = "Settings"
                            SettingsScreen(onBack = { nav.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!")
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PointAndSayTheme {
        Greeting("Android")
    }
}