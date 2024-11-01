package com.example.goldenyearsdemo.data.models

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.utils.Utils
import com.google.firebase.Timestamp
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class Activity(docId: String? = null) : BaseModel(docId, "activities"){

    private val _logCollection = "activity_logs"
    private val authRepo = AuthRepository()



    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    fun complete() {
        CoroutineScope(Dispatchers.Main).launch {
            attributes.collect { attributes ->
                if (attributes.isNotEmpty()) {
                    val activityLogModel = ActivityLog()
                    activityLogModel.updateAttribute("user_id", authRepo.getUserId())
                    activityLogModel.updateAttribute(
                        "date",
                        Utils.convertStringToTimestamp(Utils.getCurrentTime())
                    )
                    activityLogModel.updateAttribute("activity_id", docId)
                    activityLogModel.updateAttribute("use_leaderboard", attributes["from_template"])
                    activityLogModel.updateAttribute("xp", attributes["xp"])
                    activityLogModel.save()
                }
            }
        }
    }


    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    suspend fun isCompletedThisPeriod(): Boolean {
        val ref = Firebase.firestore.collection(_logCollection)
        return suspendCoroutine { continuation ->
            CoroutineScope(Dispatchers.Main).launch {
                attributes.collect { attributes ->
                    if (attributes.isNotEmpty()) {
                        val startDate: Timestamp = when (attributes["type"]) {
                            "Weekly" -> Utils.getStartOfWeeklyPeriod(attributes["date"] as Timestamp)
                            "Monthly" -> Utils.getStartOfMonthlyPeriod(attributes["date"] as Timestamp)
                            else -> Utils.convertStringToTimestamp(Utils.getCurrentTime())
                        }

                        ref.whereEqualTo("user_id", authRepo.getUserId())
                            .whereEqualTo("activity_id", docId)
                            .whereGreaterThanOrEqualTo("date", startDate)
                            .get()
                            .addOnSuccessListener { documents ->
                                val documentList = documents.associate { document ->
                                    document.id to document.data
                                }
                                continuation.resume(documentList.isEmpty())
                            }
                            .addOnFailureListener { exception ->
                                continuation.resumeWithException(exception)
                            }
                    }
                }
            }
        }
    }

    companion object {

        val authRepo = AuthRepository()

        @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
        suspend fun getTodoForCurrentUser(): List<Activity> {
            return suspendCancellableCoroutine { continuation ->
                Firebase.firestore.collection("activities")
                    .whereEqualTo("user_id", authRepo.getUserId())
                    .get()
                    .addOnSuccessListener { documents ->
                        CoroutineScope(Dispatchers.Main).launch {
                            val filteredActivities = documents.mapNotNull { document ->
                                val activity = Activity(document.id)
                                if (activity.isCompletedThisPeriod()) {
                                    activity
                                } else {
                                    null
                                }
                            }
                            continuation.resume(filteredActivities)
                        }
                    }
                    .addOnFailureListener { exception ->
                        continuation.resumeWithException(exception)
                    }
            }
        }

        @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
        suspend fun getCompletedForCurrentUser(): List<Activity> {
            return suspendCancellableCoroutine { continuation ->
                Firebase.firestore.collection("activities")
                    .whereEqualTo("user_id", authRepo.getUserId())
                    .get()
                    .addOnSuccessListener { documents ->
                        CoroutineScope(Dispatchers.Main).launch {
                            val filteredActivities = documents.mapNotNull { document ->
                                val activity = Activity(document.id)
                                if (!activity.isCompletedThisPeriod()) {
                                    activity
                                } else {
                                    null
                                }
                            }
                            continuation.resume(filteredActivities)
                        }
                    }
                    .addOnFailureListener { exception ->
                        continuation.resumeWithException(exception)
                    }
            }
        }

        @RequiresApi(Build.VERSION_CODES.O)
        fun createFromTemplate(templateModel: Template, onSuccess: () -> Unit = {}) {
            val activityModel = Activity()

            CoroutineScope(Dispatchers.Main).launch {
                templateModel.attributes.collect { attributes ->
                    if (attributes.isNotEmpty()) {
                        // Now you can safely access the attributes when they are available
                        activityModel.updateAttribute("desc", attributes["desc"])
                        activityModel.updateAttribute("goal", attributes["goal"])
                        activityModel.updateAttribute("type", attributes["type"])
                        activityModel.updateAttribute("period", attributes["period"])
                        activityModel.updateAttribute("from_template", true)
                        activityModel.updateAttribute("xp", attributes["xp"])
                        activityModel.updateAttribute("user_id", authRepo.getUserId())
                        activityModel.updateAttribute("date", Utils.convertStringToTimestamp(Utils.getCurrentTime()))
                        activityModel.save(
                            onSuccess = { onSuccess() }
                        )
                    }
                }
            }
        }

        fun delete(docId: String) {
            // Get a reference to the Firestore collection
            val ref = Firebase.firestore.collection("activities")

            // Start the deletion process
            ref.document(docId)
                .delete()
                .addOnSuccessListener {
                    // Action on success
                    println("Document successfully deleted!")
                }
                .addOnFailureListener { e ->
                    // Handle any errors
                    println("Error deleting document: $e")
                }
        }
    }
}