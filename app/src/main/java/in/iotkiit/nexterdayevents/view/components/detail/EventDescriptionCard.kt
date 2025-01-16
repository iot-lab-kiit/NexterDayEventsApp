package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily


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
    Column(
        modifier = Modifier.padding(8.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
        ) {
            EventDetailIcon(
                shape = shape,
                backgroundColor = backgroundColor,
                icon = icon,
                iconColor = iconColor,
                modifier = Modifier.padding(8.dp)
            )

            // Title or label
            Text(
                text = label,
                color = Color.Gray,
                fontWeight = FontWeight.SemiBold,
                fontFamily = metropolisFamily,
                fontSize = 14.sp,
                modifier = Modifier.padding(4.dp)
            )
        }

        Row {
            Spacer(modifier = Modifier.width(16.dp))


            // Display multiple descriptions
            descriptions.forEach { description ->
                if (description != null) {
                    Text(
                        text = description,
                        fontSize = 14.sp,
                        fontFamily = metropolisFamily,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }

                // Add a spacer between descriptions
                Spacer(modifier = Modifier.height(8.dp))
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