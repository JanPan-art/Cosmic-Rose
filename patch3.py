with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'r') as f:
    content = f.read()

# Replace val uiState by viewModel.uiState.collectAsState() with also val errorMessage
content = content.replace(
    'val uiState by viewModel.uiState.collectAsState()',
    'val uiState by viewModel.uiState.collectAsState()\n    val errorMessage by viewModel.errorMessage.collectAsState()'
)

# Replace Column( modifier = Modifier.fillMaxSize().padding(top = 8.dp) ) {
# with Box(modifier = Modifier.fillMaxSize()) { Column(modifier = Modifier.fillMaxSize().padding(top = 8.dp)) { ... } SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter)) }
target_column = """    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 8.dp)
    ) {"""

replacement_column = """    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(errorMessage) {
        errorMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearError()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 8.dp)
    ) {"""

content = content.replace(target_column, replacement_column)

# We also need to close the Box!
target_close = """                        }
                    }
                }
            }
        }
    }
}"""
# Wait, this is risky to replace by counting braces.
# I will use regex or simple finding the end of AIStoryContent.

import re
content = re.sub(r'(fun AIStoryContent.*?)(^}$)', r'\1    }\n    SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp))\n    }\n}', content, flags=re.MULTILINE|re.DOTALL)

with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'w') as f:
    f.write(content)
