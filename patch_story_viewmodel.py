import re

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    text = f.read()

# Replace sealed class
sealed_replacement = """import androidx.compose.runtime.Immutable
import androidx.lifecycle.SavedStateHandle
import kotlinx.coroutines.CancellationException

@Immutable
sealed class StoryState {
    object Loading : StoryState()
    data class Content(val storyPart: String, val options: List<String>) : StoryState()
    data class Error(val message: String) : StoryState()
}

class StoryViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {"""

text = re.sub(
    r"sealed class StoryState \{[\s\S]*?class StoryViewModel : ViewModel\(\) \{",
    sealed_replacement,
    text
)

# Replace sessionId
session_id_replacement = 'private val sessionId = savedStateHandle.get<String>("session_id") ?: UUID.randomUUID().toString().also { savedStateHandle["session_id"] = it }'
text = re.sub(
    r"private val sessionId = UUID\.randomUUID\(\)\.toString\(\)",
    session_id_replacement,
    text
)

# Fix coroutine cancellation swallowing (Exception -> Exception/CancellationException)
catch_replacement = """} catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {"""
text = text.replace("} catch (e: Exception) {", catch_replacement)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(text)
