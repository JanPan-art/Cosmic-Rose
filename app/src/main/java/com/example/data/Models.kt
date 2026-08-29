package com.example.data

import androidx.compose.runtime.Immutable

@Immutable

data class CharacterProfile(
    val id: String,
    val name: String,
    val title: String,
    val role: String,
    val bio: String,
    val level: Int = 1,
    val vigor: Int = 10,
    val arcana: Int = 14,
    val shadow: Int = 8,
    val charisma: Int = 12,
    val relationshipScore: Int = 50,
    val alignment: String = "Neutral Arcane",
    val perks: List<String> = emptyList()
)

@Immutable
data class VaultItem(
    val id: String,
    val name: String,
    val category: String, // Relic, Soul Gem, Secret Rune, Grimoire
    val rarity: String, // Common, Rare, Epic, Mythic, Cosmic
    val description: String,
    val powerEffect: String,
    val isUnlocked: Boolean = false,
    val secretRuneCode: String = ""
)

data class CodexEntry(
    val id: String,
    val title: String,
    val category: String, // Bestiary, Magic Systems, History, Factions, Celestial Lore
    val summary: String,
    val details: String,
    val unlockedInsight: String
)

data class ArenaTrial(
    val id: String,
    val title: String,
    val enemyName: String,
    val enemyType: String,
    val difficulty: String,
    val rewardText: String,
    val turnsLeft: Int = 3,
    val isVictorious: Boolean = false
)

data class CommunityPoll(
    val id: String,
    val realmQuestion: String,
    val optionA: String,
    val optionB: String,
    var votesA: Int,
    var votesB: Int,
    var userVotedOption: Int? = null // 1 for A, 2 for B
)

data class ClothingItem(
    val id: String,
    val name: String,
    val slot: String, // Robe, Armor, Cloak, Crown, Ring, Boots
    val rarity: String,
    val buffDescription: String,
    val lore: String,
    val isEquipped: Boolean = false
)

data class WorldRegion(
    val id: String,
    val name: String,
    val subtitle: String,
    val faction: String,
    val threatLevel: String,
    val description: String,
    val keyPointsOfInterest: List<String>,
    val mapX: Float = 0.5f,
    val mapY: Float = 0.5f,
    val tags: List<String> = emptyList()
)
