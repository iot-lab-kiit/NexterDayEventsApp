package `in`.iotkiit.nexterdayevents.view.util

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment
import java.io.File

suspend fun downloadImage(url: String, context: Context) {
    val folderName = "Nexterday"
    val fileName = "PaymentQrNXD_${System.currentTimeMillis()}.jpg"

    val picturesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)
    val nexterdayDir = File(picturesDir, folderName)

    // Create the folder if it doesn't exist
    if (!nexterdayDir.exists()) {
        nexterdayDir.mkdirs()
    }

    val file = File(nexterdayDir, fileName)

    val request = DownloadManager.Request(Uri.parse(url))
        .setTitle("Downloading image")
        .setDescription("Saving to Nexterday folder")
        .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
        .setDestinationUri(Uri.fromFile(file)) // 👈 Use setDestinationUri instead
        .setAllowedOverMetered(true)
        .setAllowedOverRoaming(true)

    val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
    dm.enqueue(request)
}
