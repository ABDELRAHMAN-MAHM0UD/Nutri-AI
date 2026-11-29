package com.example.redemption.domain.usecase

import com.example.redemption.data.local.entity.MealEntity
import com.example.redemption.domain.model.Meal
import com.example.redemption.domain.repository.MealRepository
import javax.inject.Inject

class DeleteMealUseCase @Inject constructor(
    private val repository: MealRepository
) {
    suspend operator fun invoke(meal: Meal) {
        repository.deleteMeal(meal)
    }
}