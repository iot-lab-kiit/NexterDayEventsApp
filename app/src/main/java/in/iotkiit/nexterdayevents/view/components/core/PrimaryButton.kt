package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    text: String = "Register",
    shape: Shape,
    colors: ButtonColors,
    onClick: () -> Unit = {}
) {


    // Button
    Button(
        onClick = onClick,
        shape = shape,
        colors = colors,
        modifier = modifier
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
    }

}