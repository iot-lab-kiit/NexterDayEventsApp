package com.omsharma.eventsapp.view.screens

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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.data.list.eventDetailList
import com.omsharma.eventsapp.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.EventGrid
import com.omsharma.eventsapp.view.components.profile.ProfileCard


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

            Spacer(modifier = Modifier.height(24.dp))

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.SpaceBetween
            ) {


                EventGrid(
                    headerText = "Favourite Events",
                    events = eventDetailList
                ) {
                    ProfileCard()
                }


            }
        }
    }
}




