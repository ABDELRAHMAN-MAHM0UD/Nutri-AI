package com.example.redemption.domain.repository

import com.example.redemption.domain.model.Meal
import kotlinx.coroutines.flow.Flow

interface MealRepository {

    fun getAllMeals(): Flow<List<Meal>>

    suspend fun addMeal(meal: Meal)

    suspend fun deleteMeal(meal: Meal)
}