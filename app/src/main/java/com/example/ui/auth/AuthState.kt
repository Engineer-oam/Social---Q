package com.example.ui.auth

data class AuthState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val isOnboardingComplete: Boolean = false,
    val error: String? = null,
    val isOffline: Boolean = false,
    val emailVerified: Boolean = false
)
