package com.example.data

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiGrowthService {
    private const val TAG = "GeminiGrowthService"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    suspend fun generateCustomGrowthPlan(channelName: String, niche: String, currentSubs: Long): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext getOfflineGrowthPlan(channelName, niche, currentSubs)
        }

        val prompt = """
            You are a YouTube Growth Strategist & Algorithm Expert.
            Create an intense, highly actionable 7-Day Organic Subscriber Growth Blueprint for:
            Channel Name: $channelName
            Niche: $niche
            Current Subscribers: $currentSubs
            
            Provide:
            1. 🔥 3 High-CTR Video Concepts guaranteed to attract subscribers
            2. ⚡ The exact 3-Second Hook script for YouTube Shorts
            3. 🎯 High-Traffic low-competition search keywords to rank on page 1
            4. 🚀 The Call-to-Action (CTA) formula to convert 20%+ viewers into permanent subscribers
            Keep it structured, punchy, and inspiring!
        """.trimIndent()

        try {
            val jsonBody = JSONObject().apply {
                val contents = JSONArray().apply {
                    val contentObj = JSONObject().apply {
                        val parts = JSONArray().apply {
                            put(JSONObject().apply { put("text", prompt) })
                        }
                        put("parts", parts)
                    }
                    put(contentObj)
                }
                put("contents", contents)
            }

            val requestBody = jsonBody.toString().toRequestBody("application/json".toMediaType())
            val request = Request.Builder()
                .url("$BASE_URL?key=$apiKey")
                .post(requestBody)
                .build()

            val response = okHttpClient.newCall(request).execute()
            val responseString = response.body?.string()

            if (response.isSuccessful && !responseString.isNullOrBlank()) {
                val jsonResponse = JSONObject(responseString)
                val candidates = jsonResponse.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val candidate = candidates.getJSONObject(0)
                    val content = candidate.optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts != null && parts.length() > 0) {
                        val text = parts.getJSONObject(0).optString("text", "")
                        if (text.isNotBlank()) return@withContext text
                    }
                }
            }
            Log.w(TAG, "API returned code ${response.code}, falling back to built-in blueprint")
            getOfflineGrowthPlan(channelName, niche, currentSubs)
        } catch (e: Exception) {
            Log.e(TAG, "Error generating AI growth plan", e)
            getOfflineGrowthPlan(channelName, niche, currentSubs)
        }
    }

    private fun getOfflineGrowthPlan(channelName: String, niche: String, currentSubs: Long): String {
        val target = if (currentSubs < 1000) "1,000 Monetzation Milestone" else "${currentSubs + 500} Active Fans"
        return """
            🚀 **$channelName Instant Growth Blueprint**
            Target: $target in 7 Days (Niche: $niche)

            📌 **Day 1-2: 3-Second Viral Hook Strategy**
            • Start videos in medias res: "Never do this ONE mistake if you want to rank..."
            • Drop your value promise before second 4 to lock 75%+ audience retention.
            • Deliver high-energy visual B-roll cuts every 2.4 seconds.

            📌 **Day 3-4: The High-CTR Thumbnail & Title Formula**
            • Title Pattern: [Shocking Curiosity] + [Definitive Guide] (e.g. "I Tried This for 30 Days... Here's What Happened")
            • Thumbnail: Max 3 focal points, high contrast background, 3 bold words.

            📌 **Day 5-6: Shorts to Long-Form Flywheel**
            • Post 2 Shorts daily pointing to your primary long-form video via related link.
            • Pin top comment with a compelling curiosity question & direct subscribe link.

            📌 **Day 7: The 'Subscribe Trigger' CTA**
            • Avoid generic "please subscribe". Use value-gated CTAs:
            • "Subscribe right now so you don't miss next week's exclusive blueprint!"
        """.trimIndent()
    }
}
