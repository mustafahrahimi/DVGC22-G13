package com.example.goldenyearsdemo.data.models

import android.os.Build
import androidx.annotation.RequiresApi
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class Template(docId: String? = null) : BaseModel(docId, "standard_activities") {

    companion object {
        @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
        suspend fun getAll(): List<Template> {
            return suspendCoroutine { continuation ->
                Firebase.firestore.collection("standard_activities")
                    .get()
                    .addOnSuccessListener { documents ->
                        val documentList = documents.map { document ->
                            Template(document.id)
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