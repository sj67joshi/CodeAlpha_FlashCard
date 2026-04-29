package com.example.flashcardquizcode

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashcardquizcode.ui.MainAppScreen
import com.example.flashcardquizcode.ui.theme.FlashCardQuizCodeTheme

class MainActivity : ComponentActivity() {
    private lateinit var sharedPreferences: SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        sharedPreferences = getSharedPreferences("app_preferences", Context.MODE_PRIVATE)
        
        setContent {
            FlashCardQuizCodeTheme {
                var showStudyScreen by remember { mutableStateOf(isFirstLaunchComplete()) }
                
                if (showStudyScreen) {
                    MainAppScreen(
                        onBackClick = { showStudyScreen = false }
                    )
                } else {
                    MainScreen(
                        onStartStudy = { 
                            showStudyScreen = true
                            markFirstLaunchComplete()
                        }
                    )
                }
            }
        }
    }
    
    private fun isFirstLaunchComplete(): Boolean {
        return sharedPreferences.getBoolean("first_launch_complete", false)
    }
    
    private fun markFirstLaunchComplete() {
        sharedPreferences.edit()
            .putBoolean("first_launch_complete", true)
            .apply()
    }
}

@Composable
fun MainScreen(
    onStartStudy: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Flashcard Quiz",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Text(
            text = "Study and test your knowledge with flashcards",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 48.dp)
        )
        
        Button(
            onClick = onStartStudy,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Start Studying",
                fontSize = 18.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    FlashCardQuizCodeTheme {
        MainScreen(onStartStudy = {})
    }
}