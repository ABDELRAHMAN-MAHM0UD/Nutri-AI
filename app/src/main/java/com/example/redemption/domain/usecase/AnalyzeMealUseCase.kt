package com.example.redemption.domain.usecase

import com.example.redemption.data.remote.GeminiApiService
import com.example.redemption.data.remote.dto.AnalyzedMealDto
import com.example.redemption.data.remote.dto.ContentRequest
import com.example.redemption.data.remote.dto.GeminiRequest
import com.example.redemption.data.remote.dto.PartRequest
import com.example.redemption.domain.model.Meal
import com.google.gson.Gson
import javax.inject.Inject

class AnalyzeMealUseCase @Inject constructor(
    private val apiService: GeminiApiService,
    private val gson: Gson
) {
    suspend operator fun invoke(mealDescription: String, apiKey: String): Result<Meal> {
        return try {
            val prompt = """
                Analyze this meal description and return ONLY a raw JSON object without markdown or backticks:
                {"name":"short meal name","calories":400,"protein":30.0,"fat":10.0}
                Meal: $mealDescription
            """.trimIndent()

            val request = GeminiRequest(
                contents = listOf(
                    ContentRequest(
                        parts = listOf(PartRequest(text = prompt))
                    )
                )
            )

            val response = apiService.generateContent(
                apiKey = apiKey,
                request = request
            )

            val rawText = response.candidates
                ?.firstOrNull()
                ?.content
                ?.parts
                ?.firstOrNull()
                ?.text
                ?.replace("```json", "")
                ?.replace("```", "")
                ?.trim()
                ?: return Result.failure(Exception("Empty response from AI"))

            val dto = gson.fromJson(rawText, AnalyzedMealDto::class.java)

            val meal = Meal(
                name = dto.name,
                calories = dto.calories,
                protein = dto.protein.toFloat(),
                fat = dto.fat.toFloat()
            )

            Result.success(meal)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}