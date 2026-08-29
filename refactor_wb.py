import re

# Update WorldbuildingScreen.kt
with open('/app/applet/app/src/main/java/com/example/ui/screens/WorldbuildingScreen.kt', 'r') as f:
    wb_content = f.read()

wb_imports = """import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn"""

wb_content = wb_content.replace('import androidx.compose.foundation.lazy.LazyColumn', wb_imports)
wb_content = re.sub(
    r'LazyColumn\(\s*verticalArrangement = Arrangement\.spacedBy\(16\.dp\)\s*\)',
    r'LazyVerticalGrid(\n            columns = GridCells.Adaptive(minSize = 340.dp),\n            verticalArrangement = Arrangement.spacedBy(16.dp),\n            horizontalArrangement = Arrangement.spacedBy(16.dp)\n        )',
    wb_content
)
with open('/app/applet/app/src/main/java/com/example/ui/screens/WorldbuildingScreen.kt', 'w') as f:
    f.write(wb_content)

print("done")
