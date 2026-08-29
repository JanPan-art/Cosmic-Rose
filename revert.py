import sys

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    content = f.read()

content = content.replace(
    '''            } catch (e: retrofit2.HttpException) {
                val errorBody = e.response()?.errorBody()?.string()
                Log.e("StoryViewModel", "HTTP 400 Error generating story. Body: $errorBody", e)
                _errorMessage.value = "API Error: $errorBody"
                _uiState.value = StoryState.Content("Narrative interrupted. Please retry.", emptyList())
            } catch (e: Exception) {
                Log.e("StoryViewModel", "Error generating story", e)
                _errorMessage.value = e.message ?: "Unknown narrative error"
                _uiState.value = StoryState.Content("Narrative interrupted. Please retry.", emptyList())
            }''',
    '''            } catch (e: retrofit2.HttpException) {
                val errorBody = e.response()?.errorBody()?.string()
                Log.e("StoryViewModel", "HTTP 400 Error generating story. Body: $errorBody", e)
                _uiState.value = StoryState.Error("API Error: $errorBody")
            } catch (e: Exception) {
                Log.e("StoryViewModel", "Error generating story", e)
                _uiState.value = StoryState.Error(e.message ?: "Unknown narrative error")
            }'''
)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(content)
