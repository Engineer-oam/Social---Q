package com.example.ui.notification

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.notification.NotificationPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationPreferencesScreen(
    viewModel: NotificationPreferenceViewModel,
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notification Settings") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
            ) {
                val prefs = uiState.preferences

                PreferenceSectionTitle("Interactions")
                PreferenceSwitch(
                    title = "Likes",
                    checked = prefs.likesEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(likesEnabled = it)) }
                )
                PreferenceSwitch(
                    title = "Comments",
                    checked = prefs.commentsEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(commentsEnabled = it)) }
                )
                PreferenceSwitch(
                    title = "Mentions",
                    checked = prefs.mentionsEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(mentionsEnabled = it)) }
                )
                PreferenceSwitch(
                    title = "New Followers",
                    checked = prefs.followsEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(followsEnabled = it)) }
                )

                HorizontalDivider()

                PreferenceSectionTitle("Messages & Calls")
                PreferenceSwitch(
                    title = "Direct Messages",
                    checked = prefs.messagesEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(messagesEnabled = it)) }
                )
                PreferenceSwitch(
                    title = "Voice & Video Calls",
                    checked = prefs.callsEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(callsEnabled = it)) }
                )

                HorizontalDivider()

                PreferenceSectionTitle("Quiet Hours & Do Not Disturb")
                PreferenceSwitch(
                    title = "Do Not Disturb",
                    subtitle = "Mute all notifications until turned off",
                    checked = prefs.doNotDisturbEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(doNotDisturbEnabled = it)) }
                )
                PreferenceSwitch(
                    title = "Quiet Hours",
                    subtitle = "Mute notifications between ${prefs.quietHoursStart} and ${prefs.quietHoursEnd}",
                    checked = prefs.quietHoursEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(quietHoursEnabled = it)) }
                )
                
                HorizontalDivider()

                PreferenceSectionTitle("System & Security")
                PreferenceSwitch(
                    title = "Security Alerts",
                    subtitle = "Unrecognized logins and password changes (Recommended)",
                    checked = prefs.securityEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(securityEnabled = it)) }
                )
                PreferenceSwitch(
                    title = "System Announcements",
                    checked = prefs.systemEnabled,
                    onCheckedChange = { viewModel.updatePreferences(prefs.copy(systemEnabled = it)) }
                )
            }
        }
    }
}

@Composable
fun PreferenceSectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 8.dp)
    )
}

@Composable
fun PreferenceSwitch(
    title: String,
    subtitle: String? = null,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge)
            if (subtitle != null) {
                Text(
                    text = subtitle, 
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.padding(start = 16.dp)
        )
    }
}
