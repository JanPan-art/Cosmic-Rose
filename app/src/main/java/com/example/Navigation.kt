package com.example

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Storyline : Screen("storyline", "Reader", Icons.Filled.AutoStories)
    object Vault : Screen("vault", "Vault", Icons.Filled.Lock)
    object Codex : Screen("codex", "Codex", Icons.AutoMirrored.Filled.MenuBook)
    object Characters : Screen("characters", "Characters", Icons.Filled.Person)
    object Arena : Screen("arena", "Arena", Icons.Filled.Shield)
    object Clothes : Screen("clothes", "Clothes", Icons.Filled.Checkroom)
    object Worldbuilding : Screen("worldbuilding", "World", Icons.Filled.Public)
    object Chapters : Screen("chapters", "Chapters", Icons.Filled.Book)
    object IntroSlide : Screen("introslide", "Intro Slide", Icons.Filled.Slideshow)
    object Supabase : Screen("supabase", "Supabase Cloud", Icons.Filled.CloudSync)
    object Payments : Screen("payments", "Payments & Store", Icons.Filled.Payments)
    object Legal : Screen("legal", "Copyright", Icons.Filled.Gavel)
    object Contact : Screen("contact", "Contact Us", Icons.Filled.Mail)
}

val primaryNavItems = listOf(
    Screen.Storyline,
    Screen.Characters,
    Screen.Arena,
    Screen.Vault,
    Screen.Worldbuilding
)

val drawerNavItems = listOf(
    Screen.Storyline,
    Screen.Chapters,
    Screen.IntroSlide,
    Screen.Supabase,
    Screen.Payments,
    Screen.Characters,
    Screen.Arena,
    Screen.Clothes,
    Screen.Vault,
    Screen.Codex,
    Screen.Worldbuilding,
    Screen.Legal,
    Screen.Contact
)
