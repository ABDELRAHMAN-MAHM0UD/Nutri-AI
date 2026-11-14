package com.example.redemption.domain.usecase

import com.example.redemption.data.local.entity.MealEntity
import com.example.redemption.data.repository.MealRepositoryImpl
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMealsUseCase @Inject constructor(
    private val repository: MealRepositoryImpl
){

    operator fun invoke(): Flow<List<MealEntity>>{
        return repository.getAllMeals()
    }
}