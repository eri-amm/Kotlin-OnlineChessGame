package com.test.onlinechessgame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.test.onlinechessgame.ui.play.PlayScreen
import com.test.onlinechessgame.ui.screens.SettingsScreen
import com.test.onlinechessgame.ui.screens.TutorialScreen
import com.test.onlinechessgame.ui.theme.OnlineChessGameTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OnlineChessGameTheme {
                OnlineChessGameApp()
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    TUTORIAL("Tutorial", Icons.Default.Info),
    PLAY("Play", Icons.Default.PlayArrow),
    SETTINGS("Settings", Icons.Default.Settings),
}

@Composable
fun OnlineChessGameApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.PLAY) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach { destination ->
                item(
                    icon = {
                        Icon(
                            imageVector = destination.icon,
                            contentDescription = destination.label
                        )
                    },
                    label = { Text(destination.label) },
                    selected = destination == currentDestination,
                    onClick = { currentDestination = destination }
                )
            }
        }
    ) {
        // Render screen based on current selection
        when (currentDestination) {
            AppDestinations.TUTORIAL -> TutorialScreen(modifier = Modifier.fillMaxSize())
            AppDestinations.PLAY -> PlayScreen(modifier = Modifier.fillMaxSize())
            AppDestinations.SETTINGS -> SettingsScreen(modifier = Modifier.fillMaxSize())
        }
    }
}