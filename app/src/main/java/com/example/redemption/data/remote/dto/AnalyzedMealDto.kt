package com.example.redemption.data.remote.dto

import com.example.redemption.domain.model.Meal

data class AnalyzedMealDto(
    val name: String,
    val calories: Int,
    val protein: Double,
    val fat: Double
)