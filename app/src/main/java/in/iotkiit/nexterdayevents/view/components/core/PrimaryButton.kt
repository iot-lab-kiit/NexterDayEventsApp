package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    text: String,
    shape: Shape,
    colors: ButtonColors,
    onClick: () -> Unit = {},
    enabled: Boolean = true,
    showIcon: Boolean = false,
    icon: ImageVector = Icons.AutoMirrored.Filled.ArrowForward
) {
    Button(
        shape = shape,
        colors = colors,
        modifier = modifier,
        onClick = onClick,
        enabled = enabled
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = text,
                modifier = Modifier.padding(
                    horizontal = 24.dp,
                    vertical = 8.dp
                ),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                fontFamily = metropolisFamily
            )
            if (showIcon) {
                Icon(
                    imageVector = icon,
                    contentDescription = null
                )
            }
        }

    }
}