package com.example.flashcardquizcode.ui

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.flashcardquizcode.ui.theme.FlashCardQuizCodeTheme

@Composable
fun MainAppScreen(
    onBackClick: () -> Unit
) {
    var currentScreen by remember { mutableStateOf("study") }
    
    when (currentScreen) {
        "study" -> StudyScreen(
            onBackClick = onBackClick,
            onNavigateToDashboard = { currentScreen = "dashboard" },
            onNavigateToManage = { currentScreen = "manage" }
        )
        "dashboard" -> DashboardScreen(
            onBackClick = onBackClick,
            onNavigateToStudy = { currentScreen = "study" },
            onNavigateToManage = { currentScreen = "manage" }
        )
        "manage" -> ManageScreen(
            onBackClick = onBackClick,
            onNavigateToStudy = { currentScreen = "study" },
            onNavigateToDashboard = { currentScreen = "dashboard" }
        )
    }
}
