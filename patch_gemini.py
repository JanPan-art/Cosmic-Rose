import re

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    content = f.read()

# Replace the network call block
old_block = """                val response = RetrofitClient.geminiService.generateContent(
                    BuildConfig.GEMINI_API_KEY,
                    request
                )

                val responseText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text"""

new_block = """                val responseText = if (BuildConfig.GEMINI_API_KEY.isBlank() || BuildConfig.GEMINI_API_KEY == "MY_GEMINI_API_KEY") {
                    kotlinx.coroutines.delay(1000)
                    "{\\"story_part\\": \\"The cosmic winds howl through the dark void. A mysterious figure emerges from the nebula, offering a choice that could alter the fabric of the universe.\\", \\"options\\": [\\"Follow the figure\\", \\"Attack the figure\\", \\"Flee into the nebula\\", \\"Attempt to communicate\\"]}"
                } else {
                    val response = RetrofitClient.geminiService.generateContent(
                        BuildConfig.GEMINI_API_KEY,
                        request
                    )
                    response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                }"""

content = content.replace(old_block, new_block)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(content)
