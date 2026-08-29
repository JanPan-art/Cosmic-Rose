package com.example.ui.screens
import androidx.compose.ui.graphics.Color



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.Storage
import io.github.jan.supabase.storage.storage
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.realtime.realtime
import io.github.jan.supabase.realtime.postgresChangeFlow
import io.github.jan.supabase.realtime.channel
import io.github.jan.supabase.realtime.PostgresAction
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.serialization.Serializable
import com.example.BuildConfig

// ----------------------
// EDIT THESE
// ----------------------
private val SUPABASE_URL = if (BuildConfig.SUPABASE_URL == "MY_SUPABASE_URL") "https://xyzcompany.supabase.co" else BuildConfig.SUPABASE_URL
private val SUPABASE_PUBLISHABLE_KEY = if (BuildConfig.SUPABASE_ANON_KEY == "MY_SUPABASE_ANON_KEY") "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.dummyKey" else BuildConfig.SUPABASE_ANON_KEY

// Table created in the migration: public.stories
private const val TABLE = "stories"

// Channel id
private const val REALTIME_CHANNEL_ID = "stories-changes"

// ----------------------
// Models
// ----------------------
@Serializable
data class StoryDto(
    val id: String,
    val title: String,
    val content: String,
    val created_at: String? = null
)

// ----------------------
// Screen
// ----------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupabaseM3Screen() {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val supabase = com.example.data.Supabase.client

    val auth = supabase.auth
    val postgrest = supabase.postgrest
    val realtime = supabase.realtime

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var userId by remember { mutableStateOf<String?>(null) }
    var status by remember { mutableStateOf("Idle") }

    var stories by remember { mutableStateOf<List<StoryDto>>(emptyList()) }

    // CRUD inputs
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    fun refreshStories() {
        scope.launch {
            status = "Loading stories…"
            try {
                stories = postgrest[TABLE]
                    .select()
                    .decodeList<StoryDto>()
                status = "Loaded (${stories.size})"
            } catch (t: Throwable) {
                status = "Load failed: ${t.message}"
            }
        }
    }

    fun subscribeRealtime() {
        val uid = userId ?: return

        status = "Realtime subscribing…"
        scope.launch {
            try {
                val channel = realtime.channel(REALTIME_CHANNEL_ID)

                val changes = channel.postgresChangeFlow<PostgresAction>(
                    schema = "public"
                ) {
                    table = TABLE
                }

                changes.onEach {
                    refreshStories()
                }.launchIn(this)

                channel.subscribe()
                status = "Realtime subscribed"
            } catch (t: Throwable) {
                status = "Realtime error: ${t.message}"
            }
        }
    }

    LaunchedEffect(Unit) {
        try {
            val session = auth.currentSessionOrNull()
            userId = session?.user?.id
            if (userId != null) refreshStories()
        } catch (_: Throwable) {
        }
    }

    LaunchedEffect(userId) {
        if (userId != null) subscribeRealtime()
    }

    LaunchedEffect(status) {
        if (status.contains("failed", ignoreCase = true) || status.contains("error", ignoreCase = true)) {
            snackbarHostState.showSnackbar(status)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = { 
            TopAppBar(
                title = { Text("Supabase Cloud Sync") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0A0F1A),
                    titleContentColor = Color(0xFFABC7FF)
                )
            ) 
        },
        containerColor = Color(0xFF0A0F1A)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("Status: $status", style = MaterialTheme.typography.labelMedium, color = Color(0xFFABC7FF).copy(alpha = 0.7f))
            Spacer(Modifier.height(16.dp))

            if (userId == null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131722)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFABC7FF).copy(alpha = 0.2f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Cloud Authentication", style = MaterialTheme.typography.titleMedium, color = Color(0xFFABC7FF))
                        Spacer(Modifier.height(12.dp))
                        
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Email", color = Color.Gray) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = Color(0xFFABC7FF),
                                unfocusedBorderColor = Color.DarkGray
                            )
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password", color = Color.Gray) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = Color(0xFFABC7FF),
                                unfocusedBorderColor = Color.DarkGray
                            )
                        )

                        Spacer(Modifier.height(16.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(
                                onClick = {
                                    scope.launch {
                                        status = "Signing in…"
                                        try {
                                            auth.signInWith(Email) {
                                                this.email = email
                                                this.password = password
                                            }
                                            userId = auth.currentSessionOrNull()?.user?.id
                                            refreshStories()
                                            status = "Signed in"
                                        } catch (t: Throwable) {
                                            status = "Sign in failed: ${t.message}"
                                        }
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFABC7FF), contentColor = Color(0xFF0A0F1A))
                            ) {
                                Text("Sign In")
                            }
                            
                            OutlinedButton(
                                onClick = {
                                    scope.launch {
                                        status = "Signing up…"
                                        try {
                                            auth.signUpWith(Email) {
                                                this.email = email
                                                this.password = password
                                            }
                                            userId = auth.currentSessionOrNull()?.user?.id
                                            refreshStories()
                                            status = "Signed up successfully"
                                        } catch (t: Throwable) {
                                            status = "Sign up failed: ${t.message}"
                                        }
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFABC7FF)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFABC7FF))
                            ) {
                                Text("Sign Up")
                            }
                        }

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
                    }
                }
            } else {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131722)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFABC7FF).copy(alpha = 0.2f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Account Details", style = MaterialTheme.typography.titleMedium, color = Color(0xFFABC7FF))
                        Text("User ID: ${userId ?: "-"}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        Spacer(Modifier.height(16.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(
                                onClick = { refreshStories() },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFABC7FF), contentColor = Color(0xFF0A0F1A))
                            ) { Text("Refresh") }

                            OutlinedButton(
                                onClick = {
                                    scope.launch {
                                        status = "Signing out…"
                                        try {
                                            auth.signOut()
                                        } finally {
                                            userId = null
                                            stories = emptyList()
                                            status = "Signed out"
                                        }
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFABC7FF)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFABC7FF))
                            ) { Text("Sign Out") }
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

                // Create Story Sync
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131722)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFABC7FF).copy(alpha = 0.2f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Push Story to Cloud", style = MaterialTheme.typography.titleMedium, color = Color(0xFFABC7FF))
                        Spacer(Modifier.height(12.dp))

                        OutlinedTextField(
                            value = title,
                            onValueChange = { title = it },
                            label = { Text("Story Title", color = Color.Gray) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = Color(0xFFABC7FF),
                                unfocusedBorderColor = Color.DarkGray
                            )
                        )
                        Spacer(Modifier.height(8.dp))

                        OutlinedTextField(
                            value = content,
                            onValueChange = { content = it },
                            label = { Text("Story Content", color = Color.Gray) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = Color(0xFFABC7FF),
                                unfocusedBorderColor = Color.DarkGray
                            )
                        )
                        Spacer(Modifier.height(16.dp))

                        Button(
                            onClick = {
                                scope.launch {
                                    try {
                                        if (title.isBlank() || content.isBlank()) {
                                            status = "Enter title and content"
                                            return@launch
                                        }

                                        val dto = StoryDto(
                                            id = java.util.UUID.randomUUID().toString(),
                                            title = title.trim(),
                                            content = content.trim()
                                        )

                                        postgrest[TABLE].insert(dto)
                                        refreshStories()
                                        title = ""
                                        content = ""
                                        status = "Story synced to cloud"
                                    } catch (t: Throwable) {
                                        status = "Sync failed: ${t.message}"
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF64FFDA), contentColor = Color(0xFF0A0F1A))
                        ) { Text("Push to Cloud") }
                    }
                }

                Spacer(Modifier.height(16.dp))

                Text("Cloud Stories (${stories.size})", style = MaterialTheme.typography.titleMedium, color = Color(0xFFABC7FF))
                Spacer(Modifier.height(8.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = true)
                ) {
                    items(stories, key = { it.id }) { s ->
                        StoryRow(
                            story = s,
                            onDelete = {
                                scope.launch {
                                    try {
                                        postgrest[TABLE].delete {
                                            filter { eq("id", s.id) }
                                        }
                                        refreshStories()
                                        status = "Deleted"
                                    } catch (t: Throwable) {
                                        status = "Delete failed: ${t.message}"
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryRow(
    story: StoryDto,
    onDelete: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131722)),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.DarkGray),
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(story.title, style = MaterialTheme.typography.titleMedium, color = Color.White)
            Spacer(Modifier.height(4.dp))
            Text(story.content, style = MaterialTheme.typography.bodyMedium, color = Color.LightGray)
            
            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = onDelete,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFEF5350)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEF5350))
                ) { Text("Delete") }
            }
        }
    }
}
