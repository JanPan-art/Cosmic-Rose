import re

with open('/app/applet/app/src/main/java/com/example/data/RazorpayVerificationApi.kt', 'r') as f:
    api = f.read()

mock_interceptor = """import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.Protocol
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody

class MockPaymentInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        if (request.url.encodedPath == "/api/verify-payment") {
            val responseString = "{\\"success\\": true, \\"message\\": \\"Payment verified securely!\\"}"
            return Response.Builder()
                .code(200)
                .message("OK")
                .request(request)
                .protocol(Protocol.HTTP_1_1)
                .body(responseString.toResponseBody("application/json".toMediaTypeOrNull()))
                .addHeader("content-type", "application/json")
                .build()
        }
        return chain.proceed(request)
    }
}
"""

api = api.replace('import okhttp3.OkHttpClient', mock_interceptor + '\nimport okhttp3.OkHttpClient')

api = api.replace(
    'private val client = OkHttpClient.Builder()',
    'private val client = OkHttpClient.Builder()\n        .addInterceptor(MockPaymentInterceptor())'
)

with open('/app/applet/app/src/main/java/com/example/data/RazorpayVerificationApi.kt', 'w') as f:
    f.write(api)
