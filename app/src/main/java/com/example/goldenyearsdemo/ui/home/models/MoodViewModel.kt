package com.example.goldenyearsdemo.ui.home.models

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.goldenyearsdemo.data.models.MoodLog
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.utils.Utils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class MoodViewModel {

    private val authRepo: AuthRepository = AuthRepository()
    private var _selectedMood = 0

    private val _moodState = MutableStateFlow<MoodState>(MoodState.Idle)
    val moodState = _moodState.asStateFlow()


    fun setMood(score: Int) {
        this._selectedMood = score
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun save(msg: String) {
        var moodLogModel = MoodLog()
        moodLogModel.updateAttribute("date", Utils.convertStringToTimestamp(Utils.getCurrentTime()))
        moodLogModel.updateAttribute("log", msg)
        moodLogModel.updateAttribute("value", this._selectedMood)
        moodLogModel.updateAttribute("user_id", authRepo.getUserId())
        moodLogModel.save(
            onSuccess = {
                _moodState.value = MoodState.Success
            },
            onFailure = {
                _moodState.value = MoodState.Error("Error creating document in firebase")
            }
        )

        _moodState.value = MoodState.Loading
    }


    fun resetState() {
        _moodState.value = MoodState.Idle
    }
}