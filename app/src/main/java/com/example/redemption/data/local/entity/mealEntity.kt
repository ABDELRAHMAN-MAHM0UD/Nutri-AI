package com.example.redemption.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName= "meals_table")

data class MealEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long =0L,
    val name: String ,
    val calories: Int,
    val protein: Float,
    val fat: Float,
    val timeStamp: Long
)
