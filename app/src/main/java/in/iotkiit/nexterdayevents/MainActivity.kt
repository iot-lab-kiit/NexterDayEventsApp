package `in`.iotkiit.nexterdayevents

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.activity.ComponentActivity
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.lifecycleScope
import com.google.firebase.messaging.FirebaseMessaging
import dagger.hilt.android.AndroidEntryPoint
import `in`.iotkiit.nexterdayevents.navigation.AppNavigation
import `in`.iotkiit.nexterdayevents.ui.theme.NexterDayEventsTheme
import androidx.core.graphics.drawable.toDrawable
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        window.setBackgroundDrawable(Color.BLACK.toDrawable())
        window.statusBarColor = android.graphics.Color.BLACK

        enableEdgeToEdge()
        setContent {
            NexterDayEventsTheme {
                AppNavigation()
            }
        }
    }
}