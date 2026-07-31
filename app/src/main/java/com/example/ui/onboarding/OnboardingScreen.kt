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
    
    val steps = listOf("Username Selection", "Profile Setup", "Privacy Setup")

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
                1 -> {
                    Text(
                        text = "Set up your profile",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("Add a photo and bio so people know who you are.")
                    // Mock UI for photo/bio
                    Box(modifier = Modifier.fillMaxWidth().height(150.dp).padding(16.dp)) {
                        Text("Photo placeholder")
                    }
                }
                2 -> {
                    Text(
                        text = "Privacy & Notifications",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("Manage who can see your activity and when you get notified.")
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
                enabled = step != 0 || username.isNotBlank(),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(if (step == steps.size - 1) "Complete Setup" else "Next", fontWeight = FontWeight.Bold)
            }
        }
    }
}
