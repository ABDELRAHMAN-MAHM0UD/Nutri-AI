package com.example.redemption.domain.repository

import com.example.redemption.data.local.entity.MealEntity
import kotlinx.coroutines.flow.Flow

interface MealRepository {

    fun getAllMeals(): Flow<List<MealEntity>>

    suspend fun addMeal(meal: MealEntity)

    suspend fun deleteMeal(meal: MealEntity)
}