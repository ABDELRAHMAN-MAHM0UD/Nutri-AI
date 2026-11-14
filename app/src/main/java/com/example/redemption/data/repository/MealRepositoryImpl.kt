package com.example.redemption.data.repository

import com.example.redemption.data.local.dao.MealDao
import com.example.redemption.data.local.entity.MealEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MealRepositoryImpl @Inject constructor(
    private val mealDao: MealDao
) {

    fun getAllMeals() : Flow<List<MealEntity>> {
        return mealDao.getAllMeals()
    }

    suspend fun addMeal(meal: MealEntity){
        mealDao.insertMeal(meal)
    }
}