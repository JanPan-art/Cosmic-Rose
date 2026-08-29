package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.R

data class SlideData(
    val title: String,
    val subtitle: String,
    val description: String,
    val icon: ImageVector,
    val accentColor: Color,
    val highlightTag: String,
    val drawableResId: Int? = null
)

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun IntroSlideScreen(
    onExploreClick: () -> Unit
) {
    val slides = remember {
        listOf(
            SlideData(
                title = "The Rose of Aeons",
                subtitle = "An Eternal Cosmic Legend",
                description = "Step into the shattered realm of Oakhaven, where ancient monarchies, star-iron artifacts, and temporal choices weave an endless cosmic tapestry.",
                icon = Icons.Default.AutoStories,
                accentColor = Color(0xFFABC7FF),
                highlightTag = "INTERACTIVE FANTASY",
                drawableResId = R.drawable.img_cosmic_rose
            ),
            SlideData(
                title = "Multilingual Arcana & Castle",
                subtitle = "Read in 10 Realm Languages",
                description = "Seamlessly switch narrative dialects—English, High Elven, Runes, Japanese, Spanish, and more—with instant real-time translation.",
                icon = Icons.Default.Translate,
                accentColor = Color(0xFFBFC2FF),
                highlightTag = "DYNAMIC DUAL-LANG",
                drawableResId = R.drawable.img_castle_aeons
            ),
            SlideData(
                title = "Celestial Valkyrie & Arena",
                subtitle = "Forge Artifacts & Challenge Fate",
                description = "Collect legendary runes, unlock secret codex logs, and test your battle vigor in tactical turn-based combat encounters.",
                icon = Icons.Default.Shield,
                accentColor = Color(0xFFFFB4AB),
                highlightTag = "TACTICAL COMBAT",
                drawableResId = R.drawable.img_celestial_valkyrie
            ),
            SlideData(
                title = "Aether Crystal Treasury",
                subtitle = "Supabase & Multi-Gateway Integration",
                description = "Sync notes to Supabase Cloud and access Aether Crystal packs powered by Google Pay, Razorpay, and Stripe.",
                icon = Icons.Default.Explore,
                accentColor = Color(0xFF3ECF8E),
                highlightTag = "CLOUD & PAYMENTS",
                drawableResId = R.drawable.img_aether_crystals
            )
        )
    }

    var currentSlideIndex by remember { mutableStateOf(0) }
    var isForwardAnimation by remember { mutableStateOf(true) }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF070B14),
                        Color(0xFF0F172A),
                        Color(0xFF070B14)
                    )
                )
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // --- Top Bar Badge ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = slides[currentSlideIndex].accentColor.copy(alpha = 0.15f),
                border = androidx.compose.foundation.BorderStroke(1.dp, slides[currentSlideIndex].accentColor.copy(alpha = 0.4f))
            ) {
                Text(
                    text = slides[currentSlideIndex].highlightTag,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp),
                    color = slides[currentSlideIndex].accentColor,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            TextButton(onClick = onExploreClick) {
                Text(
                    text = "Skip Intro",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }

        // --- Animated Slide Body ---
        AnimatedContent(
            targetState = currentSlideIndex,
            transitionSpec = {
                if (isForwardAnimation) {
                    (slideInHorizontally { width -> width } + fadeIn()) togetherWith
                            (slideOutHorizontally { width -> -width } + fadeOut())
                } else {
                    (slideInHorizontally { width -> -width } + fadeIn()) togetherWith
                            (slideOutHorizontally { width -> width } + fadeOut())
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 16.dp),
            label = "slideContent"
        ) { page ->
            val slide = slides[page]

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Central Glowing Artwork / Icon Container
                Box(
                    modifier = Modifier
                        .scale(pulseScale)
                        .size(180.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    slide.accentColor.copy(alpha = 0.35f),
                                    Color.Transparent
                                )
                            )
                        )
                        .border(2.dp, slide.accentColor.copy(alpha = 0.6f), RoundedCornerShape(24.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    if (slide.drawableResId != null) {
                        Image(
                            painter = painterResource(id = slide.drawableResId),
                            contentDescription = slide.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Icon(
                            imageVector = slide.icon,
                            contentDescription = null,
                            tint = slide.accentColor,
                            modifier = Modifier.size(64.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = slide.title,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    ),
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = slide.subtitle,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Medium),
                    color = slide.accentColor,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = slide.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )
            }
        }

        // --- Bottom Navigation & Dots ---
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Page Indicator Dots
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                slides.indices.forEach { index ->
                    val isSelected = index == currentSlideIndex
                    val widthAnimated by animateDpAsState(
                        targetValue = if (isSelected) 28.dp else 10.dp,
                        label = "dotWidth"
                    )

                    Box(
                        modifier = Modifier
                            .height(10.dp)
                            .width(widthAnimated)
                            .clip(RoundedCornerShape(5.dp))
                            .background(
                                if (isSelected) slides[currentSlideIndex].accentColor else Color(0xFF2C3854)
                            )
                            .clickable {
                                isForwardAnimation = index > currentSlideIndex
                                currentSlideIndex = index
                            }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        if (currentSlideIndex > 0) {
                            isForwardAnimation = false
                            currentSlideIndex--
                        }
                    },
                    enabled = currentSlideIndex > 0
                ) {
                    Icon(
                        imageVector = Icons.Default.ChevronLeft,
                        contentDescription = "Previous Slide",
                        tint = if (currentSlideIndex > 0) Color.White else Color.Gray
                    )
                }

                if (currentSlideIndex == slides.size - 1) {
                    Button(
                        onClick = onExploreClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = slides[currentSlideIndex].accentColor
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 16.dp)
                            .height(50.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = Color.Black
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Begin Journey",
                            color = Color.Black,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                } else {
                    Button(
                        onClick = {
                            isForwardAnimation = true
                            currentSlideIndex++
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = slides[currentSlideIndex].accentColor
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 16.dp)
                            .height(50.dp)
                    ) {
                        Text(
                            text = "Next Slide",
                            color = Color.Black,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = null,
                            tint = Color.Black
                        )
                    }
                }

                IconButton(
                    onClick = {
                        if (currentSlideIndex < slides.size - 1) {
                            isForwardAnimation = true
                            currentSlideIndex++
                        }
                    },
                    enabled = currentSlideIndex < slides.size - 1
                ) {
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Next Slide",
                        tint = if (currentSlideIndex < slides.size - 1) Color.White else Color.Gray
                    )
                }
            }
        }
    }
}
