
package com.example.redemption.presentation.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.redemption.domain.model.Meal

// -----------------------------------------------------
// App Colors
// -----------------------------------------------------

private val DarkGreen = Color(0xFF174C3C)
private val PrimaryGreen = Color(0xFF25865B)
private val LightGreen = Color(0xFFE6F4EC)
private val SoftGreen = Color(0xFFF2F8F4)

private val BackgroundColor = Color(0xFFF7F9F7)
private val CardWhite = Color(0xFFFFFFFF)

private val Orange = Color(0xFFE99A42)
private val LightOrange = Color(0xFFFFF2E2)

private val TextDark = Color(0xFF1D2B24)
private val TextGray = Color(0xFF89938D)

private val ProteinColor = Color(0xFF25865B)
private val FatColor = Color(0xFFE99A42)

// -----------------------------------------------------
// Home Screen
// -----------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val meals by viewModel.mealsState.collectAsState()
    val mealInput by viewModel.mealInput.collectAsState()
    val isAnalyzing by viewModel.isAnalyzing.collectAsState()
    val error by viewModel.errorMessage.collectAsState()

    val totalCalories = remember(meals) {
        meals.sumOf { it.calories }
    }

    Scaffold(
        containerColor = BackgroundColor,
        topBar = {
            TopAppBar(
                title = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = "NutriAI",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = "Your personal nutrition assistant",
                            color = Color.White.copy(alpha = 0.75f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkGreen
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(innerPadding)
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            // -----------------------------------------
            // Meal Input Card
            // -----------------------------------------

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardWhite
                ),
                border = BorderStroke(
                    1.dp,
                    Color(0xFFE8EEE9)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 2.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(13.dp))
                                .background(LightGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Home,
                                contentDescription = null,
                                tint = PrimaryGreen,
                                modifier = Modifier.size(23.dp)
                            )
                        }

                        Column {
                            Text(
                                text = "Add your meal",
                                fontWeight = FontWeight.Bold,
                                color = TextDark,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "Let AI calculate its nutrition",
                                color = TextGray,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }

                    OutlinedTextField(
                        value = mealInput,
                        onValueChange = {
                            viewModel.onMealInputChange(it)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(15.dp),
                        label = {
                            Text("Describe your meal")
                        },
                        placeholder = {
                            Text(
                                "e.g. Grilled chicken and rice",
                                color = TextGray.copy(alpha = 0.8f)
                            )
                        },
                        singleLine = true,
                        enabled = !isAnalyzing,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryGreen,
                            unfocusedBorderColor = Color(0xFFE1E9E3),
                            focusedLabelColor = PrimaryGreen,
                            unfocusedLabelColor = TextGray,
                            focusedContainerColor = Color(0xFFFCFDFC),
                            unfocusedContainerColor = Color(0xFFFCFDFC),
                            cursorColor = PrimaryGreen
                        )
                    )

                    Button(
                        onClick = {
                            viewModel.analyzeAndAddMeal()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        enabled = !isAnalyzing && mealInput.isNotBlank(),
                        shape = RoundedCornerShape(15.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryGreen,
                            contentColor = Color.White,
                            disabledContainerColor = LightGreen,
                            disabledContentColor = PrimaryGreen.copy(alpha = 0.5f)
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 2.dp,
                            pressedElevation = 0.dp
                        )
                    ) {

                        if (isAnalyzing) {

                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                "Analyzing meal...",
                                fontWeight = FontWeight.SemiBold
                            )

                        } else {

                            Icon(
                                imageVector = Icons.Outlined.Add,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                "Analyze & Add Meal",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // -----------------------------------------
            // Error Message
            // -----------------------------------------

            error?.let { errorText ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFEEEE)
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.Warning,
                            contentDescription = null,
                            tint = Color(0xFFD94B4B)
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = errorText,
                            modifier = Modifier.weight(1f),
                            color = Color(0xFF9F3434),
                            style = MaterialTheme.typography.bodySmall
                        )

                        TextButton(
                            onClick = {
                                viewModel.clearError()
                            }
                        ) {
                            Text(
                                "Dismiss",
                                color = Color(0xFFD94B4B)
                            )
                        }
                    }
                }
            }

            // -----------------------------------------
            // Calories Summary
            // -----------------------------------------

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {

                    Text(
                        text = "Today's meals",
                        color = TextDark,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "${meals.size} meals recorded",
                        color = TextGray,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = LightOrange
                ) {

                    Column(
                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 9.dp
                        ),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "$totalCalories",
                            color = Orange,
                            fontWeight = FontWeight.ExtraBold,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = "KCAL TOTAL",
                            color = Color(0xFFAD793B),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // -----------------------------------------
            // Meals List
            // -----------------------------------------

            if (meals.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Box(
                            modifier = Modifier
                                .size(76.dp)
                                .clip(CircleShape)
                                .background(LightGreen),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.Home,
                                contentDescription = null,
                                tint = PrimaryGreen,
                                modifier = Modifier.size(34.dp)
                            )
                        }

                        Text(
                            text = "No meals yet",
                            color = TextDark,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = "Start by adding your first meal.\nYour nutrition journey starts here!",
                            color = TextGray,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(
                        items = meals,
                        key = { it.id }
                    ) { meal ->

                        MealItemCard(
                            meal = meal,
                            onDelete = {
                                viewModel.deleteMeal(meal)
                            }
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------
// Meal Card
// -----------------------------------------------------

@Composable
private fun MealItemCard(
    meal: Meal,
    onDelete: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardWhite
        ),
        border = BorderStroke(
            1.dp,
            Color(0xFFE9EFEA)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 15.dp,
                    end = 8.dp,
                    top = 14.dp,
                    bottom = 14.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Meal Icon

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(SoftGreen),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(23.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {

                    Text(
                        text = meal.name,
                        modifier = Modifier.weight(1f),
                        color = TextDark,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = LightOrange
                    ) {

                        Text(
                            text = "${meal.calories} kcal",
                            modifier = Modifier.padding(
                                horizontal = 8.dp,
                                vertical = 5.dp
                            ),
                            color = Color(0xFFB77930),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {

                    MacroPill(
                        label = "P  ${meal.protein}g",
                        containerColor = LightGreen,
                        contentColor = ProteinColor
                    )

                    MacroPill(
                        label = "F  ${meal.fat}g",
                        containerColor = LightOrange,
                        contentColor = FatColor
                    )
                }
            }

            IconButton(
                onClick = onDelete
            ) {

                Icon(
                    imageVector = Icons.Outlined.Delete,
                    contentDescription = "Delete ${meal.name}",
                    tint = Color(0xFFCC7777)
                )
            }
        }
    }
}

// -----------------------------------------------------
// Macro Pill
// -----------------------------------------------------

@Composable
private fun MacroPill(
    label: String,
    containerColor: Color,
    contentColor: Color
) {

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = containerColor
    ) {

        Text(
            text = label,
            modifier = Modifier.padding(
                horizontal = 9.dp,
                vertical = 5.dp
            ),
            color = contentColor,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.labelSmall
        )
    }
}
