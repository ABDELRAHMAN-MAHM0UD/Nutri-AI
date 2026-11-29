package com.example.redemption.data.mapper

import com.example.redemption.data.local.entity.MealEntity
import com.example.redemption.domain.model.Meal

fun MealEntity.toDomain(): Meal {
    return Meal(
        id = id,
        name = name,
        calories = calories,
        protein = protein,
        fat = fat,
        timeStamp = timeStamp
    )
}

fun Meal.toEntity(): MealEntity {
    return MealEntity(
        id = id,
        name = name,
        calories = calories,
        protein = protein,
        fat = fat,
        timeStamp = timeStamp
    )
}