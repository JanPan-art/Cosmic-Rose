with open('/app/applet/app/src/main/java/com/example/Network.kt', 'r') as f:
    text = f.read()

interceptor = """
import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException
import java.net.SocketTimeoutException
import android.util.Log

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
"""

text = text.replace("import okhttp3.OkHttpClient", interceptor + "\nimport okhttp3.OkHttpClient")
text = text.replace(".addInterceptor(HttpLoggingInterceptor().apply {", ".addInterceptor(NetworkInterceptor())\n        .addInterceptor(HttpLoggingInterceptor().apply {")

with open('/app/applet/app/src/main/java/com/example/Network.kt', 'w') as f:
    f.write(text)
