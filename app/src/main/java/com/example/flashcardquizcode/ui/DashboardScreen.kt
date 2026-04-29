package com.example.flashcardquizcode.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import com.example.flashcardquizcode.data.FlashCardRepository
import com.example.flashcardquizcode.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onBackClick: () -> Unit,
    onNavigateToStudy: () -> Unit = {},
    onNavigateToManage: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            // Header with flashcards title and tabs
            Column {
                Text(
                    text = "flashcards",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                // Top Navigation Tabs
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    TabItem("Study", false, onClick = onNavigateToStudy)
                    TabItem("Dashboard", true, onClick = {})
                    TabItem("Manage", false, onClick = onNavigateToManage)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Stats Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatCard(title = "Total cards", value = "5", subtitle = "in deck")
                StatCard(title = "Sessions", value = "7", subtitle = "completed")
                StatCard(title = "Accuracy", value = "78%", subtitle = "overall", valueColor = MaterialTheme.colorScheme.primary)
                StatCard(title = "Streak", value = "7", subtitle = "days", valueColor = AccentOrange)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Session Performance Chart
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Session performance",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Bar Chart
                    SessionPerformanceChart()
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Accuracy Trend Chart
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Accuracy trend",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Line Chart
                    AccuracyTrendChart()
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Card Mastery Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Card mastery",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Card Mastery List
                    CardMasteryList()
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Study Activity Heatmap
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Study activity (last 28 days)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Activity Heatmap
                    StudyActivityHeatmap()
                }
            }
        }
    }
}


@Composable
fun StatCard(title: String, value: String, subtitle: String, valueColor: Color = MaterialTheme.colorScheme.onSurface) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(8.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun SessionPerformanceChart() {
    Column {
        // Chart bars
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            val sessions = listOf(1, 2, 3, 4, 5, 6, 7)
            val gotItData = listOf(4, 5, 3, 6, 4, 7, 5)
            val missedData = listOf(2, 1, 3, 1, 2, 0, 2)
            
            sessions.forEachIndexed { index, session ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row {
                        // Missed bar (red)
                        Box(
                            modifier = Modifier
                                .width(8.dp)
                                .height(missedData[index] * 8.dp)
                                .background(Error)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        // Got it bar (green)
                        Box(
                            modifier = Modifier
                                .width(8.dp)
                                .height(gotItData[index] * 8.dp)
                                .background(Success)
                        )
                    }
                    Text(
                        text = session.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Legend
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(Success)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Got it", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(Error)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Missed", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun AccuracyTrendChart() {
    Column {
        // Simple line chart representation
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            // Draw a simple line chart using Canvas or Box
            // For now, using a simple representation
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val accuracyData = listOf(65, 70, 68, 75, 72, 78, 78)
                accuracyData.forEach { accuracy ->
                    Box(
                        modifier = Modifier
                            .width(2.dp)
                            .height(accuracy * 0.8.dp)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // X-axis labels
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun").forEach { day ->
                Text(
                    text = day,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun CardMasteryList() {
    val flashCards = listOf(
        "What is the powerhouse of the cell?" to 85,
        "What is the largest planet?" to 92,
        "Who painted the Mona Lisa?" to 78,
        "What is the capital of France?" to 95,
        "What year did WWII end?" to 70
    )
    
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        flashCards.forEach { (question, mastery) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = question,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1
                    )
                    LinearProgressIndicator(
                        progress = { mastery / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = when {
                            mastery >= 90 -> Success
                            mastery >= 70 -> Warning
                            else -> Error
                        },
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
                Text(
                    text = "$mastery%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
fun StudyActivityHeatmap() {
    // Simple heatmap representation
    Column {
        val weeks = 4
        val daysInWeek = 7
        
        for (week in 0 until weeks) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (day in 0 until daysInWeek) {
                    val intensity = when ((week * daysInWeek + day) % 7) {
                        0, 1, 2 -> SuccessLight     // Light green
                        3, 4 -> Success              // Medium green
                        5 -> SuccessDark             // Dark green
                        else -> MaterialTheme.colorScheme.surfaceVariant  // Gray (no activity)
                    }
                    
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(intensity, RoundedCornerShape(2.dp))
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
        }
        
        // Day labels
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("S", "M", "T", "W", "T", "F", "S").forEach { day ->
                Text(
                    text = day,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

