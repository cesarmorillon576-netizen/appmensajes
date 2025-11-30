package com.example.appmensajes.modelos

import java.time.LocalDateTime

data class User(
    val id: Int,
    val nombre: String,
    val email: String,
)

data class Message(
    val id: Int,
    val user_id: Int,
    val text: String,
    val user: User
    /*val created_at: LocalDateTime,
    val updated_at: LocalDateTime*/
)