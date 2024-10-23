package com.example.goldenyearsdemo.ui.home.models

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.goldenyearsdemo.data.models.Goal
import com.example.goldenyearsdemo.data.models.MoodLog
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.utils.Utils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class GoalViewModel {

    private val authRepo: AuthRepository = AuthRepository()

    private val _goalState = MutableStateFlow<GoalState>(GoalState.Idle)
    val goalState = _goalState.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun save(goal: Int, type: String, period: String) {
        _goalState.value = GoalState.Loading

        val goalModel = Goal()

        goalModel.updateAttribute("goal", goal)
        goalModel.updateAttribute("type", type)
        goalModel.updateAttribute("period", period)

        goalModel.updateAttribute("user_id", authRepo.getUserId())
        goalModel.updateAttribute("date", Utils.convertStringToTimestamp(Utils.getCurrentTime()))

        goalModel.save(
            onSuccess =  {
                _goalState.value = GoalState.Success
            },
            onFailure = { exception ->
                _goalState.value = GoalState.Error("Error saving goal: $exception")
            }
        )
    }

    fun resetState() {
        _goalState.value = GoalState.Idle
    }
}