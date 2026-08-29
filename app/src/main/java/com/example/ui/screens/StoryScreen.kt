package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FormatAlignLeft
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.StoryViewModel
import com.example.data.LocalStoryData
import kotlin.math.max
import kotlin.math.roundToInt

enum class ReaderTheme(val label: String, val bg: Color, val surface: Color, val text: Color, val accent: Color) {
    COSMIC_DARK("Cosmic Dark", Color(0xFF0A0F1A), Color(0xFF131722), Color(0xFFE2E2E2), Color(0xFFABC7FF)),
    MIDNIGHT_BLUE("Midnight", Color(0xFF070D18), Color(0xFF101B2E), Color(0xFFD6E3FF), Color(0xFF448FFF)),
    SEPIA_PARCHMENT("Ancient Parchment", Color(0xFF161410), Color(0xFF221F1A), Color(0xFFE8DECF), Color(0xFFE5C07B))
}

enum class ReadingViewMode {
    SINGLE_CHAPTER,
    CONTINUOUS_FEED
}

@Composable
fun StoryScreen(viewModel: StoryViewModel, modifier: Modifier = Modifier) {
    BookReaderContent(modifier = modifier)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookReaderContent(modifier: Modifier = Modifier) {
    val chapters = LocalStoryData.chapters
    var currentChapterIndex by remember { mutableIntStateOf(0) }
    var readerFontSize by remember { mutableIntStateOf(16) }
    var selectedTheme by remember { mutableStateOf(ReaderTheme.COSMIC_DARK) }
    var viewMode by remember { mutableStateOf(ReadingViewMode.SINGLE_CHAPTER) }
    var useSerifFont by remember { mutableStateOf(true) }
    var showChapterSelectorSheet by remember { mutableStateOf(false) }

    // Track completed chapters set
    val completedChapters = remember { mutableStateListOf<Int>() }

    // Scroll state for single chapter mode
    val chapterScrollState = rememberScrollState()

    // Scroll state for continuous feed mode
    val continuousListState = rememberLazyListState()

    // Reset scroll when changing chapter in single mode
    LaunchedEffect(currentChapterIndex) {
        chapterScrollState.scrollTo(0)
    }

    // Calculate progress for current mode
    val targetProgress by remember(viewMode, currentChapterIndex, chapterScrollState.value, chapterScrollState.maxValue) {
        derivedStateOf {
            if (viewMode == ReadingViewMode.SINGLE_CHAPTER) {
                val maxVal = max(1, chapterScrollState.maxValue)
                val current = chapterScrollState.value
                val scrollRatio = (current.toFloat() / maxVal.toFloat()).coerceIn(0f, 1f)
                scrollRatio
            } else {
                val total = continuousListState.layoutInfo.totalItemsCount
                if (total <= 1) 0f
                else {
                    val firstIndex = continuousListState.firstVisibleItemIndex
                    val offset = continuousListState.firstVisibleItemScrollOffset
                    val itemInfo = continuousListState.layoutInfo.visibleItemsInfo.firstOrNull()
                    val itemSize = itemInfo?.size ?: 1
                    val frac = (firstIndex.toFloat() + (offset.toFloat() / itemSize.toFloat()).coerceIn(0f, 1f)) / (total - 1).toFloat()
                    frac.coerceIn(0f, 1f)
                }
            }
        }
    }

    // Auto mark as completed if scrolled past 90%
    LaunchedEffect(targetProgress, currentChapterIndex, viewMode) {
        if (targetProgress >= 0.88f && !completedChapters.contains(currentChapterIndex)) {
            completedChapters.add(currentChapterIndex)
        }
    }

    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        label = "ReadingProgressBarAnimation"
    )

    val currentChapter = chapters.getOrElse(currentChapterIndex) { chapters.first() }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(selectedTheme.bg)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // --- TOP HEADER & CONTROLS ---
            Surface(
                color = selectedTheme.surface,
                shadowElevation = 4.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    // Top Row: Title & Action Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { showChapterSelectorSheet = true }
                                .padding(vertical = 4.dp)
                                .testTag("chapter_selector_trigger")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                contentDescription = "Chapters Menu",
                                tint = selectedTheme.accent,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "The Rose of Aeons",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = selectedTheme.accent.copy(alpha = 0.8f),
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = if (viewMode == ReadingViewMode.SINGLE_CHAPTER) currentChapter.title else "All Chapters Feed",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontFamily = if (useSerifFont) FontFamily.Serif else FontFamily.Default,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = selectedTheme.text,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        // Font sizing & mode toggles
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            // Font Size Controls
                            IconButton(
                                onClick = { if (readerFontSize > 12) readerFontSize -= 2 },
                                modifier = Modifier.size(36.dp).testTag("decrease_font_btn")
                            ) {
                                Text("-A", fontWeight = FontWeight.Bold, color = selectedTheme.text, fontSize = 13.sp)
                            }
                            IconButton(
                                onClick = { if (readerFontSize < 26) readerFontSize += 2 },
                                modifier = Modifier.size(36.dp).testTag("increase_font_btn")
                            ) {
                                Text("+A", fontWeight = FontWeight.Bold, color = selectedTheme.text, fontSize = 13.sp)
                            }

                            // View Mode Toggle (Single vs Continuous)
                            IconButton(
                                onClick = {
                                    viewMode = if (viewMode == ReadingViewMode.SINGLE_CHAPTER) {
                                        ReadingViewMode.CONTINUOUS_FEED
                                    } else {
                                        ReadingViewMode.SINGLE_CHAPTER
                                    }
                                },
                                modifier = Modifier.size(36.dp).testTag("toggle_view_mode_btn")
                            ) {
                                Icon(
                                    imageVector = if (viewMode == ReadingViewMode.SINGLE_CHAPTER) Icons.Default.Layers else Icons.Default.Bookmark,
                                    contentDescription = "Toggle View Mode",
                                    tint = selectedTheme.accent,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // --- VISUAL PROGRESS BAR & METRICS ---
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (viewMode == ReadingViewMode.SINGLE_CHAPTER) {
                                    "Chapter ${currentChapterIndex + 1} of ${chapters.size}"
                                } else {
                                    "Overall Story Progress"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = selectedTheme.text.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium
                            )

                            if (completedChapters.contains(currentChapterIndex) && viewMode == ReadingViewMode.SINGLE_CHAPTER) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Completed",
                                    tint = Color(0xFF4CAF50),
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "Completed",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF4CAF50),
                                    fontSize = 10.sp,
                                    modifier = Modifier.padding(start = 2.dp)
                                )
                            }
                        }

                        // Percentage Completed
                        val percent = (animatedProgress * 100).roundToInt()
                        Text(
                            text = "$percent% read",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = selectedTheme.accent
                            ),
                            modifier = Modifier.testTag("reading_progress_percentage")
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Visual Progress Bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(selectedTheme.text.copy(alpha = 0.15f))
                            .testTag("visual_reading_progress_bar")
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(animatedProgress.coerceIn(0.01f, 1f))
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            selectedTheme.accent.copy(alpha = 0.7f),
                                            selectedTheme.accent,
                                            Color(0xFF64FFDA)
                                        )
                                    )
                                )
                        )
                    }

                    // Chapter Step Markers (Horizontal mini step dots)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        chapters.forEachIndexed { idx, _ ->
                            val isCurrent = idx == currentChapterIndex && viewMode == ReadingViewMode.SINGLE_CHAPTER
                            val isCompleted = completedChapters.contains(idx)

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(3.dp)
                                    .padding(horizontal = 1.dp)
                                    .clip(RoundedCornerShape(1.5.dp))
                                    .background(
                                        when {
                                            isCurrent -> selectedTheme.accent
                                            isCompleted -> Color(0xFF4CAF50)
                                            idx < currentChapterIndex -> selectedTheme.accent.copy(alpha = 0.4f)
                                            else -> selectedTheme.text.copy(alpha = 0.1f)
                                        }
                                    )
                                    .clickable {
                                        currentChapterIndex = idx
                                        viewMode = ReadingViewMode.SINGLE_CHAPTER
                                    }
                            )
                        }
                    }
                }
            }

            // Quick Chapter Chips Row
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(selectedTheme.surface.copy(alpha = 0.5f))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                itemsIndexed(chapters) { idx, chap ->
                    val isSelected = (idx == currentChapterIndex && viewMode == ReadingViewMode.SINGLE_CHAPTER)
                    val isRead = completedChapters.contains(idx)

                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            currentChapterIndex = idx
                            viewMode = ReadingViewMode.SINGLE_CHAPTER
                        },
                        label = {
                            Text(
                                text = if (idx == 0) "Prologue" else "Ch $idx",
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        leadingIcon = if (isRead) {
                            {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Read",
                                    tint = Color(0xFF4CAF50),
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        } else null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = selectedTheme.accent.copy(alpha = 0.25f),
                            selectedLabelColor = selectedTheme.accent,
                            containerColor = selectedTheme.surface,
                            labelColor = selectedTheme.text.copy(alpha = 0.8f)
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = if (isSelected) selectedTheme.accent else selectedTheme.text.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier.testTag("chapter_chip_$idx")
                    )
                }
            }

            // --- MAIN READER CONTENT ---
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.TopCenter
            ) {
                if (viewMode == ReadingViewMode.SINGLE_CHAPTER) {
                    // Single Focused Chapter View
                    Column(
                        modifier = Modifier
                            .widthIn(max = 760.dp)
                            .fillMaxSize()
                            .verticalScroll(chapterScrollState)
                            .padding(horizontal = 20.dp, vertical = 16.dp)
                            .testTag("single_chapter_scroll_container")
                    ) {
                        // Chapter Header Card
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = selectedTheme.surface
                            ),
                            shape = RoundedCornerShape(16.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, selectedTheme.accent.copy(alpha = 0.2f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = selectedTheme.accent.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = if (currentChapterIndex == 0) "PROLOGUE" else "CHAPTER $currentChapterIndex",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = selectedTheme.accent,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }

                                    Text(
                                        text = "${(targetProgress * 100).roundToInt()}% completed",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = selectedTheme.accent
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = currentChapter.title,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = if (useSerifFont) FontFamily.Serif else FontFamily.Default,
                                        letterSpacing = 0.5.sp
                                    ),
                                    color = selectedTheme.accent
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Chapter Prose Text
                        Text(
                            text = currentChapter.content,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = readerFontSize.sp,
                                lineHeight = (readerFontSize * 1.65f).sp,
                                fontFamily = if (useSerifFont) FontFamily.Serif else FontFamily.Default,
                                letterSpacing = 0.3.sp
                            ),
                            color = selectedTheme.text,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        // Chapter Completion / Navigation Footer
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = selectedTheme.surface.copy(alpha = 0.8f)
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth().testTag("chapter_bottom_nav_card")
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                if (targetProgress >= 0.85f) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(bottom = 12.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Chapter Completed",
                                            tint = Color(0xFF4CAF50),
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "You've finished this chapter!",
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color(0xFF4CAF50)
                                        )
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Prev Button
                                    Button(
                                        onClick = {
                                            if (currentChapterIndex > 0) {
                                                currentChapterIndex -= 1
                                            }
                                        },
                                        enabled = currentChapterIndex > 0,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = selectedTheme.surface,
                                            contentColor = selectedTheme.text
                                        ),
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.testTag("prev_chapter_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                            contentDescription = "Previous Chapter",
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Previous")
                                    }

                                    // Mark read button
                                    OutlinedButton(
                                        onClick = {
                                            if (!completedChapters.contains(currentChapterIndex)) {
                                                completedChapters.add(currentChapterIndex)
                                            } else {
                                                completedChapters.remove(currentChapterIndex)
                                            }
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.testTag("mark_read_btn")
                                    ) {
                                        Text(
                                            text = if (completedChapters.contains(currentChapterIndex)) "✓ Done" else "Mark Read",
                                            fontSize = 12.sp,
                                            color = selectedTheme.accent
                                        )
                                    }

                                    // Next Button
                                    Button(
                                        onClick = {
                                            if (currentChapterIndex < chapters.size - 1) {
                                                if (!completedChapters.contains(currentChapterIndex)) {
                                                    completedChapters.add(currentChapterIndex)
                                                }
                                                currentChapterIndex += 1
                                            }
                                        },
                                        enabled = currentChapterIndex < chapters.size - 1,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = selectedTheme.accent,
                                            contentColor = selectedTheme.bg
                                        ),
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.testTag("next_chapter_btn")
                                    ) {
                                        Text("Next")
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = "Next Chapter",
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(90.dp))
                    }
                } else {
                    // Continuous Feed View of All Chapters
                    LazyColumn(
                        state = continuousListState,
                        modifier = Modifier
                            .widthIn(max = 760.dp)
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                            .testTag("continuous_feed_lazy_column"),
                        verticalArrangement = Arrangement.spacedBy(20.dp),
                        contentPadding = PaddingValues(bottom = 100.dp)
                    ) {
                        itemsIndexed(chapters) { idx, chapter ->
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = selectedTheme.surface.copy(alpha = 0.85f)
                                ),
                                shape = RoundedCornerShape(16.dp),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (completedChapters.contains(idx)) Color(0xFF4CAF50).copy(alpha = 0.4f) else selectedTheme.accent.copy(alpha = 0.2f)
                                ),
                                modifier = Modifier.fillMaxWidth().testTag("chapter_card_$idx")
                            ) {
                                Column(modifier = Modifier.padding(20.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = chapter.title,
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontWeight = FontWeight.Bold,
                                                fontFamily = if (useSerifFont) FontFamily.Serif else FontFamily.Default
                                            ),
                                            color = selectedTheme.accent
                                        )

                                        if (completedChapters.contains(idx)) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = "Completed",
                                                tint = Color(0xFF4CAF50),
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(14.dp))

                                    Text(
                                        text = chapter.content,
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontSize = readerFontSize.sp,
                                            lineHeight = (readerFontSize * 1.65f).sp,
                                            fontFamily = if (useSerifFont) FontFamily.Serif else FontFamily.Default
                                        ),
                                        color = selectedTheme.text
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        TextButton(
                                            onClick = {
                                                currentChapterIndex = idx
                                                viewMode = ReadingViewMode.SINGLE_CHAPTER
                                            }
                                        ) {
                                            Text(
                                                "Focus Read Chapter →",
                                                color = selectedTheme.accent,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // --- CHAPTER SELECTOR BOTTOM SHEET / DIALOG ---
    if (showChapterSelectorSheet) {
        AlertDialog(
            onDismissRequest = { showChapterSelectorSheet = false },
            confirmButton = {
                TextButton(onClick = { showChapterSelectorSheet = false }) {
                    Text("Close", color = selectedTheme.accent)
                }
            },
            title = {
                Text(
                    text = "Select Chapter",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = selectedTheme.text
                )
            },
            text = {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 400.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(chapters) { index, chapter ->
                        val isCurrent = index == currentChapterIndex
                        val isDone = completedChapters.contains(index)

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isCurrent) selectedTheme.accent.copy(alpha = 0.2f) else selectedTheme.surface,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isCurrent) selectedTheme.accent else selectedTheme.text.copy(alpha = 0.1f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    currentChapterIndex = index
                                    viewMode = ReadingViewMode.SINGLE_CHAPTER
                                    showChapterSelectorSheet = false
                                }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (index == 0) "Prologue" else "Chapter $index",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = selectedTheme.accent,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = chapter.title,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontFamily = if (useSerifFont) FontFamily.Serif else FontFamily.Default
                                        ),
                                        color = selectedTheme.text,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                if (isDone) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Read",
                                        tint = Color(0xFF4CAF50),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            },
            containerColor = selectedTheme.surface,
            shape = RoundedCornerShape(20.dp)
        )
    }
}
