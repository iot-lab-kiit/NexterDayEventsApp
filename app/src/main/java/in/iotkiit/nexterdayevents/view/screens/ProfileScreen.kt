package `in`.iotkiit.nexterdayevents.view.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.omsharma.eventsapp.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.ProfileCard
import `in`.iotkiit.nexterdayevents.data.list.eventDetailList
import `in`.iotkiit.nexterdayevents.view.components.profile.EventGrid

@Composable
fun ProfileScreen(
    onBackClick: () -> Unit = {},
    onLogOutClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopBar(
                title = "Profile",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onBackClick()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
            )
        }

    ) { innerPadding ->

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surfaceContainerLowest
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                // Profile Card and Favourite Events
                EventGrid(
                    headerText = "Favourite Events",
                    events = eventDetailList
                ) {
                    ProfileCard()
                }

                // Logout Button
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { onLogOutClick() },
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxSize()
                ) {
                    Text(text = "Log Out")
                }

            }
        }
    }
}
