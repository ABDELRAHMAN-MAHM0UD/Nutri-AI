package com.example.redemption.domain.model

data class Meal(
    val id: Long =0L,
    val name: String ,
    val calories: Int,
    val protein: Float,
    val fat: Float,
    val timeStamp: Long = System.currentTimeMillis()
)
