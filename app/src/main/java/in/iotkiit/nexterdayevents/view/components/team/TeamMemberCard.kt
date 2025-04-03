package `in`.iotkiit.nexterdayevents.view.components.team

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.data.model.Member
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun TeamMemberCard(
    isLeader: Boolean,
    member: Member,
    onRemoveMember: () -> Unit = {},
    modifier: Modifier = Modifier
) {

    val name = member.participant.detail.firstname + " " + member.participant.detail.lastname
    val email = member.participant.universityEmail

    if (!isLeader) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .padding(16.dp)
                .border(Dp.Hairline, shape = RoundedCornerShape(8.dp), color = Purple),
        ) {
            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(8.dp)
            ) {
                Text(
                    text = name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = metropolisFamily,
                    color = Color.White
                )
                Text(
                    text = email,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Thin,
                    fontFamily = metropolisFamily,
                    color = Color.White
                )
            }
        }
    } else {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp)
                .border(Dp.Hairline, shape = RoundedCornerShape(8.dp), color = Purple),
        ) {
            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(8.dp)
            ) {
                Text(
                    text = name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = metropolisFamily,
                    color = Color.White
                )
                Text(
                    text = email,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Thin,
                    fontFamily = metropolisFamily,
                    color = Color.White
                )
            }
            Icon(
                imageVector = Icons.Outlined.Delete,
                contentDescription = "Remove Member",
                tint = Red,
                modifier = Modifier
                    .padding(4.dp)
                    .clickable { onRemoveMember() }
            )
        }
    }
}