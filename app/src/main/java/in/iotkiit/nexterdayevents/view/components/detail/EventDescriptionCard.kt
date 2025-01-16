package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier
            .padding(4.dp)
            .fillMaxWidth(),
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