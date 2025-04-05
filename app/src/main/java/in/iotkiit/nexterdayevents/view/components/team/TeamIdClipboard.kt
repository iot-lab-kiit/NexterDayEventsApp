package `in`.iotkiit.nexterdayevents.view.components.team

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily


@Composable
fun TeamIdClipboard(teamId: String) {
    val context = LocalContext.current
    val clipboardManager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(
            text = teamId,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontSize = 13.sp,
            color = Color.LightGray,
            fontFamily = metropolisFamily,
            modifier = Modifier.weight(1f)
        )

        IconButton(
            onClick = {
                val clip = ClipData.newPlainText("Team ID", teamId)
                clipboardManager.setPrimaryClip(clip)
                Toast.makeText(context, "Team ID copied to clipboard", Toast.LENGTH_SHORT).show()
            }
        ) {
            Icon(
                modifier = Modifier.size(16.dp).weight(1f),
                imageVector = Icons.Default.ContentCopy,
                contentDescription = "Copy Team ID",
                tint = Purple,
            )
        }
    }
}

@Preview
@Composable
private fun TeamIdClipBoardPrev() {
    TeamIdClipboard("fdjkhdsjkfh00000000000000000000000000000000")
}