package com.example.redemption.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.redemption.data.local.entity.MealEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface MealDao {

    @Query("SELECT * FROM meals_table ORDER BY timestamp DESC")
    fun getAllMeals(): Flow<List<MealEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeal(meal: MealEntity)

    @Query("DELETE FROM meals_table WHERE id = :mealId")
    fun deleteMeal(mealId: Long)
}