package com.example.goldenyearsdemo.ui.home.models

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.goldenyearsdemo.data.models.Activity
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.utils.Utils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class ActivityViewModel {
    private val authRepo: AuthRepository = AuthRepository()

    private val _activityState = MutableStateFlow<GoalState>(GoalState.Idle)
    val activityState = _activityState.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun save(desc: String, goal: String, type: String, period: String) {
        _activityState.value = GoalState.Loading

        val activityModel = Activity()

        activityModel.updateAttribute("desc", desc)
        activityModel.updateAttribute("goal", goal)
        activityModel.updateAttribute("type", type)
        activityModel.updateAttribute("period", period)
        activityModel.updateAttribute("from_template", false)
        activityModel.updateAttribute("xp", 0)
        activityModel.updateAttribute("user_id", authRepo.getUserId())
        activityModel.updateAttribute("date", Utils.convertStringToTimestamp(Utils.getCurrentTime()))

        activityModel.save(
            onSuccess =  {
                _activityState.value = GoalState.Success
            },
            onFailure = { exception ->
                _activityState.value = GoalState.Error("Error saving goal: $exception")
            }
        )
    }

    fun resetState() {
        _activityState.value = GoalState.Idle
    }
}