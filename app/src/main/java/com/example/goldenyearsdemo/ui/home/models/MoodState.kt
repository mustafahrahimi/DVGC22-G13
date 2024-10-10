package com.example.goldenyearsdemo.ui.home.models

sealed class MoodState{
    data object Idle : MoodState()
    data object Loading : MoodState()
    data object Success : MoodState()
    data class Error(val message: String) : MoodState()
}
