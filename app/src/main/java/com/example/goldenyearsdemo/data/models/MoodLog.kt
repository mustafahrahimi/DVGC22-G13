package com.example.goldenyearsdemo.data.models

import android.util.Log
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class MoodLog(docId: String? = null) : BaseModel(docId, "mood_logs") {

    companion object{

        val collection = "mood_logs"

        fun getLogs(date: String, user_id: String, onResult: (Map.Entry<String, Map<String, Any>>?) -> Unit, onFailure: (Exception) -> Unit) {
            val ref = Firebase.firestore.collection(collection)
            val query = ref.whereEqualTo("date", date)
                .whereEqualTo("user_id", user_id)

            query.get()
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