package com.example.appmensajes.vistaModelos

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.appmensajes.modelos.Message
import com.example.appmensajes.modelos.User
import com.example.appmensajes.network.ApiService
import com.example.appmensajes.network.RetrofitClient
import retrofit2.Retrofit

class UserViewModel : ViewModel(){
    var usuarioActual = mutableStateOf<User?>(null)

    val mensajes = mutableStateOf<List<Message>>(emptyList())

    fun cerrarSesion(){
        usuarioActual.value = null
        mensajes.value = emptyList()
    }

    suspend fun login(email: String, password: String) : Boolean{
        return try {
            val res = RetrofitClient.api.login(email, password)
            usuarioActual.value = res
            true
        }catch (e: Exception){
            println(e.message)
            false
        }
    }

    suspend fun obtenerMensajes() : Boolean{
        return try{
            val res = RetrofitClient.api.mensajesUser()
            mensajes.value = res
            true
        }catch(e: Exception){
            println(e.message)
            false
        }
    }

    suspend fun enviarMensaje(texto: String){
        try {
            RetrofitClient.api.enviarMensaje(this.usuarioActual.value?.id ?: 0, texto)
            obtenerMensajes()
        }catch (e: Exception){
            println(e.message)
        }
    }

}