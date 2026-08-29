with open('/app/applet/app/src/main/java/com/example/ui/screens/SupabaseM3Screen.kt', 'r') as f:
    content = f.read()

content = content.replace(
    'val scope = rememberCoroutineScope()',
    'val scope = rememberCoroutineScope()\n    val snackbarHostState = remember { SnackbarHostState() }'
)

scaffold_target = """    Scaffold(
        topBar = { TopAppBar(title = { Text("Supabase (M3) - CRUD + Storage + Realtime") }) }"""

scaffold_replacement = """    LaunchedEffect(status) {
        if (status.contains("failed", ignoreCase = true) || status.contains("error", ignoreCase = true)) {
            snackbarHostState.showSnackbar(status)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = { TopAppBar(title = { Text("Supabase (M3) - CRUD + Storage + Realtime") }) }"""

content = content.replace(scaffold_target, scaffold_replacement)

with open('/app/applet/app/src/main/java/com/example/ui/screens/SupabaseM3Screen.kt', 'w') as f:
    f.write(content)
