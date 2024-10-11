package com.example.goldenyearsdemo.ui.home.models

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldenyearsdemo.data.models.Activity
import kotlinx.coroutines.launch
import com.example.goldenyearsdemo.data.repository.AuthRepository

class HomeViewModel: ViewModel() {
    private val authRepo: AuthRepository = AuthRepository()

    var activities = mutableStateOf<List<Activity>>(listOf())
        private set
    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    suspend fun getActivities() {
        // Run the Firebase call in a coroutine
        viewModelScope.launch {
            try {
                val activityList = Activity.getAllForCurrentUser()
                // Update the MutableState with the new list of activities
                activities.value = activityList
            } catch (e: Exception) {
                // Handle failure if needed
            }
        }
    }
}