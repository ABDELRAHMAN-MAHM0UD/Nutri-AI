package com.example.redemption.data.remote

import com.example.redemption.data.remote.dto.GeminiRequest
import com.example.redemption.data.remote.dto.GeminiResponse
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface GeminiApiService {

    @POST("v1beta/models/{model}:generateContent")
    suspend fun generateContent(
        @Path("model") model: String = "gemini-3.5-flash-lite",
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}