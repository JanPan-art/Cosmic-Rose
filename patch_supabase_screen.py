import re

with open('/app/applet/app/src/main/java/com/example/ui/screens/SupabaseM3Screen.kt', 'r') as f:
    text = f.read()

google_button = """
                        Spacer(Modifier.height(16.dp))
                        Text("- OR -", color = Color.Gray, style = MaterialTheme.typography.bodySmall, modifier = Modifier.align(androidx.compose.ui.Alignment.CenterHorizontally))
                        Spacer(Modifier.height(16.dp))
                        val context = androidx.compose.ui.platform.LocalContext.current
                        Button(
                            onClick = {
                                scope.launch {
                                    status = "Signing in with Google..."
                                    try {
                                        val repo = com.example.data.AuthRepository(context)
                                        val success = repo.signInWithGoogle()
                                        if (success) {
                                            userId = auth.currentSessionOrNull()?.user?.id
                                            status = "Signed in with Google"
                                            refreshStories()
                                        } else {
                                            status = "Google Sign In Failed or Canceled"
                                        }
                                    } catch (e: Exception) {
                                        status = "Google Error: ${e.message}"
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black)
                        ) {
                            Text("Sign in with Google")
                        }
"""

text = text.replace(
    ') {\n                                Text("Sign Up")\n                            }\n                        }\n                    }',
    ') {\n                                Text("Sign Up")\n                            }\n                        }\n' + google_button + '                    }'
)

with open('/app/applet/app/src/main/java/com/example/ui/screens/SupabaseM3Screen.kt', 'w') as f:
    f.write(text)
