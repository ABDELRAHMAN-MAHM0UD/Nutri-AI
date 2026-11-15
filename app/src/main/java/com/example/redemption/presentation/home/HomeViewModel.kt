package com.example.redemption.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.redemption.data.local.entity.MealEntity
import com.example.redemption.domain.usecase.AddMealUseCase
import com.example.redemption.domain.usecase.GetMealsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val addMealUseCase: AddMealUseCase,
    private  val getMealsUseCase: GetMealsUseCase
) : ViewModel(){
    val mealsState: StateFlow<List<MealEntity>> = getMealsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
     fun insertTestMeal() {
        viewModelScope.launch {
            val testMeal = MealEntity(
                name = "وجبة بروتين وبيض",
                calories = 450,
                protein = 35f,
                fat = 10f,
                timeStamp = System.currentTimeMillis()
            )
            addMealUseCase(testMeal)
        }
    }
}