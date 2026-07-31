package com.example.ui.onboarding

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.auth.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(
    onOnboardingComplete: () -> Unit,
    viewModel: AuthViewModel
) {
    var step by remember { mutableStateOf(0) }
    var username by remember { mutableStateOf("") }
    
    val steps = listOf(
        "Email Verification", 
        "Username Selection", 
        "Profile Setup", 
        "Interest Selection", 
        "Privacy Setup", 
        "Notification Permissions"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(steps[step]) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            when (step) {
                0 -> {
                    Text(
                        text = "Verify your email",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("We've sent a verification link to your email address. Please click the link to verify your account, then click Continue.")
                }
                1 -> {
                    Text(
                        text = "Choose your username",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("This is how people will find you on Q.")
                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Username") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                2 -> {
                    Text(
                        text = "Set up your profile",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("Add a photo and bio so people know who you are.")
                    OutlinedTextField(
                        value = "",
                        onValueChange = { },
                        label = { Text("Bio") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )
                }
                3 -> {
                    Text(
                        text = "What are you interested in?",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("Select a few topics to personalize your feed.")
                    // Mock interests
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(selected = true, onClick = {}, label = { Text("Technology") })
                        FilterChip(selected = false, onClick = {}, label = { Text("Design") })
                        FilterChip(selected = false, onClick = {}, label = { Text("Art") })
                    }
                }
                4 -> {
                    Text(
                        text = "Privacy Setup",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("Choose who can see your profile and posts.")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        Text("Private Account")
                        Switch(checked = false, onCheckedChange = {})
                    }
                }
                5 -> {
                    Text(
                        text = "Stay updated",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("Turn on notifications so you don't miss out on important updates and messages.")
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = {
                    if (step < steps.size - 1) {
                        step++
                    } else {
                        viewModel.completeOnboarding(onOnboardingComplete)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(bottom = 32.dp),
                enabled = step != 1 || username.isNotBlank(),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(if (step == steps.size - 1) "Complete Setup" else "Continue", fontWeight = FontWeight.Bold)
            }
        }
    }
}
