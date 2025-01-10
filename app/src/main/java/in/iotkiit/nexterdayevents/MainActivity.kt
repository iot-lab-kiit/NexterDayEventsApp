package `in`.iotkiit.nexterdayevents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import `in`.iotkiit.nexterdayevents.navigation.AppNavigation
import `in`.iotkiit.nexterdayevents.ui.theme.EventsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EventsAppTheme {
                AppNavigation()
            }
        }
    }
}