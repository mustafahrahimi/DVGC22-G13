package com.example.goldenyearsdemo.data.models

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.goldenyearsdemo.data.models.MoodLog.Companion
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.utils.Utils
import com.google.firebase.Timestamp
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.firestore.util.Util
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.suspendCancellableCoroutine
import java.time.LocalDate
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class Activity(docId: String? = null) : BaseModel(docId, "activities"){

    private val log_collection = "activty_logs"
    private val authRepo = AuthRepository()

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    suspend fun isCompletedThisPeriod(): Boolean {
        val ref = Firebase.firestore.collection(log_collection)

        val startDate: Timestamp = when (this.getAttribute("type")) {
            "Weekly" -> Utils.getStartOfWeeklyPeriod(this.getAttribute("date") as Timestamp)
            "Monthly" -> Utils.getStartOfMonthlyPeriod(this.getAttribute("date") as Timestamp)
            else -> Utils.convertStringToTimestamp(Utils.getCurrentTime())
        }

        return suspendCancellableCoroutine { continuation ->
            ref.whereEqualTo("user_id", authRepo.getUserId())
                .whereGreaterThanOrEqualTo("date", startDate)
                .get()
                .addOnSuccessListener { documents ->
                    val documentList = documents.associate { document ->
                        document.id to document.data
                    }
                    // If no documents are found, return false, otherwise true
                    continuation.resume(documentList.isNotEmpty())
                }
                .addOnFailureListener { exception ->
                    continuation.resumeWithException(exception)
                }
        }
    }

    companion object {
        @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
        suspend fun getAllForCurrentUser(): List<Activity> {
            return suspendCoroutine { continuation ->
                Firebase.firestore.collection("activities")
                    .whereEqualTo("user_id", AuthRepository().getUserId())
                    .get()
                    .addOnSuccessListener { documents ->
                        val documentList = documents.map { document ->
                            Activity(document.id)
                        }
                        continuation.resume(documentList)
                    }
                    .addOnFailureListener { exception ->
                        continuation.resumeWithException(exception)
                    }
            }
        }
    }
}