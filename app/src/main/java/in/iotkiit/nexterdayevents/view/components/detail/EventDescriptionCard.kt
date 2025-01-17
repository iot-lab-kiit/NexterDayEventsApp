package `in`.iotkiit.nexterdayevents.view.components.detail

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.view.HapticFeedbackConstants
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Directions
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.util.LinkMethod

@SuppressLint("QueryPermissionsNeeded")
@Composable
fun EventDescriptionCard(
    icon: ImageVector,
    iconColor: Color,
    shape: Shape,
    backgroundColor: Color,
    label: String,
    descriptions: List<String?>,
    venueIcon: ImageVector? = null,
    contactMethod: LinkMethod? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val view = LocalView.current

    fun performHapticFeedback() {
        view.performHapticFeedback(
            HapticFeedbackConstants.VIRTUAL_KEY,
            HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING
        )
    }

    fun handleContactAction(value: String) {
        performHapticFeedback()
        try {
            val intent = when (contactMethod) {
                LinkMethod.WEBSITE -> Intent(Intent.ACTION_VIEW, Uri.parse(value))
                LinkMethod.PHONE -> Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$value")
                }

                LinkMethod.EMAIL -> Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:$value")
                }

                LinkMethod.MAP -> Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse("https://maps.google.com/maps?q=$value")
                }

                null -> return
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            val errorMessage = when (contactMethod) {
                LinkMethod.WEBSITE -> "Cannot open website"
                LinkMethod.PHONE -> "Cannot open dialer"
                LinkMethod.EMAIL -> "Cannot open email client"
                LinkMethod.MAP -> "Cannot open maps"
                null -> "Operation failed"
            }
            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
        }
    }

    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .fillMaxWidth()
            .clickable(
                enabled = contactMethod != null,
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                descriptions
                    .firstOrNull()
                    ?.let { handleContactAction(it) }
            }
    ) {
        Row(
            modifier = Modifier.weight(1f)
        ) {
            EventDetailIcon(
                shape = shape,
                backgroundColor = backgroundColor,
                icon = icon,
                iconColor = iconColor,
                modifier = modifier.padding(4.dp)
            )

            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text(
                    text = label,
                    color = Color.Gray,
                    fontFamily = metropolisFamily,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )

                Text(
                    text = descriptions.filterNotNull().joinToString(", "),
                    fontSize = 13.sp,
                    fontFamily = metropolisFamily,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }

        if (venueIcon != null) {
            Icon(
                imageVector = Icons.Outlined.Directions,
                contentDescription = "Directions",
                tint = White,
                modifier = modifier
                    .weight(0.25f)
                    .padding(8.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        performHapticFeedback()
                        try {
                            val intent =
                                Intent(Intent.ACTION_VIEW, Uri.parse("https://googlemaps.com"))
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            Toast
                                .makeText(context, "No Maps App Found", Toast.LENGTH_SHORT)
                                .show()
                        }
                    }
            )
        }
    }
}

@Composable
fun EventDetailIcon(
    shape: Shape,
    backgroundColor: Color,
    icon: ImageVector,
    iconColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = Modifier,
        shape = shape,
        color = backgroundColor,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = modifier.padding(8.dp),
            tint = iconColor
        )
    }
}