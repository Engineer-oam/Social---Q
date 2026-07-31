package com.example.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.auth.AuthViewModel
import com.example.ui.auth.ForgotPasswordScreen
import com.example.ui.auth.SignInScreen
import com.example.ui.auth.SignUpScreen
import com.example.ui.auth.WelcomeScreen
import com.example.ui.home.HomeScreen
import com.example.ui.onboarding.OnboardingScreen

object Routes {
    const val WELCOME = "welcome"
    const val SIGN_IN = "sign_in"
    const val SIGN_UP = "sign_up"
    const val FORGOT_PASSWORD = "forgot_password"
    const val ONBOARDING = "onboarding"
    const val HOME = "home"
}

@Composable
fun AppNavigation(authViewModel: AuthViewModel) {
    val navController = rememberNavController()
    
    // Check initial state
    val authState by authViewModel.authState.collectAsState()
    
    val startDestination = when {
        authState.isAuthenticated && authState.isOnboardingComplete -> Routes.HOME
        authState.isAuthenticated -> Routes.ONBOARDING
        else -> Routes.WELCOME
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Routes.WELCOME) {
            WelcomeScreen(
                onNavigateToSignIn = { navController.navigate(Routes.SIGN_IN) },
                onNavigateToSignUp = { navController.navigate(Routes.SIGN_UP) }
            )
        }
        composable(Routes.SIGN_IN) {
            SignInScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToForgot = { navController.navigate(Routes.FORGOT_PASSWORD) },
                onSignInSuccess = { 
                    navController.navigate(Routes.ONBOARDING) {
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }
        composable(Routes.SIGN_UP) {
            SignUpScreen(
                onNavigateBack = { navController.popBackStack() },
                onSignUpSuccess = {
                    navController.navigate(Routes.ONBOARDING) {
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }
        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                onNavigateBack = { navController.popBackStack() },
                viewModel = authViewModel
            )
        }
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onOnboardingComplete = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Routes.WELCOME) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
