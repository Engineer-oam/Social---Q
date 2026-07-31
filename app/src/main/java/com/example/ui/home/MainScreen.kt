package com.example.ui.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.feed.FeedViewModel
import com.example.ui.feed.HomeFeedScreen
import com.example.ui.profile.ProfileViewModel
import com.example.ui.profile.ProfileScreen

@Composable
fun MainScreen(
    feedViewModel: FeedViewModel,
    profileViewModel: ProfileViewModel,
    onNavigateToCreatePost: () -> Unit,
    onNavigateToStory: (String) -> Unit,
    onNavigateToEditProfile: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToFollowers: (String) -> Unit
) {
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController = navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "feed",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("feed") {
                HomeFeedScreen(
                    viewModel = feedViewModel,
                    onNavigateToCreatePost = onNavigateToCreatePost,
                    onNavigateToStory = onNavigateToStory
                )
            }
            composable("reels") {
                val appContainer = (androidx.compose.ui.platform.LocalContext.current.applicationContext as com.example.QApplication).container
                val reelsFactory = com.example.ui.reel.ReelsViewModelFactory(
                    appContainer.reelRepository,
                    appContainer.authRepository
                )
                val reelsViewModel: com.example.ui.reel.ReelsViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = reelsFactory)
                
                com.example.ui.reel.ReelsScreen(viewModel = reelsViewModel)
            }
            composable("profile") {
                ProfileScreen(
                    viewModel = profileViewModel,
                    onEditProfile = onNavigateToEditProfile,
                    onSettings = onNavigateToSettings,
                    onFollowersClick = onNavigateToFollowers
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val items = listOf("feed", "reels", "profile")
    val icons = listOf(Icons.Default.Home, Icons.Default.PlayArrow, Icons.Default.Person)
    val labels = listOf("Home", "Reels", "Profile")
    
    NavigationBar {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        
        items.forEachIndexed { index, route ->
            NavigationBarItem(
                icon = { Icon(icons[index], contentDescription = labels[index]) },
                label = { Text(labels[index]) },
                selected = currentRoute == route,
                onClick = {
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}
