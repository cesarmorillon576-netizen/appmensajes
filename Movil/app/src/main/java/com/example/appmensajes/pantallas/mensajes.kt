package com.example.appmensajes.pantallas

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appmensajes.vistaModelos.UserViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaMensajes(navController: NavController, userViewModel: UserViewModel){

    val user by userViewModel.usuarioActual

    // cerrar sesion al regresar atras
    BackHandler {
        userViewModel.cerrarSesion()
        navController.popBackStack()
    }

    // actualizar los mensajes
    LaunchedEffect(user?.id) {
        user?.let {
            while(true){
                userViewModel.obtenerMensajes()
                delay(3000L)
            }
        }
    }
    val mensajes by userViewModel.mensajes
    val listState = rememberLazyListState()

    // para que se haga scroll al ultimo mnsaje
    LaunchedEffect(mensajes.size) {
        if(mensajes.isNotEmpty()){
            listState.animateScrollToItem(mensajes.size - 1)
        }
    }


    Scaffold (
        topBar = {
            TopAppBar(
                title = {
                    Text("Usuario: ${user?.nombre}")
                }
            )
        }
    ){  padding ->
        // box para que el teclado no rompa todo
        Box(
            modifier = Modifier.fillMaxSize().padding(padding).imePadding()
        ){
            Column (
                modifier = Modifier.fillMaxSize()
            ){
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    state = listState
                ) {
                    items(mensajes){ mensaje ->
                        val mensajePropio = mensaje.user_id == user?.id
                        Row (
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = if(mensaje.user_id == user?.id) Arrangement.End else Arrangement.Start
                        ){
                            Column (
                                horizontalAlignment = if(mensajePropio)
                                    Alignment.End
                                else
                                    Alignment.Start
                            ){
                                if(mensajePropio){
                                    Text(
                                        mensaje.user.nombre,
                                        modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
                                    )
                                }else{
                                    Text(
                                        mensaje.user.nombre
                                    )
                                }

                                Card (
                                    modifier = Modifier.padding(10.dp).fillMaxWidth(0.7f),
                                    shape = androidx.compose.foundation.shape.RoundedCornerShape(
                                        topStart = 16.dp,
                                        topEnd = 16.dp,
                                        bottomStart = if(mensajePropio) 16.dp else 0.dp,
                                        bottomEnd = if(mensajePropio) 0.dp  else 16.dp
                                    ),
                                    colors = androidx.compose.material3.CardDefaults.cardColors(
                                        containerColor = if(mensajePropio)
                                            androidx.compose.material3.MaterialTheme.colorScheme.primary
                                        else
                                            androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant
                                    )
                                ){
                                    Text(
                                        mensaje.text,
                                        modifier = Modifier.padding(12.dp),
                                        color  = if(mensajePropio)
                                            androidx.compose.material3.MaterialTheme.colorScheme.onPrimary
                                        else
                                            androidx.compose.material3.MaterialTheme.colorScheme.onPrimary
                                    )
                                }
                            }
                        }

                    }
                }

                Row (
                    modifier = Modifier.fillMaxWidth().padding(8.dp)
                ){
                    var mensajeTxt by remember{ mutableStateOf("") }
                    val scope = rememberCoroutineScope()
                    TextField(
                        value = mensajeTxt,
                        onValueChange = {
                            mensajeTxt = it
                        },
                        modifier = Modifier.weight(1f),
                        placeholder = {Text("Ingresa un mensaje")}
                    )

                    IconButton(
                        onClick = {
                            if(!mensajeTxt.isBlank()){
                                scope.launch {
                                    userViewModel.enviarMensaje( mensajeTxt)
                                    mensajeTxt = ""
                                }
                            }

                        }

                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Enviar mensaje"
                        )
                    }
                }


            }
        }



    }

}
