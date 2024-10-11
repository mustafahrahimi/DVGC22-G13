package com.example.goldenyearsdemo.data.models

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.goldenyearsdemo.utils.Utils
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class MoodLog(docId: String? = null) : BaseModel(docId, "mood_logs") {

    companion object{

        val collection = "mood_logs"

        @RequiresApi(Build.VERSION_CODES.O)
        fun getTodayLog(date: String, user_id: String, onResult: (Map.Entry<String, Map<String, Any>>?) -> Unit, onFailure: (Exception) -> Unit) {
            Firebase.firestore.collection(collection)
                .whereEqualTo("date", Utils.convertStringToTimestamp(date))
                .whereEqualTo("user_id", user_id)
                .get()
                .addOnSuccessListener { documents ->
                    // Collect all documents into a list of maps
                    val documentList = documents.associate { document->
                        document.id to document.data }
                    if (documentList.isEmpty()) {
                        onResult(null)
                    } else {
                        onResult(documentList.iterator().next())
                    }
                }
                .addOnFailureListener { exception ->
                    onFailure(exception)
                }
        }
    }
}