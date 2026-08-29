package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.StoryViewModel

data class ChapterVolume(
    val id: Int,
    val romanNumber: String,
    val title: String,
    val description: String,
    val isLocked: Boolean = false
)

@Composable
fun ChaptersScreen(viewModel: StoryViewModel) {
    val volumes = remember {
        listOf(
            ChapterVolume(1, "Vol. I", "The Fractured Cosmic Realms", "The beginning of the Rose of Aeons saga."),
            ChapterVolume(2, "Vol. II", "Siege of Shadows", "A dark siege encroaches upon the realm."),
            ChapterVolume(3, "Vol. III", "Spiral of Echoes", "Echoes from the past and future collide."),
            ChapterVolume(4, "Vol. IV", "Echoes of Steel and Flame", "The clash of warriors and the burn of ancient fire."),
            ChapterVolume(5, "Vol. V", "Transformers: Spiral Uprising", "A new rising power shifts the balance.", isLocked = true),
            ChapterVolume(6, "Vol. VI", "Maze of Whispers", "Navigating the labyrinth of secrets.", isLocked = true),
            ChapterVolume(7, "Vol. VII", "Sealed Verse and Timelines", "Forbidden verses seal the timelines.", isLocked = true),
            ChapterVolume(8, "Vol. VIII", "Thalass: Echoes of the Deep Spiral", "Secrets from the deepest oceans emerge.", isLocked = true),
            ChapterVolume(9, "Vol. IX", "Tides of Silence and Spark", "A silent tide brings a new spark of hope.", isLocked = true),
            ChapterVolume(10, "Vol. X", "Echosaur: Age of Unforgotten Beasts", "Ancient beasts return to the world.", isLocked = true),
            ChapterVolume(11, "Vol. XI", "Echosaur: The Wild Beyond Time", "Beyond time, the wild prevails.", isLocked = true),
            ChapterVolume(12, "Vol. XII", "Chrono Synapse: Spiral of Nations", "Nations clash across the chronological synapse.", isLocked = true),
            ChapterVolume(13, "Vol. XIII", "Genesis Hunters", "The hunt for the origins of the cosmos begins.", isLocked = true),
            ChapterVolume(14, "Vol. XIV", "Echoes of Forbidden Bone & Bloom", "Life and death intertwine in forbidden bloom.", isLocked = true),
            ChapterVolume(15, "Vol. XV", "Echo Hearts: Warzone of the Prime Flame", "The heart of the warzone burns with prime flame.", isLocked = true),
            ChapterVolume(16, "Vol. XVI", "Fractured Reverie: The Spiral Paradox", "A paradox fractures the very reverie of reality.", isLocked = true),
            ChapterVolume(17, "Vol. XVII", "Last Leaf of Aeons", "The final leaf falls, concluding the saga.", isLocked = true)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B101A))
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Story Chapters",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        fontFamily = FontFamily.Serif
                    ),
                    color = Color(0xFFABC7FF)
                )
                Text(
                    text = "Rose of Aeons: Volumes I to XVII",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFC1C6D7)
                )
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF448FFF).copy(alpha = 0.2f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CloudDone,
                        contentDescription = "Supabase Synced",
                        tint = Color(0xFFABC7FF),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Synced",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFABC7FF)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 340.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(volumes) { volume ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (volume.isLocked) Color(0xFF131A26) else Color(0xFF1E2F4D)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp, 
                        if (volume.isLocked) Color(0xFF1E283C) else Color(0xFF448FFF).copy(alpha = 0.5f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${volume.romanNumber}: ${volume.title}",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Serif
                                ),
                                color = if (volume.isLocked) Color(0xFF6B7280) else Color(0xFFABC7FF)
                            )

                            if (volume.isLocked) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Locked",
                                    tint = Color(0xFF6B7280),
                                    modifier = Modifier.size(18.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Book,
                                    contentDescription = "Unlocked",
                                    tint = Color(0xFFABC7FF),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = volume.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (volume.isLocked) Color(0xFF4B5563) else Color(0xFFC1C6D7),
                            lineHeight = 18.sp
                        )
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}
