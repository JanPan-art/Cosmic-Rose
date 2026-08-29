package com.example

import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException
import java.net.SocketTimeoutException
import android.util.Log


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory





import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

class NetworkInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        try {
            val response = chain.proceed(chain.request())
            if (!response.isSuccessful) {
                Log.e("Network", "Server Error: ${response.code}")
            }
            return response
        } catch (e: SocketTimeoutException) {
            throw IOException("Connection timed out. You may be offline.")
        } catch (e: Exception) {
            throw IOException("An unexpected network error occurred.")
        }
    }
}

// --- Gemini Models ---

@JsonClass(generateAdapter = true)
data class GenerateContentRequest(
    val contents: List<Content>,
    @param:Json(name = "generation_config") val generationConfig: GenerationConfig? = null,
    @param:Json(name = "system_instruction") val systemInstruction: Content? = null
)

@JsonClass(generateAdapter = true)
data class Content(
    val parts: List<Part>,
    val role: String? = null
)

@JsonClass(generateAdapter = true)
data class Part(
    val text: String? = null
)

@JsonClass(generateAdapter = true)
data class GenerationConfig(
    @param:Json(name = "response_mime_type") val responseMimeType: String? = null,
    val temperature: Float? = null,
    @param:Json(name = "top_p") val topP: Float? = null,
    @param:Json(name = "top_k") val topK: Int? = null
)

@JsonClass(generateAdapter = true)
data class GenerateContentResponse(
    val candidates: List<Candidate>?
)

@JsonClass(generateAdapter = true)
data class Candidate(
    val content: Content?
)

// --- Supabase Models ---

@JsonClass(generateAdapter = true)
data class StorySegment(
    val id: String? = null,
    val session_id: String,
    val content: String,
    val options: String // JSON string of options
)

@JsonClass(generateAdapter = true)
data class SupabaseStory(
    val id: String? = null,
    val title: String,
    val content: String,
    val created_at: String? = null
)

// --- Retrofit Services ---

interface GeminiApiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GenerateContentRequest
    ): GenerateContentResponse
}

interface SupabaseApiService {
    @POST("rest/v1/story_segments")
    suspend fun insertSegment(
        @Header("apikey") apiKey: String,
        @Header("Authorization") authorization: String,
        @Body segment: StorySegment
    )

    @GET("rest/v1/story_segments")
    suspend fun getSegments(
        @Header("apikey") apiKey: String,
        @Header("Authorization") authorization: String,
        @Query("session_id") sessionId: String,
        @Query("order") order: String = "created_at.asc"
    ): List<StorySegment>

    @GET("rest/v1/stories")
    suspend fun getStories(
        @Header("apikey") apiKey: String,
        @Header("Authorization") authorization: String,
        @Query("select") select: String = "*"
    ): List<SupabaseStory>
}

object RetrofitClient {
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(NetworkInterceptor())
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    val geminiService: GeminiApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://generativelanguage.googleapis.com/")
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(GeminiApiService::class.java)
    }

    val supabaseService: SupabaseApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.SUPABASE_URL.let { if (it.endsWith("/")) it else "$it/" })
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(SupabaseApiService::class.java)
    }
}

@JsonClass(generateAdapter = true)
data class StoryResponse(
    val story_part: String,
    val options: List<String>
)
