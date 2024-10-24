package com.example.goldenyearsdemo.ui.home.models

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldenyearsdemo.data.models.Activity
import kotlinx.coroutines.launch
import com.example.goldenyearsdemo.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel: ViewModel() {
    private val authRepo: AuthRepository = AuthRepository()

    private val _todoState = MutableStateFlow<GoalState>(GoalState.Reload)
    val todoState = _todoState.asStateFlow()

    private val _completedState = MutableStateFlow<GoalState>(GoalState.Reload)
    val completedState = _completedState.asStateFlow()


    var activities = mutableStateOf<List<Activity>>(listOf())
        private set

    var completedActivities = mutableStateOf<List<Activity>>(listOf())
        private set
    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    suspend fun getActivities() {
        // Run the Firebase call in a coroutine
        _todoState.value = GoalState.Loading
        viewModelScope.launch {
            try {
                val activityList = Activity.getTodoForCurrentUser()
                // Update the MutableState with the new list of activities
                activities.value = activityList
                _todoState.value = GoalState.Success
            } catch (e: Exception) {
                // Handle failure if needed
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    suspend fun getCompletedActivities() {
        // Run the Firebase call in a coroutine
        _completedState.value = GoalState.Loading
        viewModelScope.launch {
            try {
                val activityList = Activity.getCompletedForCurrentUser()
                // Update the MutableState with the new list of activities
                completedActivities.value = activityList
                _completedState.value = GoalState.Success
            } catch (e: Exception) {
                // Handle failure if needed
            }
        }
    }

    fun reload() {
        _todoState.value = GoalState.Reload
        _completedState.value = GoalState.Reload
    }
}