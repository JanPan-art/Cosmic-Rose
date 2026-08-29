with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'r') as f:
    content = f.read()

# I messed up the end of AIStoryContent. Let's find exactly where I added the SnackbarHost.
import re
content = re.sub(r'\s*SnackbarHost\(hostState = snackbarHostState.*?\n    \}\n\}', '', content, flags=re.DOTALL)

# Now I'll add it properly before the end of the AIStoryContent function.
# How do I find the end of AIStoryContent?
# AIStoryContent ends with the end of the Column, then the end of the Box, then the end of the function.
# Wait, I wrapped it in a Box at the beginning of the function!
# So there should be an extra } at the end.
content += """
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp)
        )
    }
}
"""

with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'w') as f:
    f.write(content)
