with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    content = f.read()

content = content.replace(
    '''    init {
        generateNextPart(null)
        checkSupabaseConnection()
        fetchSupabaseStories()
    }''',
    '''    init {
        checkSupabaseConnection()
        fetchSupabaseStories()
    }'''
)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(content)
