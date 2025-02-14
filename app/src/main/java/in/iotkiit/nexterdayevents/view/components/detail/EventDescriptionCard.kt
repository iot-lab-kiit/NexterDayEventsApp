package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import `in`.iotkiit.nexterdayevents.view.util.LinkHandler
import `in`.iotkiit.nexterdayevents.view.util.LinkMethod

@Composable
fun EventDescriptionCard(
    icon: ImageVector,
    iconColor: Color,
    shape: Shape,
    backgroundColor: Color,
    label: String,
    descriptions: List<String?>,
    venueIcon: ImageVector? = null,
    linkMethod: LinkMethod? = null,
    mapsUrl: String? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val view = LocalView.current

    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .fillMaxWidth()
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

                if (linkMethod != null && linkMethod != LinkMethod.MAP) {
                    // For clickable items (email, phone, website)
                    descriptions.filterNotNull().forEach { description ->
                        Text(
                            text = description,
                            fontSize = 13.sp,
                            fontFamily = metropolisFamily,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White,
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {
                                    LinkHandler().handleContactAction(
                                        linkMethod,
                                        description,
                                        context,
                                        view
                                    )
                                }
                        )
                    }
                } else {
                    // For non-clickable items including venue text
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

        if (venueIcon != null && mapsUrl != null) {
            Box(
                modifier = Modifier
                    .weight(0.25f)
                    .padding(8.dp)
            ) {
                Icon(
                    imageVector = venueIcon,
                    contentDescription = "Directions",
                    tint = White,
                    modifier = Modifier
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            LinkHandler().handleContactAction(
                                LinkMethod.MAP,
                                mapsUrl,
                                context,
                                view
                            )
                        }
                )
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

