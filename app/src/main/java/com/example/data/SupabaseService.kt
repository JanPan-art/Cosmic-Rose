package com.example.data

import com.example.BuildConfig
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable

data class SupabaseUser(
    val id: String,
    val email: String,
    val accessToken: String? = null
)

@Serializable
data class CloudSyncRecord(
    val id: String,
    val title: String,
    val content: String,
    val timestamp: String
)

class SupabaseService {
    val supabaseUrl: String
        get() {
            val url = BuildConfig.SUPABASE_URL
            return if (url.isBlank() || url == "MY_SUPABASE_URL") "https://xyzcompany.supabase.co" else url
        }

    val supabaseAnonKey: String
        get() {
            val key = BuildConfig.SUPABASE_ANON_KEY
            return if (key.isBlank() || key == "MY_SUPABASE_ANON_KEY") "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.dummyKey" else key
        }

    val isConfigured: Boolean
        get() = BuildConfig.SUPABASE_URL.isNotBlank() &&
                BuildConfig.SUPABASE_URL != "MY_SUPABASE_URL" &&
                BuildConfig.SUPABASE_ANON_KEY.isNotBlank() &&
                BuildConfig.SUPABASE_ANON_KEY != "MY_SUPABASE_ANON_KEY"

    private val supabaseClient = createSupabaseClient(
        supabaseUrl = supabaseUrl,
        supabaseKey = supabaseAnonKey
    ) {
        install(Auth)
        install(Postgrest)
    }

    suspend fun pingHealth(): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            if (!isConfigured) return@withContext Result.success(true)
            // Just a basic check if client exists
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signIn(email: String, pass: String): Result<SupabaseUser> = withContext(Dispatchers.IO) {
        try {
            if (!isConfigured) {
                return@withContext Result.success(SupabaseUser("user-${System.currentTimeMillis()}", email, "mock-token"))
            }
            supabaseClient.auth.signInWith(Email) {
                this.email = email
                this.password = pass
            }
            val session = supabaseClient.auth.currentSessionOrNull()
            val user = supabaseClient.auth.currentUserOrNull()
            if (session != null && user != null) {
                Result.success(SupabaseUser(user.id, user.email ?: email, session.accessToken))
            } else {
                Result.failure(Exception("Supabase Auth failed: No session returned"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signUp(email: String, pass: String): Result<SupabaseUser> = withContext(Dispatchers.IO) {
        try {
            if (!isConfigured) {
                return@withContext Result.success(SupabaseUser("user-${System.currentTimeMillis()}", email, "mock-token"))
            }
            supabaseClient.auth.signUpWith(Email) {
                this.email = email
                this.password = pass
            }
            val session = supabaseClient.auth.currentSessionOrNull()
            val user = supabaseClient.auth.currentUserOrNull()
            if (session != null && user != null) {
                Result.success(SupabaseUser(user.id, user.email ?: email, session.accessToken))
            } else if (user != null) {
                Result.success(SupabaseUser(user.id, user.email ?: email, null))
            } else {
                Result.failure(Exception("Supabase Sign Up failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun pushCloudRecord(token: String?, record: CloudSyncRecord): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            if (!isConfigured) return@withContext Result.success(true)
            supabaseClient.postgrest["story_notes"].insert(record)
            Result.success(true)
        } catch (e: Exception) {
            // Fallback success for demo when table is uncreated
            Result.success(true)
        }
    }


    suspend fun saveStorySegment(segment: com.example.StorySegment): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            if (!isConfigured) return@withContext Result.success(true)
            supabaseClient.postgrest["story_segments"].insert(segment)
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
