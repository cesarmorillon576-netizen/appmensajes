package com.example.appmensajes.pantallas

import android.icu.text.CaseMap
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat
import androidx.navigation.NavController
import com.example.appmensajes.vistaModelos.UserViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaLogin(navController: NavController, userViewModel: UserViewModel){
    var email = remember { mutableStateOf("") }
    var password = remember {mutableStateOf("")}
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val cargando = remember {mutableStateOf(false)}

    // Regex para validar el email
    val emailRegex = Regex("^[a-zA-Z0-9._]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")

    var comprobarEmail = email.value.matches(emailRegex)
    var comprobarPassword = password.value.isNotEmpty() && password.value.isNotBlank()
    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = {
            TopAppBar(
                title = {

                    Text("Login")
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { padding ->

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(padding)
                .statusBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                "Bienvenido",
                style = androidx.compose.material3.MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            TextField(
                value = email.value,
                onValueChange = { it -> email.value = it.filter {!it.isWhitespace()}},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                placeholder = {
                    Text("Ingresa tu correo")
                },
                isError = !comprobarEmail,
                supportingText = {
                    if(!comprobarEmail){
                        Text("Ingresa un correo válido", color = Color.Red)
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            )

            TextField(
                value = password.value,
                onValueChange = { password.value = it},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = PasswordVisualTransformation(),
                placeholder = {
                    Text("Ingresa tu contraseña")
                },
                modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                singleLine = true
            )


            Button(
                onClick = {
                    scope.launch {
                        cargando.value = true
                        val res = userViewModel.login(email.value, password.value)
                        cargando.value = res
                        if(res){
                            snackbarHostState.showSnackbar("Inicio de sesion exitoso")
                            userViewModel.obtenerMensajes()
                            navController.navigate("mensajes")
                        }else{
                            snackbarHostState.showSnackbar("Fallo en inicio de sesion")
                        }
                    }
                },
                enabled = comprobarEmail && comprobarPassword && !cargando.value
            ) {
                Text("Iniciar sesion")
            }

        }


    }

}