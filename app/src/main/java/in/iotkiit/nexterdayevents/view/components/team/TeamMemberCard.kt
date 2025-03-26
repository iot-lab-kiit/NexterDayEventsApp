package `in`.iotkiit.nexterdayevents.view.components.team

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.data.model.Member
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun TeamMemberCard(
    member: Member,
    modifier: Modifier = Modifier
) {

    val name = member.participant.detail.firstname + " " + member.participant.detail.lastname
    val email = member.participant.universityEmail

    Card(
        modifier = modifier.padding(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = name,
                fontFamily = metropolisFamily
            )
            Text(
                text = email,
                fontFamily = metropolisFamily
            )
        }
    }
}