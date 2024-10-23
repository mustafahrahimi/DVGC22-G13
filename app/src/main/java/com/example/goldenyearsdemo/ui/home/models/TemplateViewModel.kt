package com.example.goldenyearsdemo.ui.home.models

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldenyearsdemo.data.models.Activity
import com.example.goldenyearsdemo.data.models.Template
import com.example.goldenyearsdemo.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TemplateViewModel :  ViewModel(){

    private val authRepo: AuthRepository = AuthRepository()
    private val _activityState = MutableStateFlow<GoalState>(GoalState.Idle)
    val activityState = _activityState.asStateFlow()

    var templates = mutableStateOf<List<Template>>(listOf())
        private set
    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    suspend fun getTemplates() {
        _activityState.value = GoalState.Idle
        // Run the Firebase call in a coroutine
        viewModelScope.launch {
            try {
                val activityList = Template.getAll()
                // Update the MutableState with the new list of activities
                templates.value = activityList
            } catch (e: Exception) {
                // Handle failure if needed
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun createActivity(templateId: String) {
        _activityState.value = GoalState.Loading
        val templateModel = Template(templateId)
        Activity.createFromTemplate(templateModel, onSuccess = {
            _activityState.value = GoalState.Success
        })
    }

    fun resetState() {
        _activityState.value = GoalState.Idle
    }
}