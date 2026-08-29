import re

with open('/app/applet/app/src/main/java/com/example/ui/screens/ChaptersScreen.kt', 'r') as f:
    content = f.read()

new_volumes = """    val volumes = remember {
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
    }"""

pattern = r'    val volumes = remember \{\n        listOf\(.*?\n        \)\n    \}'
content = re.sub(pattern, new_volumes, content, flags=re.DOTALL)

with open('/app/applet/app/src/main/java/com/example/ui/screens/ChaptersScreen.kt', 'w') as f:
    f.write(content)
