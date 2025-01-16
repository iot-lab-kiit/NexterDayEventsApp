package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp


@Composable
fun EventDescriptionCard(
    icon: ImageVector,
    iconColor: Color,
    shape: Shape,
    backgroundColor: Color,
    label: String,
    descriptions: List<String?>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
    ) {
        EventDetailIcon(
            shape = shape,
            backgroundColor = backgroundColor,
            icon = icon,
            iconColor = iconColor,
            modifier = Modifier.padding(8.dp)
        )

        Column(
            modifier = Modifier.padding(4.dp),
            verticalArrangement = Arrangement.SpaceAround,
            horizontalAlignment = Alignment.Start
        ) {

            // Title or label
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                modifier = Modifier.padding(4.dp)
            )

            // Display multiple descriptions
            descriptions.forEach { description ->
                if (description != null) {
                    Text(
                        text = description,
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 12.dp)
                    )
                }
            }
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
        modifier = modifier,
        shape = shape,
        color = backgroundColor,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.padding(8.dp),
            tint = iconColor
        )
    }
}