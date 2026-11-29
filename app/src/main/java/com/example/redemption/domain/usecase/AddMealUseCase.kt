package com.example.redemption.domain.usecase

import com.example.redemption.domain.model.Meal
import com.example.redemption.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddMealUseCase @Inject constructor(
    private val repository: MealRepository
) {
    suspend operator fun invoke(meal: Meal){
        repository.addMeal(meal)
    }
}