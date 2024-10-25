package com.example.goldenyearsdemo.ui.home.models

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateOf
import com.example.goldenyearsdemo.data.models.Activity
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.utils.Utils
import com.google.firebase.Timestamp
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class LeaderboardViewModel {
    private val authRepo: AuthRepository = AuthRepository()

    var users = mutableListOf<UserFacade>()
        private set

    var yourPoints = mutableStateOf<Number>(0)

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    fun getYourPoints() {
        val ref = Firebase.firestore.collection("activity_logs")
        ref.whereEqualTo("user_id", authRepo.getUserId())
            .whereEqualTo("use_leaderboard", true)
            .whereGreaterThanOrEqualTo("date", Utils.getStartOfCurrentWeek())
            .get()
            .addOnSuccessListener { documents ->
                var totalPoints: Number = 0

                for (document in documents) {
                    val xp = document.get("xp") as? Number
                    if (xp != null) {
                        totalPoints = totalPoints.toDouble() + xp.toDouble()
                    }
                }

                yourPoints.value = totalPoints.toInt()
            }
            .addOnFailureListener { exception ->
                // Handle failure (e.g., log the error or notify the user)
                Log.e("Firestore", "Error getting documents: ", exception)
            }
    }

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    fun getUsersPoints() {
        //users = mutableListOf()
        Firebase.firestore.collection("gpdr_data")
            .get()
            .addOnSuccessListener { documents ->
                for (document in documents) {
                    Firebase.firestore.collection("activity_logs").
                    whereEqualTo("user_id", document.id)
                    .whereEqualTo("use_leaderboard", true)
                    .whereGreaterThanOrEqualTo("date", Utils.getStartOfCurrentWeek())
                    .get()
                    .addOnSuccessListener { logs ->
                        var totalPoints: Int = 0

                        for (log in logs) {
                            val xp = log.get("xp") as? Number
                            if (xp != null) {
                                totalPoints = totalPoints.toInt() + xp.toInt()
                            }
                        }
                        if (totalPoints > 0) {
                            users.add(UserFacade(document.get("name").toString(), totalPoints))
                        }
                    }
                    .addOnFailureListener { exception ->
                        // Handle failure (e.g., log the error or notify the user)
                        Log.e("Firestore", "Error getting documents: ", exception)
                    }
                }
            }
    }
}