package com.example.loginapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.loginapp.ui.theme.LoginAppTheme
import androidx.compose.material3.TextFieldDefaults



@Composable
fun LoginScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black) // Fondo negro general
    ) {
        // Contenedor blanco con borde redondeado en la esquina superior izquierda
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 330.dp) // Curvatura en la parte superior izquierda
                )
                .padding(top = 250.dp), // Deja espacio para que se vea el fondo negro
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título Login
            Text(
                text = "Login",
                style = TextStyle(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Campo Email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Email") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Campo Password
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Botón Login con esquinas personalizadas
            Button(
                onClick = { /* Acción de login */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(
                    topStart = 12.dp,
                    topEnd = 0.dp, // Esquina superior derecha recta
                    bottomStart = 12.dp,
                    bottomEnd = 12.dp
                )
            ) {
                Text("Login", color = Color.White, fontSize = 16.sp)
            }
        }

        // Fondo negro sólido en la parte superior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp) // Ajusta este valor a tu gusto
                .align(Alignment.TopCenter)
                .background(Color.Black) // Fondo negro sólido
        )

        // Logo centrado en el fondo negro
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 90.dp)
                .size(80.dp)
                .background(
                    Color.White,
                    shape = RoundedCornerShape(
                        topStart = 12.dp,    // Esquina superior izquierda redondeada
                        topEnd = 0.dp,       // Esquina superior derecha recta
                        bottomStart = 12.dp, // Esquina inferior izquierda redondeada
                        bottomEnd = 12.dp    // Esquina inferior derecha redondeada
                    )
                )
        )

        // **TEXTO MODIFICADO EN LA PARTE INFERIOR**
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter) // Alineación en la parte inferior
                .padding(bottom = 30.dp), // Añadido padding para que no esté pegado al borde
            contentAlignment = Alignment.Center
        ) {
            TextButton(onClick = { navController.navigate("registerScreen") }) {
                Text(
                    text = "Don’t have any account? Sign Up",
                    color = Color.Black,
                    style = TextStyle(
                        fontSize = 14.sp,
                        textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline // **Subrayado**
                    )
                )
            }
        }
    }
}





