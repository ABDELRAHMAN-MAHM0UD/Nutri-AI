package com.example.redemption.domain.usecase

import com.example.redemption.data.local.entity.MealEntity
import com.example.redemption.data.repository.MealRepositoryImpl
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddMealUseCase @Inject constructor(
    private val repository: MealRepositoryImpl
) {
    suspend operator fun invoke(meal: MealEntity){
        repository.addMeal(meal)
    }
}