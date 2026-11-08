package com.example.redemption.data.local

import androidx.room.Database
import androidx.room3.RoomDatabase
import com.example.redemption.data.local.dao.MealDao
import com.example.redemption.data.local.entity.MealEntity

@Database(entities = [MealEntity::class], version = 1, exportSchema = false)

abstract class NutriDatabase : RoomDatabase() {

    abstract fun mealDao(): MealDao

    companion object {
        const val DATABASE_NAME = "nutri_ai_db"
    }
}