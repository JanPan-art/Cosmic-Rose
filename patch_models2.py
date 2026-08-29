with open('/app/applet/app/src/main/java/com/example/data/Models.kt', 'r') as f:
    text = f.read()

text = text.replace("import androidx.compose.runtime.Immutable\n\n@Immutable\npackage com.example.data", "package com.example.data\n\nimport androidx.compose.runtime.Immutable\n\n@Immutable")

with open('/app/applet/app/src/main/java/com/example/data/Models.kt', 'w') as f:
    f.write(text)

with open('/app/applet/app/src/main/java/com/example/data/Languages.kt', 'r') as f:
    text2 = f.read()

text2 = text2.replace("import androidx.compose.runtime.Immutable\n\n@Immutable\npackage com.example.data", "package com.example.data\n\nimport androidx.compose.runtime.Immutable\n\n@Immutable")

with open('/app/applet/app/src/main/java/com/example/data/Languages.kt', 'w') as f:
    f.write(text2)
