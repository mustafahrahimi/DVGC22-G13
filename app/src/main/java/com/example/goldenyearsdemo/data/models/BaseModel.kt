package com.example.goldenyearsdemo.data.models

import android.util.Log
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

open class BaseModel(
    private val docId: String? = null,
    private val collection: String? = null
) {
    // StateFlow to hold document attributes
        private val _attributes = MutableStateFlow<MutableMap<String, Any?>>(mutableMapOf())
    val attributes: StateFlow<Map<String, Any?>> get() = _attributes

    init {
        loadDataFromFirestore()
    }

    // Function to load data from Firestore
    private fun loadDataFromFirestore() {
        if (collection != null && docId != null) {
            Firebase.firestore.collection(collection)
                .document(docId)
                .get()
                .addOnSuccessListener { result ->
                    // Update the attributes with the loaded data
                    val data = result.data
                    if (data != null) {
                        _attributes.value = data
                    }
                }
                .addOnFailureListener { exception ->
                    Log.e("BaseModel", "Error getting document: ", exception)
                }
        }
    }

    fun updateAttribute(key: String, value: Any?) {
        _attributes.value[key] = value
    }

    // Function to save the local changes to Firestore
    fun save(onSuccess: () -> Unit = {}, onFailure: (Exception) -> Unit = {}) {
        if (collection != null && docId != null) {
            val documentReference = Firebase.firestore.collection(collection).document(docId)

            // Save the attributes to Firestore
            documentReference.set(_attributes.value)
                .addOnSuccessListener {
                    loadDataFromFirestore()
                    onSuccess()
                }
                .addOnFailureListener { exception ->
                    Log.e("BaseModel", "Error writing document: ", exception)
                    onFailure(exception)
                }
        } else {
            Log.e("BaseModel", "Collection or Document ID is null. Cannot save.")
        }
    }
}
