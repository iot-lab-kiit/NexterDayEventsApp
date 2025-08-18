package `in`.iotkiit.nexterdayevents.view.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.core.content.FileProvider
import kotlinx.coroutines.*
import java.io.File
import java.io.InputStream
import java.net.URL

private suspend fun downloadImage(context: Context, imageUrl: String): Uri? {
    return withContext(Dispatchers.IO) {
        try {
            val url = URL(imageUrl)
            val connection = url.openConnection()
            val inputStream: InputStream = connection.getInputStream()
            val file = File(context.cacheDir, "shared_image.jpg")
            file.outputStream().use { output ->
                inputStream.copyTo(output)
            }
            FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}

fun shareEvent(context: Context, text: String, imageUrl: String) {
    CoroutineScope(Dispatchers.Main).launch {
        val imageUri = withContext(Dispatchers.IO) { downloadImage(context, imageUrl) }
        if (imageUri != null) {
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, text)
                putExtra(Intent.EXTRA_STREAM, imageUri)
                type = "image/*"
                flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
            }
            context.startActivity(Intent.createChooser(shareIntent, "Share Event"))
        } else {
            Toast.makeText(context, "Please check your internet connection", Toast.LENGTH_SHORT)
                .show()
        }
    }
}
