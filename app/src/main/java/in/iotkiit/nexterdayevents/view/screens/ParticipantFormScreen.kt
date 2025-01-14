package `in`.iotkiit.nexterdayevents.view.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun ParticipantFormScreen(
    name: String,
    onNameChange: (String) -> Unit,
    branch: String,
    onBranchChange: (String) -> Unit,
    phoneNumber: String,
    onPhoneNumberChange: (String) -> Unit,
    whatsappNumber: String,
    onWhatsappNumberChange: (String) -> Unit,
    studyYear: String,
    onStudyYearChange: (String) -> Unit,
    years: List<String>,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Scaffold { paddingValues ->
        Surface(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = MaterialTheme.colorScheme.surfaceContainerLowest
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Profile Icon",
                    modifier = Modifier.size(160.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Participant Details",
                    fontSize = 30.sp,
                    fontFamily = metropolisFamily,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Name Input
                OutlinedTextField(
                    value = name,
                    onValueChange = onNameChange,
                    label = { Text("Name", fontFamily = metropolisFamily) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Branch Input
                OutlinedTextField(
                    value = branch,
                    onValueChange = onBranchChange,
                    label = { Text("Branch", fontFamily = metropolisFamily) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Phone Number Input
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = onPhoneNumberChange,
                    label = { Text("Phone Number", fontFamily = metropolisFamily) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Whatsapp Number Input
                OutlinedTextField(
                    value = whatsappNumber,
                    onValueChange = {
                        if (it.length <= 10) onWhatsappNumberChange(it)
                    },
                    label = { Text("Whatsapp Number", fontFamily = metropolisFamily) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Year Dropdown
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = true }
                ) {
                    OutlinedTextField(
                        value = studyYear,
                        onValueChange = { },
                        label = { Text("Year", fontFamily = metropolisFamily) },
                        readOnly = true,
                        trailingIcon = {
                            Icon(
                                imageVector = if (expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                                contentDescription = "Select Year",
                                modifier = Modifier.clickable { expanded = !expanded }
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expanded = !expanded }
                    )

                    DropdownMenu(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .fillMaxWidth(.91f),
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        years.forEach { year ->
                            DropdownMenuItem(
                                text = {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = year,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                },
                                onClick = {
                                    onStudyYearChange(year)
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}


//@Composable
//fun ParticipantFormParent() {
//    var name by remember { mutableStateOf("") }
//    var branch by remember { mutableStateOf("") }
//    var phoneNumber by remember { mutableStateOf("") }
//    var whatsappNumber by remember { mutableStateOf("") }
//    var studyYear by remember { mutableStateOf("") }
//    val years = listOf("1st Year", "2nd Year", "3rd Year", "4th Year")
//
//    ParticipantFormScreen(
//        name = name,
//        onNameChange = { name = it },
//        branch = branch,
//        onBranchChange = { branch = it },
//        phoneNumber = phoneNumber,
//        onPhoneNumberChange = { phoneNumber = it },
//        whatsappNumber = whatsappNumber,
//        onWhatsappNumberChange = { whatsappNumber = it },
//        studyYear = studyYear,
//        onStudyYearChange = { studyYear = it },
//        years = years
//    )
//}
