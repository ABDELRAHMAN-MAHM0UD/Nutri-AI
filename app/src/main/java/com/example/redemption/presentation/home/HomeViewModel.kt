package com.example.redemption.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.redemption.domain.model.Meal
import com.example.redemption.domain.usecase.AddMealUseCase
import com.example.redemption.domain.usecase.AnalyzeMealUseCase
import com.example.redemption.domain.usecase.DeleteMealUseCase
import com.example.redemption.domain.usecase.GetMealsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.sql.Time
import java.time.LocalDateTime
import javax.inject.Inject
import com.example.redemption.BuildConfig


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val addMealUseCase: AddMealUseCase,
    private val getMealsUseCase: GetMealsUseCase,
    private val deleteMealUseCase: DeleteMealUseCase,
    private val analyzeMealUseCase: AnalyzeMealUseCase
) : ViewModel(){
    private val _mealInput = MutableStateFlow("")
    val mealInput: StateFlow<String> = _mealInput.asStateFlow()

    private val _isAnalyzing = MutableStateFlow(false)
    val isAnalyzing: StateFlow<Boolean> = _isAnalyzing.asStateFlow()

    var _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun onMealInputChange(newText: String) {
        _mealInput.value = newText
    }

    fun analyzeAndAddMeal() {
        val query = _mealInput.value.trim()
        if (query.isEmpty() || _isAnalyzing.value) return

        viewModelScope.launch {
            _isAnalyzing.value = true
            _errorMessage.value=null
            try {
                val result = analyzeMealUseCase(
                    mealDescription = query,
                    apiKey = BuildConfig.GEMINI_API_KEY
                )
                result.onSuccess { analyzedMeal ->
                    addMealUseCase(analyzedMeal)
                    _mealInput.value = ""
                }
                result.onFailure{
                    _errorMessage.value = it.message ?:"Something wrong happend"
                }
            } finally {
                _isAnalyzing.value = false
            }
        }
    }

    val mealsState: StateFlow<List<Meal>> = getMealsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
     fun insertTestMeal() {
        viewModelScope.launch {
            val testMeal = Meal(
                name = "وجبة بروتين وبيض",
                calories = 450,
                protein = 35f,
                fat = 10f,
                timeStamp = System.currentTimeMillis()
            )
            addMealUseCase(testMeal)
        }
    }
    fun deleteMeal(meal: Meal) {
        viewModelScope.launch {
            deleteMealUseCase(meal)
        }

}

    fun clearError(){
        _errorMessage.value = null
    }
}