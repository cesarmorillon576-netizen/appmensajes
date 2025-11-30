package com.example.appmensajes.network

import com.example.appmensajes.modelos.*
import retrofit2.http.*
import retrofit2.Call

interface ApiService {
    // login
    @FormUrlEncoded
    @POST("login")
    suspend fun login(
        @Field("email") email: String,
        @Field("password") password: String
    ): User

    // mensajes
    @GET("message")
    suspend fun mensajesUser(): List<Message>

    // enviar mensaje
    @FormUrlEncoded
    @POST("message")
    suspend fun enviarMensaje(
        @Field("user_id") userId: Int,
        @Field("text") text: String
    ): Message
}