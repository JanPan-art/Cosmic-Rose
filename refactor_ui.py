import re

# 1. Update CodexScreen.kt
with open('/app/applet/app/src/main/java/com/example/ui/screens/CodexScreen.kt', 'r') as f:
    codex_content = f.read()

codex_imports = """import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn"""

codex_content = codex_content.replace('import androidx.compose.foundation.lazy.LazyColumn', codex_imports)
# Replace LazyColumn with LazyVerticalGrid
codex_content = re.sub(
    r'LazyColumn\(\s*verticalArrangement = Arrangement\.spacedBy\(12\.dp\)\s*\)',
    r'LazyVerticalGrid(\n            columns = GridCells.Adaptive(minSize = 340.dp),\n            verticalArrangement = Arrangement.spacedBy(12.dp),\n            horizontalArrangement = Arrangement.spacedBy(12.dp)\n        )',
    codex_content
)
with open('/app/applet/app/src/main/java/com/example/ui/screens/CodexScreen.kt', 'w') as f:
    f.write(codex_content)


# 2. Update CharactersScreen.kt
with open('/app/applet/app/src/main/java/com/example/ui/screens/CharactersScreen.kt', 'r') as f:
    char_content = f.read()

char_imports = """import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn"""

char_content = char_content.replace('import androidx.compose.foundation.lazy.LazyColumn', char_imports)
char_content = re.sub(
    r'LazyColumn\(\s*verticalArrangement = Arrangement\.spacedBy\(12\.dp\)\s*\)',
    r'LazyVerticalGrid(\n        columns = GridCells.Adaptive(minSize = 340.dp),\n        verticalArrangement = Arrangement.spacedBy(12.dp),\n        horizontalArrangement = Arrangement.spacedBy(12.dp)\n    )',
    char_content
)
with open('/app/applet/app/src/main/java/com/example/ui/screens/CharactersScreen.kt', 'w') as f:
    f.write(char_content)


# 3. Update ChaptersScreen.kt
with open('/app/applet/app/src/main/java/com/example/ui/screens/ChaptersScreen.kt', 'r') as f:
    chap_content = f.read()

chap_imports = """import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn"""

chap_content = chap_content.replace('import androidx.compose.foundation.lazy.LazyColumn', chap_imports)
chap_content = re.sub(
    r'LazyColumn\(\s*verticalArrangement = Arrangement\.spacedBy\(12\.dp\)\s*\)',
    r'LazyVerticalGrid(\n            columns = GridCells.Adaptive(minSize = 340.dp),\n            verticalArrangement = Arrangement.spacedBy(12.dp),\n            horizontalArrangement = Arrangement.spacedBy(12.dp)\n        )',
    chap_content
)
with open('/app/applet/app/src/main/java/com/example/ui/screens/ChaptersScreen.kt', 'w') as f:
    f.write(chap_content)


# 4. Update StoryScreen.kt to center and cap width for better reading readability
with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'r') as f:
    story_content = f.read()

# Replace the Column in BookReaderContent to have horizontalAlignment Center and inner widthIn
story_pattern = r'Column\(\s*modifier = Modifier\s*\.fillMaxSize\(\)\s*\.padding\(16\.dp\)\s*\)'
story_replacement = r'''Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 800.dp)
                .fillMaxSize()
                .padding(16.dp)
        )'''

story_content = re.sub(story_pattern, story_replacement, story_content)
story_content = story_content.replace(
    '        LazyColumn(',
    '        LazyColumn('
)
# Make sure to close the Box at the end of BookReaderContent
story_content = story_content.replace(
    '''                        )
                    }
                }
            }
        }
    }
}''',
    '''                        )
                    }
                }
            }
        }
    }
    }
}'''
)

with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'w') as f:
    f.write(story_content)

print("done")
