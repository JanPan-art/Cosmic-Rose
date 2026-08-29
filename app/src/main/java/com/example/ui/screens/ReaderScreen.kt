package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LocalStoryData

@Composable
fun ReaderScreen() {
    val chapters = LocalStoryData.chapters

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B101A))
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "The Rose of Aeons",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                fontFamily = FontFamily.Serif
            ),
            color = Color(0xFFABC7FF),
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "The Fractured Cosmic Realms",
            style = MaterialTheme.typography.titleMedium.copy(
                fontFamily = FontFamily.Serif,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            ),
            color = Color(0xFFC1C6D7),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(chapters) { chapter ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E2F4D)),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF448FFF).copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = chapter.title,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif
                            ),
                            color = Color(0xFFABC7FF)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = chapter.content,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFFE2E8F0),
                            lineHeight = 26.sp
                        )
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}
