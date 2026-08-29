# coding=utf-8

content = """package com.example.data

data class StoryChapter(val title: String, val content: String)

object LocalStoryData {
    val chapters = listOf(
        StoryChapter(
            title = "Prologue: The Note in the Nocturne",
            content = "The midnight storm wailed like a requiem over the city of Florence. Lightning forked across the Arno, illuminating spires, domes, and the gargoyles watching from rain-slick rooftops. In a forgotten attic above an abandoned music conservatory, a figure hunched over a violin case wrapped in centuries-old vellum.\\n\\nDetective Arielle D’Amato had seen death in many forms, but never like this:\\n\\nA man lay posed as if asleep at a grand piano—eyes open, a black rose clutched in his bloodless hand. On the sheet music before him, the final bars of Beethoven’s Moonlight Sonata were scrawled with equations that shouldn’t exist: symbols of quantum mechanics, patterns Da Vinci had once hidden in his notebooks, and annotations referencing “The Mechanism of Aeons.”\\n\\nThe crime scene reeked of paradox: the victim’s fingerprints suggested he died at midnight—but security footage showed him alive an hour later, vanishing from a locked room."
        ),
        StoryChapter(
            title = "Chapter 1: Blood Moon Sonata",
            content = "The storm arrived without warning, a sudden fury that battered the tiled rooftops of Florence and rattled the century-old windowpanes of Detective Arielle D’Amato’s apartment. Thunder rolled through the streets like a growl from the abyss. On the third floor of a forgotten palazzo, Arielle sat alone at his grandmother’s piano, each ivory key lit by flashes of lightning as he played the first hesitant notes of Chopin’s Nocturne in C-sharp minor.\\n\\nThe portrait watched him from the far wall—a woman cloaked in crimson robes, eyes dark as volcanic glass, lips parted as if on the verge of a scream. His grandmother, Nonna Serafina, had called the painting La Musa Cremisi—the Crimson Muse. Arielle had never believed the old stories of curses or restless spirits, until tonight.\\n\\nMidnight struck, and the air in the room thickened. A high-pitched wail cut through the storm’s roar, so piercing it felt like needles driving into his skull. He staggered backward, hands clutching his ears, eyes wide with horror as the portrait’s mouth twisted unnaturally, unleashing a shriek only he could hear. Shadows crawled along the walls, elongating like monstrous fingers."
        ),
        StoryChapter(
            title = "Chapter 2: The Green Pendant’s Secrets",
            content = "The oldest monk, Father Bastian, peers up with clouded eyes. His voice is cracked but strong:\\n\\n“Our records speak of a book born of night and flame, carried here by a knight whose bloodline was cursed to guard it. It was hidden away before the last Convergence, when the sky burned.”\\n\\nLuciene shows Father Bastian a delicate sketch of the emerald pendant. His eyes widen.\\n\\n“The Green Lion,” he whispers, trembling. “Only one of that line can wake the book.”"
        ),
        StoryChapter(
            title = "Chapter 3: The Horrors of the Heart",
            content = "Arielle stands at the lip of the ancient well. The green lion’s tears have finished their map, the constellations aligning perfectly with the Convergence overhead. The night sky—still visible through the well’s mouth—swirls with impossible colors as stars slide out of their usual places. The moon’s light flickers like a dying candle.\\n\\nHis team’s voices call after him—Luciene’s soft, terrified plea, Wren’s urgent warning—but he doesn’t hesitate. He locks eyes with Luciene one last time, silent promises shared in a single heartbeat, and leaps into the darkness."
        ),
        StoryChapter(
            title = "Chapter 4: Mystery of The Mirror World",
            content = "The monastery loomed like a wounded beast at the mountain’s summit, its towers half-swallowed by storm clouds and ivy. Arielle parked the Land Rover in a courtyard choked with wet leaves and ancient stone statues. Vitronova’s emerald glow pierced the gloom as he stepped into the cloister’s archways, each footfall echoing like a gunshot in the rain-soaked silence.\\n\\nInside, the monastery smelled of old wax and older secrets. Flickering candles lit arched hallways lined with crumbling frescoes depicting angels with mirrored shields. Between each painting, shattered mirrors hung in blackened wooden frames; their surfaces rippled subtly, as if breathing with a life of their own."
        ),
        StoryChapter(
            title = "Chapter 5: The Veiled Citadel",
            content = "Steeling themselves against the unknown, they stepped into the night, the puzzle’s words echoing in their minds—a haunting promise and a warning. The journey to reclaim the sacred gate had begun.\\n\\nThe jagged silhouette of the forgotten citadel loomed against the deep indigo of twilight, its crumbling walls veined with ancient ivy and crowned by shattered battlements clawing at the darkening sky. A heavy mist curled around the weathered stones, seeping like whispered secrets from cracks long neglected by time. The air felt charged, thick with the residue of lost centuries and unspoken vows—an atmosphere at once haunting and sacred."
        ),
        StoryChapter(
            title = "Chapter 6: Shadows of Ambition",
            content = "Beneath the fractured moonlight filtering through shattered cathedral windows, Anexus sat alone amid a clutter of ancient manuscripts and glowing arcane devices, his mind a tempest of calculation and obsession. The air around him buzzed with latent energy, a symphony of magic and science twisted into dark harmony.\\n\\nHis fingers traced the intricate sigils inked on a fragile parchment—the very same code that had confounded so many before him. Yet Anexus saw beyond the symbols, into the heartbeat beneath—the hidden pathways that led to ultimate power.\\n\\nThe room’s heavy silence was broken only by the quiet footsteps of Ariana, her presence sharp and purposeful."
        ),
        StoryChapter(
            title = "Chapter 7: The Whispering Shadows",
            content = "The morning fog clung to the city like a shroud, softening the sharp edges of the crumbling buildings and casting long, ghostly fingers over the narrow cobblestone streets. The scent of damp earth and old stone mingled with something darker—something that unsettled the soul.\\n\\nArielle stood beneath the archway of a forgotten chapel, its stained glass windows shattered and faded, as police cordoned off the scene. The body lay sprawled across the cold marble floor—an enigma carved in flesh and blood."
        ),
        StoryChapter(
            title = "Chapter 8: The Midnight Forge",
            content = "The team debated excitedly, tossing out ideas inspired by the shows and books — shape-shifting bots, AI with emotional intelligence, solar-powered energy cells mimicking leaves, and more.\\n\\nAmid the brainstorming, Shade—a usually stoic presence—cracked a rare joke: “If only we had Doraemon’s anywhere door to skip all the bureaucracy.”\\n\\nLaughter rippled through the group, breaking the tension. Even the machines seemed to hum a little brighter.\\n\\nAs the night deepened, inspiration flowed — powered by stories, science, and a dash of humor."
        ),
        StoryChapter(
            title = "Chapter 9: Shadows Over Atlantis — The Hunt for the Celestial Codex",
            content = "The dawn’s pale light faded as Arielle’s team gathered in their command center, the sacred book’s pages still warm from the monastery’s trial. Each word echoed with riddles and celestial coordinates pointing toward their next destination—an ancient underwater city whispered about in myth and buried beneath the waves: Atlantis.\\n\\n“Celestial Codex,” Luciene murmured, tracing constellations mapped within the text. “The knowledge contained in it could shift the balance of power between realms.”"
        ),
        StoryChapter(
            title = "Chapter 10: The Veil of Mirrors — AMORA’s Lament",
            content = "The laboratory was silent but for the faint hum of quantum processors and the rhythmic pulse of bio-energetic cores deep within each AMORA unit. Outside, twilight draped the city in shadows, and the first stars pierced the heavens—a cosmic dance echoing the very mysteries they sought to unravel.\\n\\nArielle stood alone before the grand obsidian mirror that dominated the chamber’s far wall. Its surface shimmered like liquid night, reflecting not just his image but fragments of worlds unseen. This mirror was no ordinary artifact; it was a gateway, a symbol—an eternal threshold between knowledge and oblivion, between self and shadow."
        )
    )
}
"""

with open('/app/applet/app/src/main/java/com/example/data/LocalStoryData.kt', 'w', encoding='utf-8') as f:
    f.write(content)

