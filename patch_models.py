with open('/app/applet/app/src/main/java/com/example/data/Models.kt', 'r') as f:
    text = f.read()

text = "import androidx.compose.runtime.Immutable\n\n@Immutable\n" + text.replace("data class VaultItem", "@Immutable\ndata class VaultItem")

with open('/app/applet/app/src/main/java/com/example/data/Models.kt', 'w') as f:
    f.write(text)

with open('/app/applet/app/src/main/java/com/example/data/Languages.kt', 'r') as f:
    text2 = f.read()

text2 = "import androidx.compose.runtime.Immutable\n\n@Immutable\n" + text2.replace("data class AppLanguage", "data class AppLanguage")

with open('/app/applet/app/src/main/java/com/example/data/Languages.kt', 'w') as f:
    f.write(text2)
