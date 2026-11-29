package com.example.redemption.data.remote.dto

data class GeminiRequest(
    val contents: List<ContentRequest>
)

data class ContentRequest(
    val parts: List<PartRequest>
)

data class PartRequest(
    val text: String
)

data class GeminiResponse(
    val candidates: List<CandidateResponse>? = null
)

data class CandidateResponse(
    val content: ContentResponse? = null
)

data class ContentResponse(
    val parts: List<PartResponse>? = null
)

data class PartResponse(
    val text: String? = null
)