// File: Fetcher.kt

import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

// Make your client a singleton (don’t recreate each call)
object Http {
    val client by lazy { okhttp3.OkHttpClient() }
}

// suspend version
suspend fun fetchData(url: String): String? = withContext(kotlinx.coroutines.Dispatchers.IO) {
    val request = okhttp3.Request.Builder().url(url).build()
    try {
        Http.client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) null else response.body?.string()
        }
    } catch (e: java.io.IOException) {
        null
    }
}
