package `in`.iotkiit.nexterdayevents.fcm

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import `in`.iotkiit.nexterdayevents.fcm.checkNotificationPermission
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun UserMobileScreen(context: Context, fcmToken: String?) {
    var tokenText by remember { mutableStateOf("Fetching token...") }
    var hasPermission by remember { mutableStateOf(checkNotificationPermission(context)) }

    LaunchedEffect(fcmToken) {
        fcmToken?.let { tokenText = it }
    }

    val requestPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasPermission = isGranted
        if (!isGranted) {
            Log.e("FCM", "Notification permission denied by user")
        }
    }

    val title = remember { mutableStateOf("") }
    val body = remember { mutableStateOf("") }
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("FCM Token:", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text(tokenText, modifier = Modifier.padding(16.dp))
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = title.value,
                onValueChange = {
                    title.value = it
                }
            )
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = body.value,
                onValueChange = {
                    body.value = it
                }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                if (!hasPermission) {
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                } else {
                    Log.d("FCM", "Token: eyJhbGciOiJSUzI1NiIsImtpZCI6ImE5ZGRjYTc2YzEyMzMyNmI5ZTJlODJkOGFjNDg0MWU1MzMyMmI3NmEiLCJ0eXAiOiJKV1QifQ.eyJuYW1lIjoiT00gU0hBUk1BIiwicGljdHVyZSI6Imh0dHBzOi8vbGgzLmdvb2dsZXVzZXJjb250ZW50LmNvbS9hL0FDZzhvY0sxVHdiWE1pQ1VnVENhMzRualZwc2t5cm0ySVRuVFFuY1NMX1FpMFB6NTUteUlnQT1zOTYtYyIsImlzcyI6Imh0dHBzOi8vc2VjdXJldG9rZW4uZ29vZ2xlLmNvbS9uZXh0ZXJkYXlldmVudHMtMmQ5OWUiLCJhdWQiOiJuZXh0ZXJkYXlldmVudHMtMmQ5OWUiLCJhdXRoX3RpbWUiOjE3NDM1MDk0NzEsInVzZXJfaWQiOiI5cEZlVUdrT3FsWWt4VU5BMXJ4ZTNJVjFyVzIyIiwic3ViIjoiOXBGZVVHa09xbFlreFVOQTFyeGUzSVYxclcyMiIsImlhdCI6MTc0MzUwOTQ3MSwiZXhwIjoxNzQzNTEzMDcxLCJlbWFpbCI6IjIzMDUzNjE5QGtpaXQuYWMuaW4iLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiZmlyZWJhc2UiOnsiaWRlbnRpdGllcyI6eyJnb29nbGUuY29tIjpbIjExNTU4NDIyODY1MTI2ODU5NjQ2MSJdLCJlbWFpbCI6WyIyMzA1MzYxOUBraWl0LmFjLmluIl19LCJzaWduX2luX3Byb3ZpZGVyIjoiZ29vZ2xlLmNvbSJ9fQ.HSr_kjzMK7_nDkpNU41hM-i1frzSdiUF49m2vNj7NXdRq2pwpyFt5gfLE-yzQieRQ4g0w96sFTu0bOnN_ft-wDfs-ojyJHQYj2sIj76pAxfZjYq3Mzcc-WNvtPEpj1N-tgEix6Sp6CUObL5bnQODft1z_wK0jrLJaf2fwhc6Kny9W1lTIsI9NZ2uFTOV0ZRDy_NvGIC5j6IWcst5eZl42JDNHo6LP7qqxe0w2BM6qjBpAHXYMXjHi6O_c_Ds5p9OS_CwbYuW5Y9nOc3vNTikKoUMQg9-lc584WXqbiUQ1pBj2MnzMdasFP1I4j_1nvSrZ-5IYgwXvufcBH_qhDTM6g")
                    fcmToken?.let { token ->
                        CoroutineScope(Dispatchers.IO).launch {
                            FCMHelper.sendNotification(context, token,title.value,body.value)
                        }
                    }
                }
            }) {
                Text("Send Notification")
            }
        }
    }
}