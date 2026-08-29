with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'r') as f:
    lines = f.readlines()

new_lines = []
for line in lines:
    if line.strip() == "val uiState by viewModel.uiState.collectAsState()":
        break
    new_lines.append(line)

with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'w') as f:
    f.writelines(new_lines)
