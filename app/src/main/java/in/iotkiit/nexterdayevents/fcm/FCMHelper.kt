package `in`.iotkiit.nexterdayevents.fcm

import android.content.Context
import android.util.Log
import `in`.iotkiit.nexterdayevents.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import org.json.JSONObject

object FCMHelper {
    private const val BACKEND_VERIFY_URL = BuildConfig.BACKEND_VERIFY_URL
    private const val BACKEND_NOTIFICATION_URL = BuildConfig.BACKEND_NOTIFICATION_URL


    suspend fun sendFCMTokenToBackend(context: Context, token: String): Boolean {
        return try {
            val client = OkHttpClient()
            val url = "$BACKEND_VERIFY_URL?fcmToken=$token"

            val request = Request.Builder()
                .url(url)
                .get()
                .build()

            withContext(Dispatchers.IO) {
                val response = client.newCall(request).execute()
                Log.d("FCMHelper", "Backend Token Verification Response: ${response.code}")
                response.isSuccessful
            }
        } catch (e: Exception) {
            Log.e("FCMHelper", "Error sending FCM token to backend", e)
            false
        }
    }


    suspend fun sendNotification(context: Context, deviceToken: String, title: String, body: String) {
        try {
            val jsonBody = JSONObject().apply {
                put("token", deviceToken)
                put("title", title)
                put("body", body)
            }

            val client = OkHttpClient()
            val requestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                jsonBody.toString()
            )

            val request = Request.Builder()
                .url(BACKEND_NOTIFICATION_URL)
                .post(requestBody)
                .addHeader("Content-Type", "application/json")
                .build()

            withContext(Dispatchers.IO) {
                val response = client.newCall(request).execute()
                Log.d("FCMHelper", "Notification API Response Code: ${response.code}")
                Log.d("FCMHelper", "Response Body: ${response.body?.string()}")
            }

        } catch (e: Exception) {
            Log.e("FCMHelper", "Error sending notification via backend", e)
        }
    }
}
