package `in`.iotkiit.nexterdayevents.view.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.HapticFeedbackConstants
import android.view.View
import android.widget.Toast

class LinkHandler {

    fun performHapticFeedback(view: View) {
        view.performHapticFeedback(
            HapticFeedbackConstants.VIRTUAL_KEY,
            HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING
        )
    }


    private fun openUrl(url: String, context: Context, view: View) {
        performHapticFeedback(view)
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "No suitable app found to open this link", Toast.LENGTH_SHORT)
                .show()
        }
    }

    fun handleContactAction(method: LinkMethod, value: String, context: Context, view: View) {
        performHapticFeedback(view)
        try {
            when (method) {
                LinkMethod.PHONE -> {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$value"))
                    context.startActivity(intent)
                }

                LinkMethod.EMAIL -> {
                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                        data = Uri.parse("mailto:$value")
                    }
                    context.startActivity(intent)
                }

                LinkMethod.WEBSITE -> {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(value))
                    context.startActivity(intent)
                }

                LinkMethod.MAP -> openUrl(value,context, view)
                else -> Unit
            }
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "No suitable app found to handle this action",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}