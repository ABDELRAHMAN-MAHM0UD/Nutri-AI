package com.example.redemption.data.di

import android.content.Context
import androidx.room.Room
import com.example.redemption.data.local.NutriDatabase
import com.example.redemption.data.local.dao.MealDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object DatabaseModule{
    @Provides
    @Singleton
    fun provideNutriDatabase(
        @ApplicationContext context: Context
    ): NutriDatabase{
        return Room.databaseBuilder(
            context,
            NutriDatabase::class.java,
            NutriDatabase.DATABASE_NAME
        ).build()
    }
    @Provides
    @Singleton
    fun provideMealDao(database: NutriDatabase): MealDao {
        return database.mealDao()
    }
}