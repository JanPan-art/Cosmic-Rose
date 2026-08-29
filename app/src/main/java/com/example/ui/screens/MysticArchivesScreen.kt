package com.example.ui.screens
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonSearch
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.Screen
import com.example.StoryViewModel
import com.example.data.AppLanguage
import com.example.data.LanguageRegistry

data class VolumeItem(
    val id: Int,
    val romanNumber: String,
    val title: String,
    val isSelected: Boolean = false,
    val isLocked: Boolean = false
)

@Composable
fun MysticArchivesScreen(
    viewModel: StoryViewModel,
    onNavigate: (String) -> Unit
) {
    val selectedLanguage by viewModel.selectedLanguage.collectAsStateWithLifecycle()
    var expandedVolumes by remember { mutableStateOf(false) }
    var selectedVolId by remember { mutableStateOf(3) } // Vol. III default active

    val volumes = remember {
        listOf(
            VolumeItem(1, "Vol. I", "The Awakening"),
            VolumeItem(2, "Vol. II", "Echoes in Dust"),
            VolumeItem(3, "Vol. III", "Crimson Tides", isSelected = true),
            VolumeItem(4, "Vol. IV", "Shadow's Edge"),
            VolumeItem(5, "Vol. V", "Shattered Monarchy"),
            VolumeItem(6, "Vol. VI", "Starlight Sanctuary"),
            VolumeItem(7, "Vol. VII", "Valkyrie Oath"),
            VolumeItem(8, "Vol. VIII", "Obsidian Fortress"),
            VolumeItem(9, "Vol. IX", "Aether Convergence"),
            VolumeItem(10, "Vol. X", "Temporal Echoes"),
            VolumeItem(11, "Vol. XI", "Veil of Eclipse"),
            VolumeItem(12, "Vol. XII", "Rune Scribe"),
            VolumeItem(13, "Vol. XIII", "Celestial Dawn"),
            VolumeItem(14, "Vol. XIV", "Pyrokinetic Seal"),
            VolumeItem(15, "Vol. XV", "Rose of Eternity"),
            VolumeItem(16, "Vol. XVI", "Void Throne"),
            VolumeItem(17, "Vol. XVII", "Aeon Finale")
        )
    }

    val displayedVolumes = if (expandedVolumes) volumes else volumes.take(4)

    val infiniteTransition = rememberInfiniteTransition()
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF001B3F),
                        Color(0xFF000000),
                        Color(0xFF080D1A)
                    )
                )
            )
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        // --- Animated Top Emblem ---
        Box(
            modifier = Modifier
                .scale(pulseScale)
                .size(88.dp)
                .clip(CircleShape)
                .border(
                    width = 2.dp,
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color(0xFFABC7FF), Color(0xFF3ECF8E), Color(0xFFABC7FF))
                    ),
                    shape = CircleShape
                )
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_cosmic_rose),
                contentDescription = "Rose of Aeons Emblem",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Mystic Archives Main Header ---
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF131313).copy(alpha = 0.6f)
            ),
            shape = RoundedCornerShape(20.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Brush.horizontalGradient(
                    colors = listOf(Color(0xFFABC7FF).copy(alpha = 0.4f), Color(0xFF3ECF8E).copy(alpha = 0.4f))
                )
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp, horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Mystic Archives",
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    ),
                    color = Color(0xFFABC7FF),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Unlock the deep metadata of the Aeons series.",
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
                    color = Color(0xFFC1C6D7),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- Bento Grid Items: Character Details & Artifacts ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Bento Item 1: Character Details
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF131313).copy(alpha = 0.7f)
                ),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFABC7FF).copy(alpha = 0.3f)),
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigate(Screen.Characters.route) }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.PersonSearch,
                            contentDescription = null,
                            tint = Color(0xFFABC7FF),
                            modifier = Modifier.size(32.dp)
                        )
                        Text(
                            text = "CODEX",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            ),
                            color = Color(0xFFB9C7E4)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Character Details",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Explore lineages, hidden traits, and mystical affinities of the cast.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFC1C6D7),
                        lineHeight = 16.sp
                    )
                }
            }

            // Bento Item 2: Artifacts
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF131313).copy(alpha = 0.7f)
                ),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFABC7FF).copy(alpha = 0.3f)),
                modifier = Modifier
                    .weight(1f)
                    .clickable { onNavigate(Screen.Vault.route) }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoFixHigh,
                            contentDescription = null,
                            tint = Color(0xFFABC7FF),
                            modifier = Modifier.size(32.dp)
                        )
                        Text(
                            text = "RELICS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            ),
                            color = Color(0xFFB9C7E4)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Artifacts",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Examine ancient weapons, cursed items, and magical focuses.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFC1C6D7),
                        lineHeight = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // --- Translations Section ---
        Text(
            text = "Translations",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Medium
            ),
            color = Color(0xFFABC7FF),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF131313).copy(alpha = 0.6f)
            ),
            shape = RoundedCornerShape(16.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFABC7FF).copy(alpha = 0.2f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Hindi
                val hindiLang = remember { LanguageRegistry.indianLanguages.first { it.code == "hi" } }
                val isHindiActive = selectedLanguage.code == "hi"

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { viewModel.setLanguage(hindiLang) }
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = null,
                            tint = Color(0xFFB9C7E4)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Hindi (हिन्दी)",
                            style = MaterialTheme.typography.bodyLarge.copy(fontFamily = FontFamily.Serif),
                            color = Color.White
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isHindiActive) Color(0xFFABC7FF).copy(alpha = 0.2f) else Color.Transparent,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isHindiActive) Color(0xFFABC7FF) else Color(0xFF414754)
                        )
                    ) {
                        Text(
                            text = if (isHindiActive) "Active" else "Available",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isHindiActive) Color(0xFFABC7FF) else Color(0xFFC1C6D7),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                HorizontalDivider(color = Color(0xFFABC7FF).copy(alpha = 0.15f), modifier = Modifier.padding(vertical = 4.dp))

                // English
                val englishLang = remember { LanguageRegistry.globalLanguages.first { it.code == "en" } }
                val isEnglishActive = selectedLanguage.code == "en"

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { viewModel.setLanguage(englishLang) }
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = null,
                            tint = Color(0xFFB9C7E4)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "English (Global)",
                            style = MaterialTheme.typography.bodyLarge.copy(fontFamily = FontFamily.Serif),
                            color = Color.White
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isEnglishActive) Color(0xFFABC7FF).copy(alpha = 0.2f) else Color.Transparent,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isEnglishActive) Color(0xFFABC7FF) else Color(0xFF414754)
                        )
                    ) {
                        Text(
                            text = if (isEnglishActive) "Active" else "Available",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isEnglishActive) Color(0xFFABC7FF) else Color(0xFFC1C6D7),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                HorizontalDivider(color = Color(0xFFABC7FF).copy(alpha = 0.15f), modifier = Modifier.padding(vertical = 4.dp))

                // Sanskrit
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = null,
                            tint = Color(0xFFB9C7E4).copy(alpha = 0.5f)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Sanskrit (संस्कृतम्)",
                            style = MaterialTheme.typography.bodyLarge.copy(fontFamily = FontFamily.Serif),
                            color = Color.White.copy(alpha = 0.5f)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color.Transparent,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF414754).copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "Scribing...",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFC1C6D7).copy(alpha = 0.5f),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // --- Volume Selection Section ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Volume Selection",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Medium
                ),
                color = Color(0xFFABC7FF)
            )

            Icon(
                imageVector = Icons.Default.AutoStories,
                contentDescription = null,
                tint = Color(0xFFB9C7E4)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Volume Grid (2 columns)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            displayedVolumes.chunked(2).forEach { rowVolumes ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowVolumes.forEach { vol ->
                        val isSelected = vol.id == selectedVolId

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) Color(0xFF448FFF) else Color(0xFF131313).copy(alpha = 0.6f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) Color(0xFFABC7FF) else Color(0xFF414754).copy(alpha = 0.4f)
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    selectedVolId = vol.id
                                    onNavigate(Screen.Chapters.route)
                                }
                        ) {
                            Box(modifier = Modifier.padding(14.dp)) {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = vol.romanNumber,
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontFamily = FontFamily.Serif,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = if (isSelected) Color.White else Color(0xFFABC7FF)
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = vol.title,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (isSelected) Color.White.copy(alpha = 0.9f) else Color(0xFFC1C6D7),
                                        textAlign = TextAlign.Center
                                    )
                                }

                                if (isSelected) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(CircleShape)
                                            .background(Color.White)
                                            .align(Alignment.TopEnd)
                                    )
                                }
                            }
                        }
                    }

                    if (rowVolumes.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Toggle View All Volumes
        TextButton(
            onClick = { expandedVolumes = !expandedVolumes }
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (expandedVolumes) "Collapse Volumes" else "View all 17 Volumes",
                    color = Color(0xFFB9C7E4),
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = Color(0xFFB9C7E4)
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}
