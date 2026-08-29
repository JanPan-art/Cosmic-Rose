package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.Screen

data class SearchResultItem(
    val title: String,
    val subtitle: String,
    val category: String,
    val icon: ImageVector,
    val route: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchNavigationDialog(
    onDismiss: () -> Unit,
    onNavigate: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val allSearchItems = remember {
        listOf(
            SearchResultItem("Storyline Adventure", "Continue the interactive story choice branch", "Screens", Icons.Default.AutoStories, Screen.Storyline.route),
            SearchResultItem("Relic Vault", "Explore unlocked ancient relics and magic artifacts", "Screens", Icons.Default.Lock, Screen.Vault.route),
            SearchResultItem("Combat Arena", "Tactical turn-based battle encounters & vigor", "Screens", Icons.Default.Shield, Screen.Arena.route),
            SearchResultItem("Characters Codex", "Hero stats, lore, affinity, and character bios", "Screens", Icons.Default.Person, Screen.Characters.route),
            SearchResultItem("Wardrobe & Clothes", "Cosmic outfits, armor sets, and gear customization", "Screens", Icons.Default.Checkroom, Screen.Clothes.route),
            SearchResultItem("Worldbuilding Lore", "Map of Oakhaven, realm regions, and factions", "Screens", Icons.Default.Public, Screen.Worldbuilding.route),
            SearchResultItem("Chapter Directory", "Jump to specific story chapters & timelines", "Screens", Icons.Default.Book, Screen.Chapters.route),
            SearchResultItem("Intro Slideshow", "Features overview and realm artwork tour", "Screens", Icons.Default.Slideshow, Screen.IntroSlide.route),
            SearchResultItem("Supabase Cloud Sync", "Backend user authentication & cloud notes database", "Features", Icons.Default.CloudSync, Screen.Supabase.route),
            SearchResultItem("Aether Store & Payments", "Google Pay, Razorpay, Stripe, and VIP Monarch Pass", "Features", Icons.Default.Payments, Screen.Payments.route),
            SearchResultItem("Copyright & Legal", "Terms of service, privacy policy, and licenses", "Legal", Icons.Default.Gavel, Screen.Legal.route),
            SearchResultItem("Contact Support", "Feedback, realm inquiries, and team contact", "Legal", Icons.Default.Mail, Screen.Contact.route),

            // Lore & Character direct items
            SearchResultItem("Princess Celestia", "High Priestess of the Starlight Monarchy", "Characters", Icons.Default.Person, Screen.Characters.route),
            SearchResultItem("Ignis Emberheart", "Pyrokinetic Warlock of the Obsidian Spire", "Characters", Icons.Default.Person, Screen.Characters.route),
            SearchResultItem("Commander Valerius", "Silver-haired Valkyrie Knight Leader", "Characters", Icons.Default.Person, Screen.Characters.route),
            SearchResultItem("Chapter 1: The Broken Dawn", "The onset of the celestial eclipse in Oakhaven", "Chapters", Icons.Default.Book, Screen.Chapters.route),
            SearchResultItem("Chapter 2: Obsidian Spire", "Infiltration into the ancient dark fortress", "Chapters", Icons.Default.Book, Screen.Chapters.route),
            SearchResultItem("Chapter 3: Aeon Throne Room", "The ultimate convergence of star-iron fates", "Chapters", Icons.Default.Book, Screen.Chapters.route),
            SearchResultItem("Aether Crystal Packs", "Purchase crystal top-ups via Google Pay/Stripe", "Store", Icons.Default.Payments, Screen.Payments.route),
            SearchResultItem("Supabase Auth Sign-In", "Log in or register your cloud account", "Cloud", Icons.Default.CloudSync, Screen.Supabase.route)
        )
    }

    val filteredItems = remember(searchQuery, selectedCategory) {
        allSearchItems.filter { item ->
            val matchesQuery = searchQuery.isBlank() ||
                    item.title.contains(searchQuery, ignoreCase = true) ||
                    item.subtitle.contains(searchQuery, ignoreCase = true) ||
                    item.category.contains(searchQuery, ignoreCase = true)

            val matchesCategory = selectedCategory == "All" || item.category.equals(selectedCategory, ignoreCase = true)

            matchesQuery && matchesCategory
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E283C)),
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.85f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Header Search Input
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search screens, lore, chapters...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear search",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color(0xFF1E283C)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Category Filter Chips
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    listOf("All", "Screens", "Characters", "Chapters", "Features").forEach { cat ->
                        val isSelected = selectedCategory == cat
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat, style = MaterialTheme.typography.labelSmall) },
                            shape = RoundedCornerShape(12.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = Color.Black
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Results Counter
                Text(
                    text = "Matching Destinations (${filteredItems.size})",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
                )

                // Results List
                if (filteredItems.isEmpty()) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No results found for \"$searchQuery\"",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        items(filteredItems) { item ->
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFF132238)
                                ),
                                shape = RoundedCornerShape(14.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E283C)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onNavigate(item.route)
                                        onDismiss()
                                    }
                            ) {
                                Row(
                                    modifier = Modifier
                                        .padding(12.dp)
                                        .fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                        modifier = Modifier.size(40.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = item.icon,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White
                                        )
                                        Text(
                                            text = item.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = Color(0xFF1E2F52)
                                    ) {
                                        Text(
                                            text = item.category,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Close Button
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Close", color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}
