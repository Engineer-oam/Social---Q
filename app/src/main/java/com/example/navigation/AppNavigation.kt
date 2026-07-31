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
import com.example.ui.home.MainScreen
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
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            
            val feedViewModelFactory = com.example.ui.feed.FeedViewModelFactory(
                appContainer.postRepository,
                appContainer.storyRepository,
                appContainer.authRepository
            )
            val feedViewModel: com.example.ui.feed.FeedViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = feedViewModelFactory)
            
            val profileViewModelFactory = com.example.ui.profile.ProfileViewModelFactory(
                appContainer.profileRepository,
                appContainer.authRepository
            )
            val profileViewModel: com.example.ui.profile.ProfileViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = profileViewModelFactory)
            
            MainScreen(
                feedViewModel = feedViewModel,
                profileViewModel = profileViewModel,
                onNavigateToCreatePost = { navController.navigate("create_post") },
                onNavigateToStory = { storyId -> navController.navigate("story/$storyId") },
                onNavigateToEditProfile = { navController.navigate("edit_profile") },
                onNavigateToSettings = { navController.navigate("settings") },
                onNavigateToFollowers = { id -> navController.navigate("followers/$id") },
                onNavigateToChat = { convId -> navController.navigate("chat/$convId") },
                onNavigateToCalls = { navController.navigate("callHistory") },
                onNavigateToNotifications = { navController.navigate("notifications") }
            )
        }
        
        composable("notifications") {
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val factory = com.example.ui.notification.NotificationCenterViewModelFactory(appContainer.notificationRepository)
            val viewModel: com.example.ui.notification.NotificationCenterViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
            
            com.example.ui.notification.NotificationCenterScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToPreferences = { navController.navigate("notification_preferences") }
            )
        }
        
        composable("notification_preferences") {
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val factory = com.example.ui.notification.NotificationPreferenceViewModelFactory(appContainer.notificationRepository)
            val viewModel: com.example.ui.notification.NotificationPreferenceViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
            
            com.example.ui.notification.NotificationPreferencesScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("create_post") {
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val factory = com.example.ui.composer.CreatePostViewModelFactory(
                appContainer.postRepository,
                appContainer.authRepository
            )
            val viewModel: com.example.ui.composer.CreatePostViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
            
            com.example.ui.composer.CreatePostScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("story/{storyId}") { backStackEntry ->
            val storyId = backStackEntry.arguments?.getString("storyId") ?: return@composable
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val factory = com.example.ui.story.StoryViewerViewModelFactory(
                appContainer.storyRepository,
                appContainer.authRepository,
                storyId
            )
            val viewModel: com.example.ui.story.StoryViewerViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
            
            com.example.ui.story.StoryViewerScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("edit_profile") {
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val editProfileViewModelFactory = com.example.ui.profile.edit.EditProfileViewModelFactory(
                appContainer.profileRepository,
                appContainer.authRepository
            )
            val editProfileViewModel: com.example.ui.profile.edit.EditProfileViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = editProfileViewModelFactory)
            
            com.example.ui.profile.edit.EditProfileScreen(
                viewModel = editProfileViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("settings") {
            com.example.ui.profile.settings.ProfileSettingsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToProfessional = { navController.navigate("professional_profile") },
                onNavigateToBusiness = { navController.navigate("business_profile") },
                onNavigateToVerification = { navController.navigate("verification") }
            )
        }
        
        composable("professional_profile") {
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val factory = com.example.ui.professional.ProfessionalProfileViewModelFactory(
                appContainer.professionalRepository,
                appContainer.authRepository
            )
            val viewModel: com.example.ui.professional.ProfessionalProfileViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
            
            com.example.ui.professional.ProfessionalProfileScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("business_profile") {
            com.example.ui.business.BusinessProfileScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("verification") {
            com.example.ui.verification.VerificationScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("followers/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: return@composable
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val followersViewModelFactory = com.example.ui.follower.FollowersViewModelFactory(
                appContainer.followerRepository,
                userId
            )
            val followersViewModel: com.example.ui.follower.FollowersViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = followersViewModelFactory)
            
            com.example.ui.follower.FollowersScreen(
                viewModel = followersViewModel,
                initialTab = 0,
                onNavigateBack = { navController.popBackStack() },
                onProfileClick = { id -> /* Navigate to profile */ }
            )
        }

        composable("chat/{conversationId}") { backStackEntry ->
            val conversationId = backStackEntry.arguments?.getString("conversationId") ?: return@composable
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val factory = com.example.ui.messaging.ChatViewModelFactory(
                conversationId,
                appContainer.conversationRepository,
                appContainer.messageRepository
            )
            val viewModel: com.example.ui.messaging.ChatViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
            
            com.example.ui.messaging.ChatScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCall = { id, isVideo -> navController.navigate("call/$id/$isVideo") }
            )
        }

        composable("callHistory") {
            val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
            val factory = com.example.ui.call.CallViewModelFactory(
                appContainer.callRepository
            )
            val viewModel: com.example.ui.call.CallViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
            
            com.example.ui.call.CallHistoryScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("call/{userId}/{isVideo}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: "Unknown"
            val isVideo = backStackEntry.arguments?.getString("isVideo")?.toBoolean() ?: false
            
            com.example.ui.call.CallScreen(
                userId = userId,
                isVideo = isVideo,
                onEndCall = { navController.popBackStack() }
            )
        }
    }
}
