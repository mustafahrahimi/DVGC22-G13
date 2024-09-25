package com.example.goldenyearsdemo.data.repository

data class User(
    val name: String,
    val dateOfBirth: String,
    val email: String,
    val phone: String
)

class AuthRepository {
    fun signIn(email: String, password: String): User? {
        return if (email == "test@example.com" && password == "password") {
            User(
                name = "John Doe",
                dateOfBirth = "01-01-1990",
                email = "test@example.com",
                phone = "123-456-7890"
            )
        } else {
            null
        }
    }
}