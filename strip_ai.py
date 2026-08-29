import re

with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'r') as f:
    content = f.read()

# Replace StoryScreen implementation
story_screen_pattern = r'@OptIn\(ExperimentalMaterial3Api::class\)\n@Composable\nfun StoryScreen\(.*?\n\}'
story_screen_replacement = '''@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryScreen(viewModel: StoryViewModel, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Column(modifier = modifier.fillMaxSize().background(colors.background)) {
        BookReaderContent()
    }
}'''
content = re.sub(story_screen_pattern, story_screen_replacement, content, flags=re.DOTALL)

# Remove AIStoryContent completely. It starts at "@Composable\nfun AIStoryContent" and ends at the end of the file.
ai_story_pattern = r'@Composable\nfun AIStoryContent\(.*?$'
content = re.sub(ai_story_pattern, '', content, flags=re.DOTALL | re.MULTILINE)

with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'w') as f:
    f.write(content)
