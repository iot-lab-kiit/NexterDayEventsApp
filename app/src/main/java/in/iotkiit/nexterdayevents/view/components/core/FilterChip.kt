package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.ui.theme.DarkGray
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import java.util.Locale.getDefault

@Composable
fun FilterChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    InputChip(
        modifier = Modifier.padding(horizontal = 4.dp),
        onClick = onClick,
        label = {
            Text(
                text = text.replaceFirstChar { if (it.isLowerCase()) it.titlecase(getDefault()) else it.toString() },
                fontFamily = metropolisFamily,
                maxLines = 1
            )
        },
        selected = selected,
        trailingIcon = {
            if (selected) {
                Icon(
                    Icons.Default.Close,
                    contentDescription = "Remove",
                    modifier = Modifier
                        .size(InputChipDefaults.AvatarSize)
                        .padding(vertical = 4.dp)
                )
            }
        },
        colors = InputChipDefaults.inputChipColors(
            containerColor = DarkGray,
            labelColor = Color.LightGray,
            selectedContainerColor = Gray,
            selectedLabelColor = White,
        ),
        shape = RoundedCornerShape(8.dp)
    )
}