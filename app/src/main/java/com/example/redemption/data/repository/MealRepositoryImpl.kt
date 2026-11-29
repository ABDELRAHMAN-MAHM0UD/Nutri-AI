package com.example.redemption.data.repository

import com.example.redemption.data.local.dao.MealDao
import com.example.redemption.data.mapper.toDomain
import com.example.redemption.data.mapper.toEntity
import com.example.redemption.domain.model.Meal
import com.example.redemption.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MealRepositoryImpl @Inject constructor(
    private val mealDao: MealDao
): MealRepository {

    override fun getAllMeals(): Flow<List<Meal>> {
        return mealDao.getAllMeals().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    override suspend fun addMeal(meal: Meal){
        mealDao.insertMeal(meal.toEntity())
    }
    override suspend fun deleteMeal(meal: Meal){
        mealDao.deleteMeal(meal.toEntity())
    }
}