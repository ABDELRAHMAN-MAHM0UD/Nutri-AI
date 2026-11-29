package com.example.redemption.domain.usecase

import com.example.redemption.data.local.entity.MealEntity
import com.example.redemption.data.repository.MealRepositoryImpl
import com.example.redemption.domain.model.Meal
import com.example.redemption.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMealsUseCase @Inject constructor(
    private val repository: MealRepository
){

    operator fun invoke(): Flow<List<Meal>>{
        return repository.getAllMeals()
    }
}