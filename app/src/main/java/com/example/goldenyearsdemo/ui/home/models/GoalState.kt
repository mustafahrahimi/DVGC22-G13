package com.example.goldenyearsdemo.ui.home.models

sealed class GoalState{
    data object Idle : GoalState()
    data object Loading : GoalState()
    data object Success : GoalState()
    data object Reload : GoalState()
    data class Error(val message: String) : GoalState()
}
