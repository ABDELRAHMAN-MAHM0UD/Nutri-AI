package com.example.redemption.data.repository

import com.example.redemption.data.local.dao.MealDao
import com.example.redemption.data.local.entity.MealEntity
import com.example.redemption.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MealRepositoryImpl @Inject constructor(
    private val mealDao: MealDao
): MealRepository {

    override fun getAllMeals() : Flow<List<MealEntity>> {
        return mealDao.getAllMeals()
    }

    override suspend fun addMeal(meal: MealEntity){
        mealDao.insertMeal(meal)
    }
    override suspend fun deleteMeal(meal: MealEntity){
        mealDao.deleteMeal(meal)
    }
}