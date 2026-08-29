import re

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    content = f.read()

new_characters = """    private val defaultCharacters = listOf(
        CharacterProfile("c1", "Arielle & Luciene", "Star-Crossed Lovers", "Protagonists", "Your saga's central star-crossed lovers, bound by fate and the Book of Eclipses.", 5, 10, 10, 10, 10, 100, "Cosmic", listOf("Fate Bound")),
        CharacterProfile("c2", "Dom & Supra", "Fierce Warriors", "Protagonists", "Two fierce warriors, their stubborn hearts finding common ground in fire and steel.", 5, 20, 5, 5, 10, 100, "Fire & Steel", listOf("Stubborn Hearts")),
        CharacterProfile("c3", "Will & Aurelia", "Soulful Tragic Love", "Protagonists", "Soulful, tragic love; his music reaches her even across fractured realities.", 5, 8, 15, 10, 20, 100, "Musical Cosmic", listOf("Fractured Realities")),
        CharacterProfile("c4", "Erin & Allerine", "Rival Champions", "Protagonists", "Rival champions evolving into devoted partners.", 5, 15, 10, 10, 15, 100, "Devoted", listOf("Rivalry to Love")),
        CharacterProfile("c5", "Wren and Bulbul", "Mystic Pair", "Protagonists", "A unique and mystical pair exploring the cosmos.", 5, 10, 15, 10, 15, 100, "Mystic", listOf("Explorers")),
        CharacterProfile("c6", "Riruru & Eryx", "AI & Guardian", "Protagonists", "AI brilliance meets mysterious guardian, a bond of tech, strategy, and wonder.", 5, 10, 20, 5, 15, 100, "Tech & Wonder", listOf("Strategy")),
        CharacterProfile("c7", "Evelyn & Emanov", "Songstress & Knight", "Protagonists", "Elvian songstress and storm-hearted knight; ancient magic and fierce honor.", 5, 12, 18, 5, 15, 100, "Magic & Honor", listOf("Ancient Magic")),
        CharacterProfile("c8", "Selena & Alex (LEO)", "Nature & Storm", "Protagonists", "Seductive nature spirit tangling with the secretive, stormy king.", 5, 14, 16, 12, 18, 100, "Nature & Storm", listOf("Seductive Spirit")),
        CharacterProfile("c9", "Vivian & Tren", "Genius & Sorcerer", "Protagonists", "Musical genius and cosmic sorcerer; a clash of talents deepening into mutual respect and love.", 5, 10, 22, 10, 18, 100, "Cosmic Music", listOf("Clash of Talents")),
        CharacterProfile("c10", "Elowen & Elevyn", "Witch & Warrior", "Protagonists", "Emerald witch and elvian warrior; nature's power united in quiet strength.", 5, 15, 18, 5, 12, 100, "Nature", listOf("Quiet Strength")),
        CharacterProfile("c11", "Cipher & Dr. Max", "Hacker & Scientist", "Protagonists", "Hacker and rogue scientist; an electric, dangerous connection.", 5, 8, 25, 10, 15, 100, "Electric", listOf("Dangerous Connection")),
        CharacterProfile("c12", "Ghost & Drek (A)", "Spy & Rival", "Protagonists", "Silent spy and secretive rival; enemies-to-lovers intrigue.", 5, 12, 10, 25, 14, 100, "Intrigue", listOf("Enemies to Lovers")),
        CharacterProfile("c13", "Vesper & Athen", "Queen & Champion", "Protagonists", "Queen of serpents drawn to the storm's champion; passion tinged with danger and dark power.", 5, 16, 20, 20, 18, 100, "Dark Power", listOf("Dangerous Passion")),
        CharacterProfile("c14", "Sir Caelum & Cosmic Sage Erna", "Ghost Knight & Sage", "Protagonists", "Ghost knight and the sage of the stars; timeless romance with beauty rivaling queens.", 5, 18, 25, 15, 20, 100, "Timeless", listOf("Timeless Romance")),
        CharacterProfile("c15", "Black D Prime & Supra Prime", "Cosmic Titans", "Protagonists", "Cosmic titans bound in twisted devotion and ruinous love.", 5, 25, 25, 25, 20, 100, "Ruinous Love", listOf("Twisted Devotion")),
        CharacterProfile("c16", "Vin & Serraphine", "Werewolf & Siren", "Protagonists", "Shapeshifting werewolf and siren-queen reborn as human; primal, fierce, loyal.", 5, 22, 15, 10, 18, 100, "Primal", listOf("Fierce Loyalty")),
        CharacterProfile("c17", "Shadow Phoenix & Flame Phoenix", "Twin Souls", "Protagonists", "Twin souls of darkness and fire; a volatile, unstoppable pair.", 5, 20, 20, 20, 15, 100, "Volatile", listOf("Unstoppable")),
        CharacterProfile("c18", "Rex and Tracy", "Dynamic Duo", "Protagonists", "A powerful pair facing the cosmic realms together.", 5, 15, 15, 15, 15, 100, "Dynamic", listOf("Teamwork")),
        CharacterProfile("c19", "Vyom and Ethena", "Cosmic Wanderers", "Protagonists", "Traversing the fractured realities side by side.", 5, 12, 18, 12, 16, 100, "Wanderers", listOf("Cosmic Travel")),
        CharacterProfile("c20", "Shaw", "The Lone Wanderer", "Protagonist", "A mysterious figure in the Rose of Aeons.", 5, 14, 14, 14, 14, 100, "Neutral", listOf("Survivor")),
        CharacterProfile("c21", "Elaris and Anexus", "Aeon Legends", "Protagonists", "Legends of the Rose of Aeons.", 5, 20, 20, 20, 20, 100, "Legends", listOf("Mythic Presence"))
    )"""

# We need to replace the `private val defaultCharacters = listOf(...)` block.
# Let's find it.
pattern = r'private val defaultCharacters = listOf\(.*?\n    \)'
content = re.sub(pattern, new_characters, content, flags=re.DOTALL)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(content)
